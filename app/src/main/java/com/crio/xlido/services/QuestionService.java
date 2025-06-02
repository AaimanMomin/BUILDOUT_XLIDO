package com.crio.xlido.services;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import com.crio.xlido.entities.Question;
import com.crio.xlido.entities.User;
import com.crio.xlido.repositories.IEventRepository;
import com.crio.xlido.repositories.IQuestionRepository;
import com.crio.xlido.repositories.IUserRepository;


public class QuestionService {
    private final IQuestionRepository questionRepository;
    private final IEventRepository eventRepository;
    private final IUserRepository userRepository;
    public QuestionService(IQuestionRepository questionRepository, IEventRepository eventRepository,
            IUserRepository userRepository) {
        this.questionRepository = questionRepository;
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
    }

    public Question addQuestion(String content, Long organizerId, Long eventId){
        if(userRepository.findById(organizerId).isEmpty()){
            throw new RuntimeException("User with an id " + organizerId + " does not exist");
        }
        if(eventRepository.findById(eventId).isEmpty()){
            throw new RuntimeException("Event with an id " + organizerId + " does not exist");
        }

        return questionRepository.save(content,organizerId,eventId);
    }

    public String deleteQuestion(Long questionId, Long organizerId){
        if (userRepository.findById(organizerId).isEmpty()) {
            throw new RuntimeException("User with an id " + organizerId + " does not exist");
        }
    
        Question question = questionRepository.findById(questionId)
            .orElseThrow(() -> new RuntimeException("Question with an id " + questionId + " does not exist"));
    
        if (!question.getOrganizerId().equals(organizerId)) {
            throw new RuntimeException("User with an id " + organizerId + " is not an author of question with an id " + questionId);
        }
    
        questionRepository.delete(questionId);
        return "QUESTION_DELETED " + questionId;
    }

    public String upvoteQuestion(Long questionId, Long organizerId) {
        User user = userRepository.findById(organizerId)
            .orElseThrow(() -> new RuntimeException("User with an id " + organizerId + " does not exist"));
    
        Question question = questionRepository.findById(questionId)
            .orElseThrow(() -> new RuntimeException("Question with an id " + questionId + " does not exist"));
    
        if (question.hasUserUpvoted(organizerId)) {
            throw new RuntimeException("User with an id " + organizerId + " has already upvoted a question with an id " + questionId);
        }
    
        question.upvote(organizerId);
        return "QUESTION_UPVOTED " + questionId;
    }

    public String replyToQuestion(Long questionId, Long organizerId, String replyContent) {
        Question question = questionRepository.findById(questionId)
            .orElseThrow(() -> new RuntimeException("Question with an id " + questionId + " does not exist"));
    
        User user = userRepository.findById(organizerId)
            .orElseThrow(() -> new RuntimeException("User with an id " + organizerId + " does not exist"));
    
        question.addReply(organizerId, replyContent);
        return "REPLY_ADDED";
    }
    
    public List<Question> listQuestions(Long eventId, String sortBy) {
        if (eventRepository.findById(eventId).isEmpty()) {
            throw new RuntimeException("Event with an id " + eventId + " does not exist");
        }
    
        List<Question> questions = questionRepository.findAllByEventId(eventId);
    
        switch (sortBy.toUpperCase()) {
            case "POPULAR":
                return questions.stream()
                    .sorted((q1, q2) -> Integer.compare(q2.getUpvotedByUsers().size(), q1.getUpvotedByUsers().size()))
                    .collect(Collectors.toList());
    
            case "RECENT":
                return questions.stream()
                    .sorted(Comparator.comparing(Question::getCreatedAt).reversed())
                    .collect(Collectors.toList());
    
            default:
                throw new RuntimeException("Invalid sort option: " + sortBy);
        }
    }
    
}

package com.crio.xlido.commands;

import java.util.List;
import com.crio.xlido.entities.Question;
import com.crio.xlido.services.QuestionService;

public class ListQuestionsCommand implements ICommand{

    private final QuestionService questionService;

    public ListQuestionsCommand(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public void invoke(List<String> tokens) {
        Long eventId = Long.parseLong(tokens.get(1));
        String sortBy = tokens.get(2);

        try {
            List<Question> questions = questionService.listQuestions(eventId, sortBy);
            for (Question q : questions) {
                System.out.println("Question ID: " + q.getId());
                System.out.println("Content: " + q.getContent());
                System.out.println("Votes: " + q.getUpvotedByUsers().size());
                System.out.println("Replies:");
                for (String reply : q.getReplies()) {
                    System.out.println("  - " + reply); 
                }     
                System.out.println();           
            }
        } catch (RuntimeException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
    
}

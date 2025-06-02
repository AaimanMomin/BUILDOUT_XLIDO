package com.crio.xlido.repositories;

import java.util.*;
import java.util.stream.Collectors;
import com.crio.xlido.entities.Question;

public class QuestionRepository implements IQuestionRepository {
    private final Map<Long,Question> questionMap = new HashMap<>();
    private Long autoIncrementId = 1L;

    @Override
    public Question save(String content, Long organizerId, Long eventId) {
        // TODO Auto-generated method stub
        Question question = new Question(autoIncrementId, content, organizerId, eventId);
        questionMap.put(autoIncrementId,question);
        autoIncrementId++;
        return question;
    }

    @Override
    public Optional<Question> findById(Long id) {
        // TODO Auto-generated method stub
        return Optional.ofNullable(questionMap.get(id));
    }

    @Override
    public List<Question> findAll() {
        // TODO Auto-generated method stub
        return new ArrayList<>(questionMap.values());
    }

    @Override
    public void delete(Long questionId) {
        // TODO Auto-generated method stub
        questionMap.remove(questionId);
    }
    
    @Override
    public List<Question> findAllByEventId(Long eventId) {
        // TODO Auto-generated method stub
        return questionMap.values().stream()
                .filter(q -> q.getEventId().equals(eventId))
                .collect(Collectors.toList());
    }

    public void clear() {
        questionMap.clear();
    }
    
}

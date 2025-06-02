package com.crio.xlido.repositories;

import java.util.List;
import java.util.Optional;
import com.crio.xlido.entities.Question;

public interface IQuestionRepository {
    public Question save(String content, Long organizerId, Long eventId);

    public Optional<Question> findById(Long id);

    public List<Question> findAll();
    
    public void delete(Long questionId);

    public List<Question> findAllByEventId(Long eventId);

}

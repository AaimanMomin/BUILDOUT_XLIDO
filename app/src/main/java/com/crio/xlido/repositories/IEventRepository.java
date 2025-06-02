package com.crio.xlido.repositories;

import java.util.List;
import java.util.Optional;
import com.crio.xlido.entities.Event;

public interface IEventRepository {
    public Event save(String email, Long organizerId);

    public Optional<Event> findById(Long id);

    public List<Event> findAll();

    public boolean deleteById(Long id);
}

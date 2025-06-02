package com.crio.xlido.repositories;

import java.util.*;
import com.crio.xlido.entities.Event;

public class EventRepository implements IEventRepository {
    private final Map<Long,Event> eventMap = new HashMap<>();
    private Long autoIncrementId = 1L;

    @Override
    public Event save(String title, Long organizerId) {
        // TODO Auto-generated method stub
        Event event = new Event(autoIncrementId,title,organizerId);
        eventMap.put(autoIncrementId, event);
        autoIncrementId++;
        return event;
    }

    @Override
    public Optional<Event> findById(Long id) {
        // TODO Auto-generated method stub
        return Optional.ofNullable(eventMap.get(id));
    }

    @Override
    public List<Event> findAll() {
        // TODO Auto-generated method stub
        return new ArrayList<>(eventMap.values());
        
    }

    @Override
    public boolean deleteById(Long eventId) {
        // TODO Auto-generated method stub
        return eventMap.remove(eventId) != null;
    }

    
}

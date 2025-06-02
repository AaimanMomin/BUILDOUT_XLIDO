package com.crio.xlido.services;

import java.util.Optional;
import com.crio.xlido.entities.Event;
import com.crio.xlido.repositories.IEventRepository;
import com.crio.xlido.repositories.IUserRepository;

public class EventService {

    private final IEventRepository eventRepository;
    private final IUserRepository userRepository;

    public EventService(IEventRepository eventRepository,IUserRepository userRepository) {
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
    }

    public Event createEvent(String title, Long organizerId){
        if(userRepository.findById(organizerId).isEmpty()){
            throw new RuntimeException("User with an id " + organizerId + " does not exist");
        }
        return eventRepository.save(title,organizerId);   
    }

    public String deleteEvent(Long eventId, Long organizerId){
        if(userRepository.findById(organizerId).isEmpty()){
            throw new RuntimeException("User with an id " + organizerId + " does not exist");
        }
        Optional<Event> eventOptional = eventRepository.findById(eventId);
        if(eventOptional.isEmpty()){
            throw new RuntimeException("Event with an id " + eventId + " does not exist");
        }

        Event event = eventOptional.get();
        if(!event.getOrganizerId().equals(organizerId)){
            throw new RuntimeException("User with an id " + organizerId + " is not a organizer of Event with an id " + eventId);
        }

        eventRepository.deleteById(eventId);
        return "EVENT_DELETED " + eventId;
    }
    
}

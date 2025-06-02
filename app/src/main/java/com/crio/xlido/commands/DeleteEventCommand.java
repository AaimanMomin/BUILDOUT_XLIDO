package com.crio.xlido.commands;

import java.util.List;
import com.crio.xlido.services.EventService;

public class DeleteEventCommand implements ICommand {

    private final EventService eventService;

    public DeleteEventCommand(EventService eventService) {
        this.eventService = eventService;
    }

    @Override
    public void invoke(List<String> tokens) {
        // TODO Auto-generated method stub
        try{
            Long eventId = Long.parseLong(tokens.get(1));
            Long organaizerId = Long.parseLong(tokens.get(2));
            String result = eventService.deleteEvent(eventId,organaizerId);
            System.out.println(result);
        }catch(RuntimeException e){
            System.out.println("ERROR: " + e.getMessage());
        }         
    }  
}

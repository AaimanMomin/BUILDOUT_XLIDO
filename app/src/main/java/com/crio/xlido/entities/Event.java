package com.crio.xlido.entities;

public class Event {
    private final Long id;
    private final String title;
    private final Long organizerId;
    
    public Event(Long id, String title, Long organizerId) {
        this.id = id;
        this.title = title;
        this.organizerId = organizerId;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Long getOrganizerId() {
        return organizerId;
    }

    @Override
    public String toString() {
        return "Event [id=" + id + ", organizerId=" + organizerId + ", title=" + title + "]";
    }
  
}

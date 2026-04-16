package com.sourav.tickets.service.eventService;

import com.sourav.tickets.domain.model.Event;
import com.sourav.tickets.domain.request.CreateEventRequest;

import java.util.UUID;

public interface EventService {

    Event cretaeEvent(CreateEventRequest request , UUID organizerId);


}

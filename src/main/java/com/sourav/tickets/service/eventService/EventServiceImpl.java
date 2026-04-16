package com.sourav.tickets.service.eventService;

import com.sourav.tickets.domain.model.Event;
import com.sourav.tickets.domain.model.TicketType;
import com.sourav.tickets.domain.model.User;
import com.sourav.tickets.domain.request.CreateEventRequest;
import com.sourav.tickets.exception.UserNotFoundException;
import com.sourav.tickets.repositories.EventRepository;
import com.sourav.tickets.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class EventServiceImpl implements EventService{

    private final UserRepository userRepository;
    private final EventRepository eventRepository;

    @Override
    public Event cretaeEvent(CreateEventRequest request, UUID organizerId) {
        User organizer = userRepository.findById(organizerId)
                .orElseThrow(()->new UserNotFoundException(
                        String.format("User with Id '%s' not found !" , organizerId)
                ));

        List<TicketType> ticketTypesToCreate =  request.getTicketTypes()
                .stream()
                .map(type->{
                    TicketType ticketTypeToCreate = new TicketType();
                    ticketTypeToCreate.setName(type.getName());
                    ticketTypeToCreate.setPrice(type.getPrice());
                    ticketTypeToCreate.setDescription(type.getDescription());
                    ticketTypeToCreate.setTotalAvailable(type.getTotalAvailable());
                    return ticketTypeToCreate;
                }).toList();

        Event eventToCreate = getEvent(request, organizer, ticketTypesToCreate);
        return eventRepository.save(eventToCreate);
    }

    private static Event getEvent(CreateEventRequest request, User organizer, List<TicketType> ticketTypesToCreate) {
        Event eventToCreate = new Event();
        eventToCreate.setName(request.getName());
        eventToCreate.setStart(request.getStart());
        eventToCreate.setEnd(request.getEnd());
        eventToCreate.setVenue(request.getVenue());
        eventToCreate.setSalesStart(request.getSalesStart());
        eventToCreate.setSalesEnd(request.getSalesEnd());
        eventToCreate.setStatus(request.getStatus());
        eventToCreate.setOrganizer(organizer);
        eventToCreate.setTicketTypes(ticketTypesToCreate);
        return eventToCreate;
    }


}

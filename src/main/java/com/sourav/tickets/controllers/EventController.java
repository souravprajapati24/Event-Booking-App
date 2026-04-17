package com.sourav.tickets.controllers;

import com.sourav.tickets.domain.dtos.CreateEventRequestDto;
import com.sourav.tickets.domain.dtos.CreateEventResponseDto;
import com.sourav.tickets.domain.model.Event;
import com.sourav.tickets.domain.request.CreateEventRequest;
import com.sourav.tickets.mappers.EventMapper;
import com.sourav.tickets.service.eventService.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventMapper eventMapper;
    private final EventService eventService;

    @PostMapping("/create")
    public ResponseEntity<CreateEventResponseDto> createEven(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody CreateEventRequestDto createEventRequestDto){

        CreateEventRequest createEventRequest = eventMapper.fromDto(createEventRequestDto);
        UUID userId = UUID.fromString(jwt.getSubject());
        Event event = eventService.cretaeEvent(createEventRequest , userId);
        CreateEventResponseDto createEventResponseDto = eventMapper.toDto(event);
        return new ResponseEntity<>(createEventResponseDto, HttpStatus.CREATED);

    }


}

package com.sourav.tickets.mappers;

import com.sourav.tickets.domain.dtos.CreateEventRequestDto;
import com.sourav.tickets.domain.dtos.CreateEventResponseDto;
import com.sourav.tickets.domain.dtos.CreateTicketTypeRequestDto;
import com.sourav.tickets.domain.model.Event;
import com.sourav.tickets.domain.request.CreateEventRequest;
import com.sourav.tickets.domain.request.CreateTicketTypeRequest;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface EventMapper {

    CreateTicketTypeRequest fromDto(CreateTicketTypeRequestDto dto);
    CreateEventRequest fromDto(CreateEventRequestDto dto);

    CreateEventResponseDto toDto(Event event);

}

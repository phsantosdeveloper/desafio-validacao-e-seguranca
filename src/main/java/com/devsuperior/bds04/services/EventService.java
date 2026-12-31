package com.devsuperior.bds04.services;

import com.devsuperior.bds04.dto.EventDTO;
import com.devsuperior.bds04.entities.Event;
import com.devsuperior.bds04.repositories.CityRepository;
import com.devsuperior.bds04.repositories.EventRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EventService {

    private final EventRepository repository;
    private final CityRepository cityRepository;

    public EventService(EventRepository repository, CityRepository cityRepository) {
        this.repository = repository;
        this.cityRepository = cityRepository;
    }

    @Transactional(readOnly = true)
    public Page<EventDTO> findAll(Pageable pageable) {
        Page<Event> events = repository.findAll(pageable);
        return events.map(event -> new EventDTO(event));
    }

    @Transactional
    public EventDTO insert(EventDTO request) {
        Event event = new Event();
        copyDtoToEntity(event, request);
        event = repository.save(event);
        return new EventDTO(event);
    }

    private void copyDtoToEntity(Event event, EventDTO request) {
        event.setName(request.getName());
        event.setDate(request.getDate());
        event.setUrl(request.getUrl());
        event.setCity(cityRepository.findById(request.getCityId())
                .orElseThrow(() -> new RuntimeException("City not found")));
    }
}

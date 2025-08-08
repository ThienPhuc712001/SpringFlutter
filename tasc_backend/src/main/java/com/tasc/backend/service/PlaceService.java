package com.tasc.backend.service;

import com.tasc.backend.model.Place;
import com.tasc.backend.repository.PlaceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlaceService {
    
    @Autowired
    private PlaceRepository placeRepository;
    
    public List<Place> getAllPlaces() {
        return placeRepository.findAll();
    }
    
    public Place getPlaceById(Long id) {
        return placeRepository.findById(id).orElse(null);
    }
    
    public Place savePlace(Place place) {
        return placeRepository.save(place);
    }
    
    public void deletePlace(Long id) {
        placeRepository.deleteById(id);
    }
}


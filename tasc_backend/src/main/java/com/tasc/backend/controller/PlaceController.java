package com.tasc.backend.controller;

import com.tasc.backend.model.Place;
import com.tasc.backend.service.PlaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class PlaceController {
    
    @Autowired
    private PlaceService placeService;
    
    @GetMapping("/getAllPlace")
    public ResponseEntity<List<Place>> getAllPlace() {
        List<Place> places = placeService.getAllPlaces();
        return ResponseEntity.ok(places);
    }
    
    @GetMapping("/place/{id}")
    public ResponseEntity<Place> getPlaceById(@PathVariable Long id) {
        Place place = placeService.getPlaceById(id);
        if (place != null) {
            return ResponseEntity.ok(place);
        }
        return ResponseEntity.notFound().build();
    }
    
    @PostMapping("/place")
    public ResponseEntity<Place> createPlace(@RequestBody Place place) {
        Place savedPlace = placeService.savePlace(place);
        return ResponseEntity.ok(savedPlace);
    }
    
    @DeleteMapping("/place/{id}")
    public ResponseEntity<Void> deletePlace(@PathVariable Long id) {
        placeService.deletePlace(id);
        return ResponseEntity.ok().build();
    }
}


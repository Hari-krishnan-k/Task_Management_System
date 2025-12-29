package com.example.demo.service;

import com.example.demo.model.Wagon;
import com.example.demo.repository.WagonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WagonService {

    private final WagonRepository wagonRepository;

    public WagonService(WagonRepository wagonRepository) {
        this.wagonRepository = wagonRepository;
    }

    public Wagon saveWagon(Wagon wagon) {
        return wagonRepository.save(wagon);
    }

    public List<Wagon> getAllWagons() {
        return wagonRepository.findAll();
    }

    public Wagon getWagonById(Long id) {
        return wagonRepository.findById(id).orElse(null);
    }

    public void deleteWagon(Long id) {
        wagonRepository.deleteById(id);
    }
}

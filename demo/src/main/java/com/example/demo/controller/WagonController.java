package com.example.demo.controller;

import com.example.demo.model.Wagon;
import com.example.demo.service.WagonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wagons")
public class WagonController {

    private final WagonService wagonService;

    public WagonController(WagonService wagonService) {
        this.wagonService = wagonService;
    }

    // CREATE
    @PostMapping
    public Wagon createWagon(@RequestBody Wagon wagon) {
        return wagonService.saveWagon(wagon);
    }

    // READ ALL
    @GetMapping
    public List<Wagon> getAllWagons() {
        return wagonService.getAllWagons();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Wagon getWagon(@PathVariable Long id) {
        return wagonService.getWagonById(id);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteWagon(@PathVariable Long id) {
        wagonService.deleteWagon(id);
        return "Wagon deleted successfully";
    }
}

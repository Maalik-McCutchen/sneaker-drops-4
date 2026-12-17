package com.pluralsight.sneakerdrops.controllers;

import com.pluralsight.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.service.SneakerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// Receives every request that starts with /sneakers and decides the answer.
// The list itself now lives in the SneakerService: the controller asks the service and answers.
@RestController
@RequestMapping("/sneakers")
public class SneakerController {

    private final SneakerService sneakerService;

    // Spring calls this constructor and hands over the SneakerService it created (constructor injection).
    public SneakerController(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }

    // GET /sneakers: every sneaker.
    @GetMapping
    public List<Sneaker> getAll() {
        return sneakerService.getAll();
    }

    @GetMapping("/{id}")
    public Sneaker getById(@PathVariable int id) {

        Sneaker sneaker = sneakerService.getById(id);

        if (sneaker == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Sneaker id not found " + id);
        }

        return sneaker;
    }
}
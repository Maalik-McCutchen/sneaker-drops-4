package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.models.Sneaker;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// Holds the work on sneakers, so the controller only deals with requests and answers.
// The list is still kept in memory: the Sneaker class now makes the table, and reading rows comes next.
// @Service tells Spring to create one SneakerService (a bean) and hand it to whoever needs it.
@Service
public class SneakerService {



    public List<Sneaker> getAll() {
        return sneakers;
    }
}
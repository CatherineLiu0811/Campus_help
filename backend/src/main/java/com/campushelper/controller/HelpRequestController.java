package com.campushelper.controller;

import com.campushelper.domain.HelpRequest;
import com.campushelper.service.HelpRequestService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:4700")
@RestController
@RequestMapping("/api/requests")
public class HelpRequestController {

    private final HelpRequestService service;

    public HelpRequestController(HelpRequestService service) {
        this.service = service;
    }

    @GetMapping
    public List<HelpRequest> getRequests(@RequestParam(required = false) String status) {
        return service.getAll(status);
    }

    @PostMapping
    public HelpRequest create(@Valid @RequestBody HelpRequest request) {
        return service.create(request);
    }

    @PutMapping("/{id}")
    public HelpRequest update(@PathVariable String id, @Valid @RequestBody HelpRequest request) {
        return service.update(id, request);
    }

    @PatchMapping("/{id}/accept")
    public HelpRequest accept(@PathVariable String id, @RequestBody Map<String, String> payload) {
        return service.accept(id, payload.getOrDefault("acceptedBy", "Anonymous helper"));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.delete(id);
    }
}

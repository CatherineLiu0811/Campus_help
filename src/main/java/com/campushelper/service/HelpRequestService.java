package com.campushelper.service;

import com.campushelper.domain.HelpRequest;
import com.campushelper.domain.RequestStatus;
import com.campushelper.repository.HelpRequestRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

@Service
public class HelpRequestService {

    private final HelpRequestRepository repository;

    public HelpRequestService(HelpRequestRepository repository) {
        this.repository = repository;
    }

    public List<HelpRequest> getAll(String status) {
        if (status == null || status.isBlank()) {
            return repository.findAllByOrderByCreatedAtDesc();
        }
        return repository.findByStatusOrderByCreatedAtDesc(RequestStatus.valueOf(status.toUpperCase()));
    }

    public HelpRequest create(HelpRequest request) {
        request.setId(null);
        request.setCreatedAt(Instant.now());
        if (request.getStatus() == null) {
            request.setStatus(RequestStatus.OPEN);
        }
        return repository.save(request);
    }

    public HelpRequest update(String id, HelpRequest updated) {
        HelpRequest existing = findById(id);
        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        existing.setCategory(updated.getCategory());
        existing.setLocation(updated.getLocation());
        existing.setReward(updated.getReward());
        existing.setPostedBy(updated.getPostedBy());
        existing.setAcceptedBy(updated.getAcceptedBy());
        if (updated.getStatus() != null) {
            existing.setStatus(updated.getStatus());
        }
        return repository.save(existing);
    }

    public HelpRequest accept(String id, String acceptedBy) {
        HelpRequest existing = findById(id);
        existing.setStatus(RequestStatus.ACCEPTED);
        existing.setAcceptedBy(acceptedBy);
        return repository.save(existing);
    }

    public void delete(String id) {
        repository.deleteById(id);
    }

    private HelpRequest findById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Help request not found"));
    }
}

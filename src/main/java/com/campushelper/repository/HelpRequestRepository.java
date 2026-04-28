package com.campushelper.repository;

import com.campushelper.domain.HelpRequest;
import com.campushelper.domain.RequestStatus;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface HelpRequestRepository extends MongoRepository<HelpRequest, String> {
    List<HelpRequest> findByStatusOrderByCreatedAtDesc(RequestStatus status);
    List<HelpRequest> findAllByOrderByCreatedAtDesc();
}

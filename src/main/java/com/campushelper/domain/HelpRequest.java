package com.campushelper.domain;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "help_requests")
public class HelpRequest {

    @Id
    private String id;

    @NotBlank
    @Size(max = 120)
    private String title;

    @NotBlank
    @Size(max = 1000)
    private String description;

    @NotBlank
    @Size(max = 120)
    private String category;

    @NotBlank
    @Size(max = 120)
    private String location;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal reward;

    @Builder.Default
    private RequestStatus status = RequestStatus.OPEN;

    @Size(max = 120)
    private String postedBy;

    @Size(max = 120)
    private String acceptedBy;

    @Builder.Default
    private Instant createdAt = Instant.now();
}

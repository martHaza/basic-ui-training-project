package lv.bootcamp.shelter.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lv.bootcamp.shelter.model.AnimalStatus;
import lv.bootcamp.shelter.model.AnimalType;

/**
 * Response body for a single animal returned by the API.
 * {@code adoptionNote} is only populated for ADMIN callers (see AnimalService#toResponse) —
 * everyone else just sees the plain {@code status}.
 */
public record AnimalResponse(
        @Schema(description = "Unique animal ID") Long id,
        @Schema(description = "Animals name") String name,
        @Schema(description = "Type of animal") AnimalType type,
        @Schema(description = "Breed") String breed,
        @Schema(description = "Age in years") Integer age,
        @Schema(description = "Short description of personality") String description,
        @Schema(description = "Current adoption status") AnimalStatus status,
        @Schema(description = "URL or path to the animals photo") String imageUrl,
        @Schema(description = "Adoption note, visible to admins only") String adoptionNote
) {}

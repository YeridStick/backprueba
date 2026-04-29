package co.pruebas.model.touristplace;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TouristPlaceReviewDto {
    private String sitioId;
    private String reviewId;
    private String comment;
    private Double rating;
    private String createdAt;
}
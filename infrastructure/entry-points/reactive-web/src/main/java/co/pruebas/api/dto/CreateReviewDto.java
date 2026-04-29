package co.pruebas.api.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateReviewDto {
    private String sitioId;
    private String comment;
    private Double rating;
}

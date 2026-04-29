package co.pruebas.model.touristplace;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TouristPlaceVisitDto {
    private String sitioId;
    private String day;
    private Long visits;
}
package co.pruebas.model.touristplace;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TourisPlaceMetadataDto {
    private String sitioId;
    private String name;
    private String description;
    private String categoryId;
    private String categoryName;
    private String categoryDescription;
    private String municipio;
    private String department;
    private String address;
    private String latitude;
    private String longitude;
    private Double rating;
    private Boolean isActive;
    private Boolean isVerified;
    private String createdAt;
}

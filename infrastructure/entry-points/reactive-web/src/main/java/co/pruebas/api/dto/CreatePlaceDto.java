package co.pruebas.api.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class CreatePlaceDto {
    private String name;
    private String description;

    private String municipio;
    private String department;
    private String address;
    private String latitude;
    private String longitude;
    private Double rating;
    private Boolean isActive;
    private Boolean isVerified;
    private String createdAt;

    private String categoryId;
}
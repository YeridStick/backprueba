package co.pruebas.model.touristplace;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class TouristPlace {
    private String pk;
    private String sk;
    private String entityType;

    private String sitioId;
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
    private String categoryName;
    private String categoryDescription;

    private String reviewId;
    private String comment;

    private String day;
    private Long visits;
}

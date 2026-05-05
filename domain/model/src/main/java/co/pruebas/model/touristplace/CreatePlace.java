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
public class CreatePlace {
    private String name;
    private String description;
    private String address;
    private String latitude;
    private String longitude;
    private String municipio;
    private String department;
    private String categoryName;
    private String categoryDescription;
}

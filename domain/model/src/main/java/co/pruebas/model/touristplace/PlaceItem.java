package co.pruebas.model.touristplace;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class PlaceItem {
    private String sitioId;
    private String name;
    private String description;
    private String address;
    private String latitude;
    private String longitude;
    private String municipio;
    private String department;
}

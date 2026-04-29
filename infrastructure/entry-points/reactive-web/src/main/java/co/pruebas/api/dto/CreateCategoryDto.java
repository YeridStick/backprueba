package co.pruebas.api.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateCategoryDto {
    private String categoryId;
    private String categoryName;
    private String categoryDescription;
}

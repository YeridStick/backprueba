package co.pruebas.model.category;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class CategoryItem {
    private String categoryId;
    private String categoryName;
    private String categoryDescription;
}

package co.pruebas.dynamodb.entity;

import lombok.*;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbAttribute;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbSortKey;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@DynamoDbBean
public class TouristPlaceEntity {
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

    @DynamoDbPartitionKey
    @DynamoDbAttribute("PK")
    public String getPk() {
        return pk;
    }

    @DynamoDbSortKey
    @DynamoDbAttribute("SK")
    public String getSk() {
        return sk;
    }
}

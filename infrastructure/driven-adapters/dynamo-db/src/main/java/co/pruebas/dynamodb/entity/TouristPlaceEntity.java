package co.pruebas.dynamodb.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbSortKey;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@DynamoDbBean
public class TouristPlaceEntity {
    private String pk;
    private String sk;
    private String entityType;

    private Long sitioId;
    private String name;
    private String description;
    private String category;
    private String municipio;
    private String department;
    private String address;
    private String latitude;
    private String longitude;
    private Double rating;
    private Boolean isActive;
    private Boolean isVerified;
    private String createdAt;

    private Long reviewId;
    private String comment;

    private String day;
    private Long visits;

    @DynamoDbPartitionKey
    public String getPk() {
        return pk;
    }

    @DynamoDbSortKey
    public String getSk() {
        return sk;
    }
}

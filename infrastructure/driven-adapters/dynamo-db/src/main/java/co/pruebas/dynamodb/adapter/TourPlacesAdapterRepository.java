package co.pruebas.dynamodb.adapter;

import co.pruebas.dynamodb.entity.TouristPlaceEntity;
import co.pruebas.dynamodb.helper.TemplateAdapterOperations;
import co.pruebas.dynamodb.util.TouristPlaceEntityType;
import co.pruebas.dynamodb.util.TouristPlaceKeys;
import co.pruebas.model.touristplace.*;
import co.pruebas.model.touristplace.gateways.TouristPlaceRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;
import software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClient;

import java.time.LocalDateTime;
import java.util.UUID;

@Repository
public class TourPlacesAdapterRepository
        extends TemplateAdapterOperations<TouristPlace, String, TouristPlaceEntity>
        implements TouristPlaceRepository {

    private static final String TABLE_NAME = "turismo_dynamodb_lab";

    public TourPlacesAdapterRepository(
            DynamoDbEnhancedAsyncClient connectionFactory,
            ObjectMapper mapper,
            DynamoDbAsyncClient dynamoDbAsyncClient
    ) {
        super(
                connectionFactory,
                mapper,
                entity -> mapper.map(entity, TouristPlace.class),
                TABLE_NAME,
                dynamoDbAsyncClient
        );
    }

    @Override
    public Mono<TouristPlace> createTourisPlace(TouristPlace touristPlace) {
        String sitioId = UUID.randomUUID().toString();

        TouristPlace metadata = touristPlace.toBuilder()
                .sitioId(sitioId)
                .pk(TouristPlaceKeys.sitePk(sitioId))
                .sk(TouristPlaceKeys.metadataSk())
                .entityType(TouristPlaceEntityType.SITE.name())
                .name(touristPlace.getName())
                .description(touristPlace.getDescription())
                .address(touristPlace.getAddress())
                .latitude(touristPlace.getLatitude())
                .longitude(touristPlace.getLongitude())
                .isActive(true)
                .isVerified(false)
                .createdAt(LocalDateTime.now().toString())
                .build();

        TouristPlace listSiteItems = touristPlace.toBuilder()
                .pk(TouristPlaceKeys.placesPk())
                .sk(TouristPlaceKeys.sitePk(touristPlace.getSitioId()))
                .entityType("SITE_LIST")
                .name(touristPlace.getName())
                .description(touristPlace.getDescription())
                .build();

        TouristPlace categoryItem = touristPlace.toBuilder()
                .pk(TouristPlaceKeys.categoryPk(touristPlace.getCategoryId()))
                .sk(TouristPlaceKeys.sitePk(touristPlace.getSitioId()))
                .entityType("SITE_CATEGORY")
                .categoryName(touristPlace.getCategoryName())
                .description(touristPlace.getCategoryDescription())
                .build();

        return save(metadata)
                .then(save(listSiteItems))
                .then(save(categoryItem))
                .thenReturn(metadata);
    }

    @Override
    public Flux<TouristPlace> findAllPlaces() {
        return queryBySortKeyPrefix(
                TouristPlaceKeys.placesPk(),
                TouristPlaceKeys.sitePrefix());
    }

    @Override
    public Mono<TouristPlace> sitiofindById(String siteId) {
        return queryByKey(TouristPlaceKeys.placesPk(), TouristPlaceKeys.sitePk(siteId)).next();
    }


    @Override
    public Mono<TouristPlace> createCategory(TouristPlace touristPlace) {
        TouristPlace categoryMetadata = touristPlace.toBuilder()
                .pk(TouristPlaceKeys.categoryPk(touristPlace.getCategoryId()))
                .sk(TouristPlaceKeys.metadataSk())
                .entityType(TouristPlaceEntityType.CATEGORY.name())
                .build();

        TouristPlace categoryListItem = touristPlace.toBuilder()
                .pk(TouristPlaceKeys.category())
                .sk(TouristPlaceKeys.categoryPk(touristPlace.getCategoryId()))
                .entityType("CATEGORY_LIST")
                .categoryId(touristPlace.getCategoryId())
                .categoryName(touristPlace.getCategoryName())
                .build();

        return save(categoryMetadata)
                .then(save(categoryListItem))
                .thenReturn(categoryMetadata);
    }

    @Override
    public Mono<TouristPlace> createVisit(TouristPlace touristPlace) {
        String pk = TouristPlaceKeys.sitePk(touristPlace.getSitioId());

        TouristPlace visitToSave = touristPlace.toBuilder()
                .pk(pk)
                .sk(TouristPlaceKeys.visitSk(touristPlace.getDay()))
                .entityType(TouristPlaceEntityType.VISIT.name())
                .build();

        return incrementCounter(pk, TouristPlaceKeys.visitDaySk(touristPlace.getDay()),"visits")
                .then(incrementCounter(pk, TouristPlaceKeys.visitMonthSk(touristPlace.getDay()),"visits"))
                .then(incrementCounter(pk, TouristPlaceKeys.visitYearSk(touristPlace.getDay()),"visits"))
                .then(incrementCounter(pk, TouristPlaceKeys.metadataSk(), "visits"))
                .then(save(visitToSave))
                .thenReturn(touristPlace);
    }

    @Override
    public Mono<TouristPlace> createReview(TouristPlace touristPlace) {
        String pk = TouristPlaceKeys.sitePk(touristPlace.getSitioId());

        TouristPlace reviewToSave = touristPlace.toBuilder()
                .pk(pk)
                .sk(TouristPlaceKeys.reviewSk(touristPlace.getReviewId()))
                .entityType(TouristPlaceEntityType.REVIEW.name())
                .createdAt(LocalDateTime.now().toString())
                .build();

        return save(reviewToSave)
                .then(incrementCounter(pk, TouristPlaceKeys.metadataSk(), "reviewsCount"))
                .thenReturn(reviewToSave);
    }

    @Override
    public Mono<TourisPlaceMetadataDto> getMetadata(String sitioId) {
        return queryByKey(
                TouristPlaceKeys.sitePk(sitioId),
                TouristPlaceKeys.metadataSk()
        )
                .next()
                .map(this::toMetadataDto);
    }

    @Override
    public Flux<TouristPlaceReviewDto> getReviews(String sitioId) {
        return queryBySortKeyPrefix(
                TouristPlaceKeys.sitePk(sitioId),
                TouristPlaceKeys.reviewPrefix()
        )
                .map(this::toReviewDto);
    }

    @Override
    public Flux<TouristPlaceVisitDto> getVisits(String sitioId) {
        return queryBySortKeyPrefix(
                TouristPlaceKeys.sitePk(sitioId),
                TouristPlaceKeys.visitPrefix()
        )
                .map(this::toVisitDto);
    }

    @Override
    public Flux<TouristPlace> getAllCategory() {
        return queryBySortKeyPrefix(
                TouristPlaceKeys.category(),
                TouristPlaceKeys.categoryPrefix()

        );
    }

    @Override
    public Mono<TouristPlace> getTouristPlaceById(String placeId) {
        return queryByKey(
                TouristPlaceKeys.sitePk(placeId),
                TouristPlaceKeys.metadataSk()
        ).next();
    }

    @Override
    public Mono<TouristPlace> getTouristPlaceById(String placeId, String sortKey) {
        return queryByKey(
                TouristPlaceKeys.sitePk(placeId),
                sortKey
        ).next();
    }


    private TourisPlaceMetadataDto toMetadataDto(TouristPlace place) {
        return TourisPlaceMetadataDto.builder()
                .sitioId(place.getSitioId())
                .name(place.getName())
                .description(place.getDescription())
                .categoryId(place.getCategoryId())
                .categoryName(place.getCategoryName())
                .categoryDescription(place.getCategoryDescription())
                .municipio(place.getMunicipio())
                .department(place.getDepartment())
                .address(place.getAddress())
                .latitude(place.getLatitude())
                .longitude(place.getLongitude())
                .rating(place.getRating())
                .isActive(place.getIsActive())
                .isVerified(place.getIsVerified())
                .createdAt(place.getCreatedAt())
                .build();
    }

    private TouristPlaceReviewDto toReviewDto(TouristPlace place) {
        return TouristPlaceReviewDto.builder()
                .sitioId(place.getSitioId())
                .reviewId(place.getReviewId())
                .comment(place.getComment())
                .rating(place.getRating())
                .createdAt(place.getCreatedAt())
                .build();
    }

    private TouristPlaceVisitDto toVisitDto(TouristPlace place) {
        return TouristPlaceVisitDto.builder()
                .sitioId(place.getSitioId())
                .day(place.getDay())
                .visits(place.getVisits())
                .build();
    }
}
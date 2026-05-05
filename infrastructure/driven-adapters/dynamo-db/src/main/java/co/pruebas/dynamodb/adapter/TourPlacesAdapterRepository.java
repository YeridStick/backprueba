package co.pruebas.dynamodb.adapter;

import co.pruebas.dynamodb.entity.TouristPlaceEntity;
import co.pruebas.dynamodb.helper.TemplateAdapterOperations;
import co.pruebas.dynamodb.util.TouristPlaceEntityType;
import co.pruebas.dynamodb.util.TouristPlaceKeys;
import co.pruebas.model.category.CategoryItem;
import co.pruebas.model.category.CreateCategory;
import co.pruebas.model.review.CreateReview;
import co.pruebas.model.touristplace.*;
import co.pruebas.model.touristplace.gateways.TouristPlaceRepository;
import co.pruebas.model.visitday.CreateVisit;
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
    public Mono<TouristPlace> createTourisPlace(CreatePlace createPlace) {
        String sitioId = UUID.randomUUID().toString();
        String categoryId = UUID.randomUUID().toString();

        TouristPlace metadata = TouristPlace.builder()
                .sitioId(sitioId)
                .pk(TouristPlaceKeys.sitePk(sitioId))
                .sk(TouristPlaceKeys.metadataSk())
                .entityType(TouristPlaceEntityType.SITE.name())
                .name(createPlace.getName())
                .description(createPlace.getDescription())
                .address(createPlace.getAddress())
                .latitude(createPlace.getLatitude())
                .longitude(createPlace.getLongitude())
                .municipio(createPlace.getMunicipio())
                .department(createPlace.getDepartment())
                .categoryId(TouristPlaceKeys.categoryPk(categoryId))
                .isActive(true)
                .isVerified(false)
                .createdAt(LocalDateTime.now().toString())
                .build();

        TouristPlace listSiteItems = TouristPlace.builder()
                .pk(TouristPlaceKeys.placesPk())
                .sk(TouristPlaceKeys.sitePk(sitioId))
                .entityType("SITE_LIST")
                .name(createPlace.getName())
                .description(createPlace.getDescription())
                .address(createPlace.getAddress())
                .latitude(createPlace.getLatitude())
                .longitude(createPlace.getLongitude())
                .municipio(createPlace.getMunicipio())
                .department(createPlace.getDepartment())
                .build();

        TouristPlace categoryItem = TouristPlace.builder()
                .pk(TouristPlaceKeys.categoryPk(categoryId))
                .sk(TouristPlaceKeys.sitePk(sitioId))
                .entityType("SITE_CATEGORY")
                .categoryId(TouristPlaceKeys.categoryPk(categoryId))
                .categoryName(createPlace.getCategoryName())
                .build();

        return save(metadata)
                .then(save(listSiteItems))
                .then(save(categoryItem))
                .thenReturn(metadata);
    }

    @Override
    public Flux<PlaceItem> findAllPlaces() {
        return queryBySortKeyPrefix(
                TouristPlaceKeys.placesPk(),
                TouristPlaceKeys.sitePrefix()).map(this::toPlaceItem);
    }

    @Override
    public Mono<TouristPlace> sitiofindById(String siteId) {
        return queryByKey(TouristPlaceKeys.placesPk(), TouristPlaceKeys.sitePk(siteId)).next();
    }


    @Override
    public Mono<CategoryItem> createCategory(CreateCategory createCategory) {
        String categoryId = UUID.randomUUID().toString();

        TouristPlace categoryMetadata = TouristPlace.builder()
                .pk(TouristPlaceKeys.categoryPk(categoryId))
                .sk(TouristPlaceKeys.metadataSk())
                .entityType(TouristPlaceEntityType.CATEGORY.name())
                .categoryId(categoryId)
                .categoryName(createCategory.getCategoryName())
                .categoryDescription(createCategory.getCategoryDescription())
                .build();

        TouristPlace categoryListItem = TouristPlace.builder()
                .pk(TouristPlaceKeys.category())
                .sk(TouristPlaceKeys.categoryPk(createCategory.getCategoryId()))
                .entityType("CATEGORY_LIST")
                .categoryId(createCategory.getCategoryId())
                .categoryName(createCategory.getCategoryName())
                .categoryDescription(createCategory.getCategoryDescription())
                .build();

        return save(categoryMetadata)
                .then(save(categoryListItem))
                .thenReturn(categoryMetadata).map(this::toCategoryItem);
    }

    @Override
    public Mono<CreateVisit> createVisit(CreateVisit createVisit) {
        String pk = TouristPlaceKeys.sitePk(createVisit.getSitioId());

        TouristPlace visitToSave = TouristPlace.builder()
                .pk(pk)
                .sk(TouristPlaceKeys.visitSk(createVisit.getDay()))
                .entityType(TouristPlaceEntityType.VISIT.name())
                .sitioId(createVisit.getSitioId())
                .day(createVisit.getDay())
                .build();

        return incrementCounter(pk, TouristPlaceKeys.visitDaySk(createVisit.getDay()),"visits")
                .then(incrementCounter(pk, TouristPlaceKeys.visitMonthSk(createVisit.getDay()),"visits"))
                .then(incrementCounter(pk, TouristPlaceKeys.visitYearSk(createVisit.getDay()),"visits"))
                .then(incrementCounter(pk, TouristPlaceKeys.metadataSk(), "visits"))
                .then(save(visitToSave))
                .thenReturn(createVisit);
    }

    @Override
    public Mono<CreateReview> createReview(CreateReview createReview) {
        String reviewId = UUID.randomUUID().toString();
        String pk = TouristPlaceKeys.sitePk(createReview.getSitioId());

        TouristPlace reviewToSave = TouristPlace.builder()
                .pk(pk)
                .sk(TouristPlaceKeys.reviewSk(reviewId))
                .entityType(TouristPlaceEntityType.REVIEW.name())
                .sitioId(createReview.getSitioId())
                .reviewId(reviewId)
                .comment(createReview.getComment())
                .rating(createReview.getRating())
                .createdAt(LocalDateTime.now().toString())
                .build();

        return save(reviewToSave)
                .then(incrementCounter(pk, TouristPlaceKeys.metadataSk(), "reviewsCount"))
                .thenReturn(createReview);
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
    public Flux<CategoryItem> getAllCategory() {
        return queryBySortKeyPrefix(TouristPlaceKeys.category(), TouristPlaceKeys.categoryPrefix())
                .map(this::toCategoryItem);
    }

    @Override
    public Mono<Void> deleteCategory(String categoryId) {
        String categoryPk = TouristPlaceKeys.categoryPk(categoryId);

        return queryBySortKeyPrefix(categoryPk, TouristPlaceKeys.sitePrefix())
                .flatMap(item -> deleteByKey(item.getPk(), item.getSk()))
                .then(deleteByKey(categoryPk, TouristPlaceKeys.metadataSk()))
                .then(deleteByKey(TouristPlaceKeys.category(), categoryPk));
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

    private CategoryItem toCategoryItem(TouristPlace place) {
        return CategoryItem.builder()
                .categoryId(place.getCategoryId())
                .categoryDescription(place.getCategoryDescription())
                .categoryName(place.getCategoryName())
                .build();
    }

    private PlaceItem toPlaceItem(TouristPlace place) {
        return PlaceItem.builder()
                .sitioId(place.getSk())
                .name(place.getName())
                .description(place.getDescription())
                .address(place.getAddress())
                .latitude(place.getLatitude())
                .longitude(place.getLongitude())
                .municipio(place.getMunicipio())
                .department(place.getDepartment())
                .build();
    }
}
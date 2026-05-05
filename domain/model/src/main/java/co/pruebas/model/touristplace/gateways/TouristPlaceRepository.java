package co.pruebas.model.touristplace.gateways;

import co.pruebas.model.category.CategoryItem;
import co.pruebas.model.category.CreateCategory;
import co.pruebas.model.review.CreateReview;
import co.pruebas.model.touristplace.*;
import co.pruebas.model.visitday.CreateVisit;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface TouristPlaceRepository {
    Mono<TouristPlace> createTourisPlace(CreatePlace createPlace);
    Flux<PlaceItem> findAllPlaces();
    Mono<TouristPlace> sitiofindById(String siteId);
    Mono<CategoryItem> createCategory(CreateCategory createCategory);
    Mono<CreateVisit> createVisit(CreateVisit createVisit);
    Mono<CreateReview> createReview(CreateReview createReview);
    Mono<TourisPlaceMetadataDto> getMetadata(String sitioId);
    Flux<TouristPlaceReviewDto> getReviews(String sitioId);
    Flux<TouristPlaceVisitDto> getVisits(String sitioId);
    Flux<CategoryItem> getAllCategory();
    Mono<Void> deleteCategory(String categoryId);
    Mono<TouristPlace> getTouristPlaceById(String id);
    Mono<TouristPlace> getTouristPlaceById(String placeId, String sortKey);
}

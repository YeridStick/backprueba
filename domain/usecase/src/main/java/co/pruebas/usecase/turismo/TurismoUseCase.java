package co.pruebas.usecase.turismo;

import co.pruebas.model.category.CategoryItem;
import co.pruebas.model.category.CreateCategory;
import co.pruebas.model.review.CreateReview;
import co.pruebas.model.touristplace.*;
import co.pruebas.model.touristplace.gateways.TouristPlaceRepository;
import co.pruebas.model.visitday.CreateVisit;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class TurismoUseCase {
    private final TouristPlaceRepository touristPlaceRepository;



    public Flux<PlaceItem> getAllPlaces() {
        return touristPlaceRepository.findAllPlaces()
                .onErrorResume(error -> Flux.error(new RuntimeException("Error fetching tourist places: " + error.getMessage(), error)));
    }

    public Mono<TouristPlace> createTouristPlace(CreatePlace createPlace) {
        return touristPlaceRepository.createTourisPlace(createPlace)
                .onErrorResume(error -> Mono.error(new RuntimeException("Error creating tourist place: " + error.getMessage(), error)));
    }

    public Mono<TouristPlace> touristPlaceFindById(String siteId) {
        return touristPlaceRepository.sitiofindById(siteId)
                .onErrorResume(error -> Mono.error(new RuntimeException("Error tourist place findById: " + error.getMessage(), error)));
    }

    public Mono<TouristPlace> getTouristPlaceById(String id) {
        return touristPlaceRepository.getTouristPlaceById(id)
                .onErrorResume(error -> Mono.error(new RuntimeException("Error fetching place by id " + id + ": " + error.getMessage(), error)));
    }

    public Mono<CategoryItem> saveCategory(CreateCategory createCategory) {
        return touristPlaceRepository.createCategory(createCategory)
                .onErrorResume(error -> Mono.error(new RuntimeException("Error saving category place: " + error.getMessage(), error)));
    }

    public Mono<CreateVisit> saveVisit(CreateVisit createVisit) {
        return touristPlaceRepository.createVisit(createVisit)
                .onErrorResume(error -> Mono.error(new RuntimeException("Error saving visit place: " + error.getMessage(), error)));
    }

    public Mono<CreateReview> saveReview(CreateReview createReview) {
        return touristPlaceRepository.createReview(createReview)
                .onErrorResume(error -> Mono.error(new RuntimeException("Error saving review place: " + error.getMessage(), error)));
    }

    public Mono<TourisPlaceMetadataDto> metadataFindBySiteId(String siteId) {
        return touristPlaceRepository.getMetadata(siteId)
                .onErrorResume(error -> Mono.error(new RuntimeException("Error fetching metadata for tourist place: " + error.getMessage(), error)));
    }

    public  Flux<TouristPlaceReviewDto> reviewFindBySiteId(String siteId) {
        return touristPlaceRepository.getReviews(siteId)
                .onErrorResume(error -> Mono.error(new RuntimeException("Error fetching reviews for tourist place: " + error.getMessage(), error)));
    }

    public  Flux<TouristPlaceVisitDto> visitFindBySiteId(String siteId) {
        return touristPlaceRepository.getVisits(siteId)
                .onErrorResume(error -> Mono.error(new RuntimeException("Error fetching visits for tourist place: " + error.getMessage(), error)));
    }

    public Flux<CategoryItem> categoryFindAll() {
        return touristPlaceRepository.getAllCategory()
                .onErrorResume(error -> Mono.error(new RuntimeException("Error fetching category places: " + error.getMessage(), error)));
    }

    public Mono<Void> deleteCategory(String categoryId) {
        return touristPlaceRepository.deleteCategory(categoryId)
                .onErrorResume(error -> Mono.error(new RuntimeException("Error deleting category: " + error.getMessage(), error)));
    }

    public Mono<TouristPlace> getTouristPlaceByIds(String partitionKey, String sortKey) {
        return touristPlaceRepository.getTouristPlaceById(partitionKey, sortKey)
                .onErrorResume(error -> Mono.error(new RuntimeException("Error fetching place by keys: " + error.getMessage(), error)));
    }
}

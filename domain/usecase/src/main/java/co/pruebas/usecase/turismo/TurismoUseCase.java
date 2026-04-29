package co.pruebas.usecase.turismo;

import co.pruebas.model.touristplace.TourisPlaceMetadataDto;
import co.pruebas.model.touristplace.TouristPlace;
import co.pruebas.model.touristplace.TouristPlaceReviewDto;
import co.pruebas.model.touristplace.TouristPlaceVisitDto;
import co.pruebas.model.touristplace.gateways.TouristPlaceRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class TurismoUseCase {
    private final TouristPlaceRepository touristPlaceRepository;



    public Flux<TouristPlace> getAllPlaces() {
        return touristPlaceRepository.findAllPlaces()
                .onErrorResume(error -> Flux.error(new RuntimeException("Error fetching tourist places: " + error.getMessage(), error)));
    }

    public Mono<TouristPlace> createTouristPlace(TouristPlace touristPlace) {
        return touristPlaceRepository.createTourisPlace(touristPlace)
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

    public Mono<TouristPlace> saveCategory(TouristPlace touristPlace) {
        return touristPlaceRepository.createCategory(touristPlace)
                .onErrorResume(error -> Mono.error(new RuntimeException("Error saving category place: " + error.getMessage(), error)));
    }

    public Mono<TouristPlace> saveVisit(TouristPlace touristPlace) {
        return touristPlaceRepository.createVisit(touristPlace)
                .onErrorResume(error -> Mono.error(new RuntimeException("Error saving visit place: " + error.getMessage(), error)));
    }

    public Mono<TouristPlace> saveReview(TouristPlace touristPlace) {
        return touristPlaceRepository.createReview(touristPlace)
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

    public Flux<TouristPlace> categoryFindAll() {
        return touristPlaceRepository.getAllCategory()
                .onErrorResume(error -> Mono.error(new RuntimeException("Error fetching category places: " + error.getMessage(), error)));
    }

    public Mono<TouristPlace> getTouristPlaceByIds(String partitionKey, String sortKey) {
        return touristPlaceRepository.getTouristPlaceById(partitionKey, sortKey)
                .onErrorResume(error -> Mono.error(new RuntimeException("Error fetching place by keys: " + error.getMessage(), error)));
    }
}

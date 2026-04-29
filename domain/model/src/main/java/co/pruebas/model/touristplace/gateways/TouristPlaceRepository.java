package co.pruebas.model.touristplace.gateways;

import co.pruebas.model.touristplace.TourisPlaceMetadataDto;
import co.pruebas.model.touristplace.TouristPlace;
import co.pruebas.model.touristplace.TouristPlaceReviewDto;
import co.pruebas.model.touristplace.TouristPlaceVisitDto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface TouristPlaceRepository {
    Mono<TouristPlace> createTourisPlace(TouristPlace touristPlace);
    Flux<TouristPlace> findAllPlaces();
    Mono<TouristPlace> sitiofindById(String siteId);
    Mono<TouristPlace> createCategory(TouristPlace touristPlace);
    Mono<TouristPlace> createVisit(TouristPlace touristPlace);
    Mono<TouristPlace> createReview(TouristPlace touristPlace);
    Mono<TourisPlaceMetadataDto> getMetadata(String sitioId);
    Flux<TouristPlaceReviewDto> getReviews(String sitioId);
    Flux<TouristPlaceVisitDto> getVisits(String sitioId);
    Flux<TouristPlace> getAllCategory();
    Mono<TouristPlace> getTouristPlaceById(String id);
    Mono<TouristPlace> getTouristPlaceById(String placeId, String sortKey);
}

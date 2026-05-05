package co.pruebas.api;

import co.pruebas.api.dto.CreatePlaceDto;
import co.pruebas.model.category.CreateCategory;
import co.pruebas.model.review.CreateReview;
import co.pruebas.model.touristplace.CreatePlace;
import co.pruebas.model.touristplace.TourisPlaceMetadataDto;
import co.pruebas.model.touristplace.TouristPlace;
import co.pruebas.model.visitday.CreateVisit;
import co.pruebas.usecase.turismo.TurismoUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {

    private final TurismoUseCase turismoUseCase;

    public Mono<ServerResponse> getAllPlaces(ServerRequest request) {
        return turismoUseCase.getAllPlaces()
                .collectList()
                .flatMap(places -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(places))
                .onErrorResume(this::handleError);
    }

    public Mono<ServerResponse> createPlace(ServerRequest request) {
        return request.bodyToMono(CreatePlace.class)
                .flatMap(turismoUseCase::createTouristPlace)
                .flatMap(place -> ServerResponse.status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(place))
                .onErrorResume(this::handleError);
    }

    public Mono<ServerResponse> touristPlaceFindById(ServerRequest request) {
        String siteId = request.pathVariable("siteId");

        return turismoUseCase.touristPlaceFindById(siteId)
                .flatMap(place -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(place))
                .switchIfEmpty(ServerResponse.notFound().build())
                .onErrorResume(this::handleError);
    }

    public Mono<ServerResponse> getPlaceById(ServerRequest request) {
        String id = request.pathVariable("id");

        return turismoUseCase.getTouristPlaceById(id)
                .flatMap(place -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(place))
                .switchIfEmpty(ServerResponse.notFound().build())
                .onErrorResume(this::handleError);
    }

    public Mono<ServerResponse> saveCategory(ServerRequest request) {
        return request.bodyToMono(CreateCategory.class)
                .flatMap(turismoUseCase::saveCategory)
                .flatMap(category -> ServerResponse.status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(category))
                .onErrorResume(this::handleError);
    }

    public Mono<ServerResponse> deleteCategory(ServerRequest request) {
        String categoryId = request.pathVariable("categoryId");

        return turismoUseCase.deleteCategory(categoryId)
                .then(ServerResponse.noContent().build())
                .onErrorResume(this::handleError);
    }

    public Mono<ServerResponse> saveVisit(ServerRequest request) {
        return request.bodyToMono(CreateVisit.class)
                .flatMap(turismoUseCase::saveVisit)
                .flatMap(visit -> ServerResponse.status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(visit))
                .onErrorResume(this::handleError);
    }

    public Mono<ServerResponse> saveReview(ServerRequest request) {
        return request.bodyToMono(CreateReview.class)
                .flatMap(turismoUseCase::saveReview)
                .flatMap(review -> ServerResponse.status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(review))
                .onErrorResume(this::handleError);
    }

    public Mono<ServerResponse> metadataFindBySiteId(ServerRequest request) {
        String siteId = request.pathVariable("siteId");

        return turismoUseCase.metadataFindBySiteId(siteId)
                .flatMap(metadata -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(metadata))
                .switchIfEmpty(ServerResponse.notFound().build())
                .onErrorResume(this::handleError);
    }

    public Mono<ServerResponse> reviewFindBySiteId(ServerRequest request) {
        String siteId = request.pathVariable("siteId");

        return turismoUseCase.reviewFindBySiteId(siteId)
                .collectList()
                .flatMap(reviews -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(reviews))
                .onErrorResume(this::handleError);
    }

    public Mono<ServerResponse> visitFindBySiteId(ServerRequest request) {
        String siteId = request.pathVariable("siteId");

        return turismoUseCase.visitFindBySiteId(siteId)
                .collectList()
                .flatMap(visits -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(visits))
                .onErrorResume(this::handleError);
    }

    public Mono<ServerResponse> categoryFindAll(ServerRequest request) {
        return turismoUseCase.categoryFindAll()
                .collectList()
                .flatMap(categories -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(categories))
                .onErrorResume(this::handleError);
    }

    public Mono<ServerResponse> getPlaceByKeys(ServerRequest request) {
        String partitionKey = request.queryParam("pk")
                .orElseThrow(() -> new IllegalArgumentException("Query param 'pk' is required"));

        String sortKey = request.queryParam("sk")
                .orElseThrow(() -> new IllegalArgumentException("Query param 'sk' is required"));

        return turismoUseCase.getTouristPlaceByIds(partitionKey, sortKey)
                .flatMap(place -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(place))
                .switchIfEmpty(ServerResponse.notFound().build())
                .onErrorResume(this::handleError);
    }

    private Mono<ServerResponse> handleError(Throwable error) {
        return ServerResponse.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(new ErrorResponse(error.getMessage()));
    }

    public record ErrorResponse(String message) {
    }
}
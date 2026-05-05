package co.pruebas.api;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
@RequiredArgsConstructor
public class RouterRest {

    private static final String BASE_PATH = "/api/v1/tourism";

    @Bean
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return route(GET(BASE_PATH + "/places"), handler::getAllPlaces)
                .andRoute(POST(BASE_PATH + "/places"), handler::createPlace)

                .andRoute(GET(BASE_PATH + "/places/{id}"), handler::getPlaceById)
                .andRoute(GET(BASE_PATH + "/places/site/{siteId}"), handler::touristPlaceFindById)
                .andRoute(GET(BASE_PATH + "/places/search/by-keys"), handler::getPlaceByKeys)

                .andRoute(POST(BASE_PATH + "/categories"), handler::saveCategory)
                .andRoute(GET(BASE_PATH + "/categories"), handler::categoryFindAll)
                .andRoute(DELETE(BASE_PATH + "/categories/{categoryId}"), handler::deleteCategory)

                .andRoute(POST(BASE_PATH + "/visits"), handler::saveVisit)
                .andRoute(GET(BASE_PATH + "/places/{siteId}/visits"), handler::visitFindBySiteId)

                .andRoute(POST(BASE_PATH + "/reviews"), handler::saveReview)
                .andRoute(GET(BASE_PATH + "/places/{siteId}/reviews"), handler::reviewFindBySiteId)

                .andRoute(GET(BASE_PATH + "/places/{siteId}/metadata"), handler::metadataFindBySiteId);
    }
}
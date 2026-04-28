package co.pruebas.dynamodb.adapter;

import co.pruebas.dynamodb.entity.TouristPlaceEntity;
import co.pruebas.dynamodb.helper.TemplateAdapterOperations;
import co.pruebas.model.touristplace.TouristPlace;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedAsyncClient;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryEnhancedRequest;
import software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;

@Repository
public class TourPlacesAdapterRepository extends TemplateAdapterOperations<TouristPlace, String, TouristPlaceEntity> /* implements Gateway from domain */ {
    private final DynamoDbAsyncClient amazonDynamoDBAsync;

    public TourPlacesAdapterRepository(DynamoDbEnhancedAsyncClient connectionFactory, ObjectMapper mapper, @Qualifier("amazonDynamoDBAsync") DynamoDbAsyncClient amazonDynamoDBAsync) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(connectionFactory, mapper, d -> mapper.map(d, TouristPlace.class /*domain model*/), "table_name", "secondary_index" /*index is optional*/);
        this.amazonDynamoDBAsync = amazonDynamoDBAsync;
    }

    public Flux<TouristPlace> getTouristPlaces() {
        QueryEnhancedRequest queryRequest = QueryEnhancedRequest.builder()
                .queryConditional(
                        QueryConditional.keyEqualTo(
                                Key.builder()
                                        .partitionValue(AttributeValue.builder().s("PLACES").build())
                                        .build()
                        )
                ).build();

        return query(queryRequest).flatMapMany(Flux::fromIterable);
    }

    public Mono<TouristPlace> createTurisPlace(TouristPlace touristPlace) {
        return save(touristPlace);
    }
}

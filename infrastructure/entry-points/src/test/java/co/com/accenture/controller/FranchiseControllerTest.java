package co.com.accenture.controller;

import co.com.accenture.controller.api.FranchiseController;
import co.com.accenture.model.dto.CreateBranchRequest;
import co.com.accenture.model.dto.CreateFranchiseRequest;
import co.com.accenture.model.dto.CreateProductRequest;
import co.com.accenture.model.dto.FranchiseDto;
import co.com.accenture.usecase.service.FranchiseService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

@ExtendWith(MockitoExtension.class)
class FranchiseControllerTest {

    @Mock
    private FranchiseService service;

    private WebTestClient webTestClient;

    @BeforeEach
    void setup() {
        FranchiseController controller = new FranchiseController(service);

        webTestClient = WebTestClient.bindToController(controller).build();
    }

    @Test
    void createFranchise_shouldReturn201() {
        FranchiseDto dto = new FranchiseDto("1", "F1", List.of());
        CreateFranchiseRequest request = new CreateFranchiseRequest();
        request.setName("F1");

        Mockito.when(service.createFranchise(any())).thenReturn(Mono.just(dto));

        webTestClient.post()
                .uri("/api/franchises")
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.id").isEqualTo("1");
    }

    @Test
    void addBranch_shouldReturn201() {
        FranchiseDto dto = new FranchiseDto("1", "F1", List.of());
        CreateBranchRequest request = new CreateBranchRequest();
        request.setName("Branch1");
        Mockito.when(service.addBranch(eq("1"), any())).thenReturn(Mono.just(dto));

        webTestClient.post()
                .uri("/api/franchises/1/branches")
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated();
    }

    @Test
    void addProduct_shouldReturn201() {
        FranchiseDto dto = new FranchiseDto("1", "F1", List.of());
        CreateProductRequest request = new CreateProductRequest();
        request.setName("P1");
        request.setStock(10);

        Mockito.when(service.addProduct(eq("1"), eq("B1"), any())).thenReturn(Mono.just(dto));

        webTestClient.post()
                .uri("/api/franchises/1/branches/B1/products")
                .bodyValue(request)
                .exchange()
                .expectStatus().isCreated();
    }

    @Test
    void deleteProduct_shouldReturn204() {
        Mockito.when(service.deleteProduct("1", "B1", "P1"))
                .thenReturn(Mono.empty());

        webTestClient.delete()
                .uri("/api/franchises/1/branches/B1/products/P1")
                .exchange()
                .expectStatus().isNoContent();
    }
}

package co.com.accenture.usecase.service;

import co.com.accenture.model.dto.*;
import co.com.accenture.model.gateways.IFranchiseRepository;
import co.com.accenture.usecase.exception.NotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class FranchiseServiceTest {

    @Mock
    private IFranchiseRepository franchiseRepository;

    @InjectMocks
    private FranchiseService service;

    @Test
    void createFranchise_success() {
        CreateFranchiseRequest request = new CreateFranchiseRequest();
        request.setName("MyFranchise");
        FranchiseDto saved = new FranchiseDto("1", "MyFranchise", new ArrayList<>());

        Mockito.when(franchiseRepository.save(Mockito.any())).thenReturn(Mono.just(saved));

        StepVerifier.create(service.createFranchise(request))
                .expectNext(saved)
                .verifyComplete();
    }

    @Test
    void addBranch_franchiseNotFound() {
        CreateBranchRequest request = new CreateBranchRequest();
        request.setName("Branch1");

        Mockito.when(franchiseRepository.findByFranchiseId("x"))
                .thenReturn(Mono.empty());

        StepVerifier.create(service.addBranch("x", request))
                .expectErrorMatches(e -> e instanceof NotFoundException &&
                        e.getMessage().equals("Franchise not found"))
                .verify();
    }

    @Test
    void addBranch_success() {
        FranchiseDto f = new FranchiseDto("1", "F1", new ArrayList<>());
        CreateBranchRequest request = new CreateBranchRequest();
        request.setName("B1");

        Mockito.when(franchiseRepository.findByFranchiseId("1")).thenReturn(Mono.just(f));
        Mockito.when(franchiseRepository.save(Mockito.any())).thenReturn(Mono.just(f));

        StepVerifier.create(service.addBranch("1", request))
                .expectNext(f)
                .verifyComplete();
    }

    @Test
    void addProduct_branchNotFound() {
        FranchiseDto f = new FranchiseDto("1", "F1", new ArrayList<>());
        CreateProductRequest request = new CreateProductRequest();
        request.setName("P1");
        request.setStock(10);

        Mockito.when(franchiseRepository.findByFranchiseId("1")).thenReturn(Mono.just(f));

        StepVerifier.create(service.addProduct("1", "B99", request))
                .expectErrorMatches(e -> e instanceof NotFoundException &&
                        e.getMessage().equals("Branch not found"))
                .verify();
    }

    @Test
    void deleteProduct_productNotFound() {
        BranchDto b = new BranchDto("B1", "Branch", new ArrayList<>());
        FranchiseDto f = new FranchiseDto("1", "F1", List.of(b));

        Mockito.when(franchiseRepository.findByFranchiseId("1")).thenReturn(Mono.just(f));

        StepVerifier.create(service.deleteProduct("1", "B1", "P99"))
                .expectErrorMatches(e -> e instanceof NotFoundException &&
                        e.getMessage().equals("Product not found"))
                .verify();
    }

    @Test
    void updateProductStock_success() {
        ProductDto p = new ProductDto("P1", "Prod", 5);
        BranchDto b = new BranchDto("B1", "Branch", new ArrayList<>(List.of(p)));
        FranchiseDto f = new FranchiseDto("1", "F1", new ArrayList<>(List.of(b)));

        Mockito.when(franchiseRepository.findByFranchiseId("1")).thenReturn(Mono.just(f));
        Mockito.when(franchiseRepository.save(Mockito.any())).thenReturn(Mono.just(f));

        StepVerifier.create(service.updateProductStock("1", "B1", "P1", 20))
                .expectNext(f)
                .verifyComplete();
    }

    @Test
    void maxStockProducts_franchiseNotFound() {
        Mockito.when(franchiseRepository.findByFranchiseId("X")).thenReturn(Mono.empty());

        StepVerifier.create(service.maxStockProductsByFranchise("X"))
                .expectErrorMatches(e -> e instanceof NotFoundException)
                .verify();
    }

    @Test
    void maxStockProducts_valid() {
        ProductDto p1 = new ProductDto("P1", "Prod1", 5);
        ProductDto p2 = new ProductDto("P2", "Prod2", 8);

        BranchDto b1 = new BranchDto("B1", "Branch1", List.of(p1, p2));
        FranchiseDto f = new FranchiseDto("1", "F1", List.of(b1));

        Mockito.when(franchiseRepository.findByFranchiseId("1")).thenReturn(Mono.just(f));

        StepVerifier.create(service.maxStockProductsByFranchise("1"))
                .expectNextMatches(result -> result.getStock() == 8)
                .verifyComplete();
    }

    @Test
    void updateFranchiseName_success() {
        FranchiseDto f = new FranchiseDto("1", "OldName", new ArrayList<>());

        Mockito.when(franchiseRepository.findByFranchiseId("1")).thenReturn(Mono.just(f));
        Mockito.when(franchiseRepository.save(Mockito.any())).thenReturn(Mono.just(f));

        StepVerifier.create(service.updateFranchiseName("1", "NewName"))
                .expectNext(f)
                .verifyComplete();
    }

    @Test
    void updateBranchName_branchNotFound() {
        FranchiseDto f = new FranchiseDto("1", "F1", new ArrayList<>());

        Mockito.when(franchiseRepository.findByFranchiseId("1")).thenReturn(Mono.just(f));

        StepVerifier.create(service.updateBranchName("1", "B1", "NewName"))
                .expectErrorMatches(e -> e instanceof NotFoundException &&
                        e.getMessage().equals("Branch not found"))
                .verify();
    }
}

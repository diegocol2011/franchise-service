package co.com.accenture.controller.api;

import co.com.accenture.model.dto.*;
import co.com.accenture.model.useCase.IFranchiseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/franchises")
@Validated
@RequiredArgsConstructor
public class FranchiseController {

    private final IFranchiseService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<FranchiseDto> createFranchise(@Valid @RequestBody CreateFranchiseRequest req) {
        return service.createFranchise(req);
    }

    @PostMapping("/{franchiseId}/branches")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<FranchiseDto> addBranch(@PathVariable("franchiseId") String franchiseId,
                                        @Valid @RequestBody CreateBranchRequest req) {
        return service.addBranch(franchiseId, req);
    }

    @PostMapping("/{franchiseId}/branches/{branchId}/products")
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<FranchiseDto> addProduct(@PathVariable("franchiseId") String franchiseId,
                                         @PathVariable("branchId") String branchId,
                                         @Valid @RequestBody CreateProductRequest req) {
        return service.addProduct(franchiseId, branchId, req);
    }

    @DeleteMapping("/{franchiseId}/branches/{branchId}/products/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteProduct(@PathVariable("franchiseId") String franchiseId,
                                    @PathVariable("branchId") String branchId,
                                    @PathVariable("productId") String productId) {
        return service.deleteProduct(franchiseId, branchId, productId);
    }

    @PatchMapping("/{franchiseId}/branches/{branchId}/products/{productId}/stock")
    public Mono<FranchiseDto> updateStock(@PathVariable("franchiseId") String franchiseId,
                                          @PathVariable("branchId") String branchId,
                                          @PathVariable("productId") String productId,
                                          @RequestParam int stock) {
        return service.updateProductStock(franchiseId, branchId, productId, stock);
    }

    @GetMapping("/{franchiseId}/products/max-stock")
    public Flux<ProductWithBranchDto> maxStockProducts(@PathVariable("franchiseId") String franchiseId) {
        return service.maxStockProductsByFranchise(franchiseId);
    }

    @PatchMapping("/{franchiseId}")
    public Mono<FranchiseDto> updateFranchiseName(@PathVariable("franchiseId") String franchiseId,
                                                  @RequestParam String name) {
        return service.updateFranchiseName(franchiseId, name);
    }

    @PatchMapping("/{franchiseId}/branches/{branchId}")
    public Mono<FranchiseDto> updateBranchName(@PathVariable("franchiseId") String franchiseId,
                                               @PathVariable("branchId") String branchId,
                                               @RequestParam String name) {
        return service.updateBranchName(franchiseId, branchId, name);
    }

    @PatchMapping("/{franchiseId}/branches/{branchId}/products/{productId}")
    public Mono<FranchiseDto> updateProductName(@PathVariable("franchiseId") String franchiseId,
                                                @PathVariable("branchId") String branchId,
                                                @PathVariable("productId") String productId,
                                                @RequestParam String name) {
        return service.updateProductName(franchiseId, branchId, productId, name);
    }
}


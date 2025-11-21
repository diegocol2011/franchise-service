package co.com.accenture.model.useCase;

import co.com.accenture.model.dto.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface IFranchiseService {
    Mono<FranchiseDto> createFranchise(CreateFranchiseRequest req);

    Mono<FranchiseDto> addBranch(String franchiseId, CreateBranchRequest req);

    Mono<FranchiseDto> addProduct(String franchiseId, String branchId, CreateProductRequest req);

    Mono<Void> deleteProduct(String franchiseId, String branchId, String productId);

    Mono<FranchiseDto> updateProductStock(String franchiseId, String branchId, String productId, int stock);

    Flux<ProductWithBranchDto> maxStockProductsByFranchise(String franchiseId);

    Mono<FranchiseDto> updateFranchiseName(String franchiseId, String name);

    Mono<FranchiseDto> updateBranchName(String franchiseId, String branchId, String name);

    Mono<FranchiseDto> updateProductName(String franchiseId, String branchId, String productId, String name);
}

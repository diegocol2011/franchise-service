package co.com.accenture.usecase.service;

import co.com.accenture.model.dto.*;
import co.com.accenture.model.gateways.IFranchiseRepository;
import co.com.accenture.model.useCase.IFranchiseService;
import co.com.accenture.usecase.exception.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FranchiseService implements IFranchiseService {

    private final IFranchiseRepository franchiseRepository;

    @Override
    public Mono<FranchiseDto> createFranchise(CreateFranchiseRequest req) {
        FranchiseDto franchiseDto = new FranchiseDto();
        franchiseDto.setName(req.getName());
        return franchiseRepository.save(franchiseDto);
    }

    @Override
    public Mono<FranchiseDto> addBranch(String franchiseId, CreateBranchRequest req) {
        return franchiseRepository.findByFranchiseId(franchiseId)
                .switchIfEmpty(Mono.error(new NotFoundException("Franchise not found")))
                .flatMap(franchiseDto -> {
                    BranchDto branchDto = new BranchDto();
                    branchDto.setId(String.valueOf(new ObjectId()));
                    branchDto.setName(req.getName());
                    franchiseDto.getBranches().add(branchDto);
                    return franchiseRepository.save(franchiseDto);
                });
    }

    @Override
    public Mono<FranchiseDto> addProduct(String franchiseId, String branchId, CreateProductRequest req) {
        return franchiseRepository.findByFranchiseId(franchiseId)
                .switchIfEmpty(Mono.error(new NotFoundException("Franchise not found")))
                .flatMap(franchiseDto -> {
                    Optional<BranchDto> branchDB = franchiseDto.getBranches().stream()
                            .filter(branchDto -> branchDto.getId().equals(branchId))
                            .findFirst();

                    if (branchDB.isEmpty()) return Mono.error(new NotFoundException("Branch not found"));
                    BranchDto branchDto = branchDB.get();

                    ProductDto productDto = new ProductDto();
                    productDto.setId(String.valueOf(new ObjectId()));
                    productDto.setName(req.getName());
                    productDto.setStock(req.getStock());

                    branchDto.getProductDtos().add(productDto);
                    return franchiseRepository.save(franchiseDto);
                });
    }

    @Override
    public Mono<Void> deleteProduct(String franchiseId, String branchId, String productId) {
        return franchiseRepository.findByFranchiseId(franchiseId)
                .switchIfEmpty(Mono.error(new NotFoundException("Franchise not found")))
                .flatMap(franchiseDto -> {
                    Optional<BranchDto> branchDB = franchiseDto.getBranches().stream()
                            .filter(branchDto -> branchDto.getId().equals(branchId))
                            .findFirst();

                    if (branchDB.isEmpty()) return Mono.error(new NotFoundException("Branch not found"));
                    BranchDto branchDto = branchDB.get();

                    boolean removed = branchDto.getProductDtos()
                            .removeIf(productDto -> productDto.getId().equals(productId));

                    if (!removed) return Mono.error(new NotFoundException("Product not found"));
                    return franchiseRepository.save(franchiseDto).then();
                });
    }

    @Override
    public Mono<FranchiseDto> updateProductStock(String franchiseId, String branchId, String productId, int stock) {
        return franchiseRepository.findByFranchiseId(franchiseId)
                .switchIfEmpty(Mono.error(new NotFoundException("Franchise not found")))
                .flatMap(franchiseDto -> {
                    Optional<BranchDto> opt = franchiseDto.getBranches().stream()
                            .filter(branchDto -> branchDto.getId().equals(branchId))
                            .findFirst();

                    if (opt.isEmpty()) return Mono.error(new NotFoundException("Branch not found"));
                    BranchDto branchDto = opt.get();

                    Optional<ProductDto> productDto = branchDto.getProductDtos().stream()
                            .filter(p -> p.getId().equals(productId))
                            .findFirst();

                    if (productDto.isEmpty()) return Mono.error(new NotFoundException("Product not found"));

                    productDto.get().setStock(stock);
                    return franchiseRepository.save(franchiseDto);
                });
    }

    @Override
    public Flux<ProductWithBranchDto> maxStockProductsByFranchise(String franchiseId) {
        return franchiseRepository.findByFranchiseId(franchiseId)
                .switchIfEmpty(Mono.error(new NotFoundException("Franchise not found")))
                .flatMapMany(franchiseDto ->
                        Flux.fromIterable(franchiseDto.getBranches())
                                .flatMap(branchDto -> {
                                    return Flux.fromIterable(branchDto.getProductDtos())
                                            .sort((p1, p2) -> Integer.compare(p2.getStock(), p1.getStock()))
                                            .next()
                                            .map(productDto -> new ProductWithBranchDto(
                                                    branchDto.getId(), branchDto.getName(),
                                                    productDto.getId(), productDto.getName(), productDto.getStock()));
                                })
                );
    }

    @Override
    public Mono<FranchiseDto> updateFranchiseName(String franchiseId, String name) {
        return franchiseRepository.findByFranchiseId(franchiseId)
                .switchIfEmpty(Mono.error(new NotFoundException("Franchise not found")))
                .flatMap(franchiseDto -> {
                    franchiseDto.setName(name);
                    return franchiseRepository.save(franchiseDto);
                });
    }

    @Override
    public Mono<FranchiseDto> updateBranchName(String franchiseId, String branchId, String name) {
        return franchiseRepository.findByFranchiseId(franchiseId)
                .switchIfEmpty(Mono.error(new NotFoundException("Franchise not found")))
                .flatMap(franchiseDto -> {
                    franchiseDto.getBranches().stream()
                            .filter(branchDto -> branchDto.getId().equals(branchId))
                            .findFirst()
                            .orElseThrow(() -> new NotFoundException("Branch not found"))
                            .setName(name);
                    return franchiseRepository.save(franchiseDto);
                });
    }

    @Override
    public Mono<FranchiseDto> updateProductName(String franchiseId, String branchId, String productId, String name) {
        return franchiseRepository.findByFranchiseId(franchiseId)
                .switchIfEmpty(Mono.error(new NotFoundException("Franchise not found")))
                .flatMap(franchiseDto -> {
                    Optional<BranchDto> branchDB = franchiseDto.getBranches().stream()
                            .filter(branchDto -> branchDto.getId().equals(branchId))
                            .findFirst();

                    if (branchDB.isEmpty()) return Mono.error(new NotFoundException("Branch not found"));

                    BranchDto branchDto = branchDB.get();
                    branchDto.getProductDtos().stream()
                            .filter(productDto -> productDto.getId().equals(productId))
                            .findFirst()
                            .orElseThrow(() -> new NotFoundException("Product not found"))
                            .setName(name);
                    return franchiseRepository.save(franchiseDto);
                });
    }
}

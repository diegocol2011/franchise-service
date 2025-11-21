package co.com.accenture.model.gateways;

import co.com.accenture.model.dto.FranchiseDto;
import reactor.core.publisher.Mono;

public interface IFranchiseRepository {
    Mono<FranchiseDto> save(FranchiseDto franchiseDto);

    Mono<FranchiseDto> findByFranchiseId(String franchiseId);
}

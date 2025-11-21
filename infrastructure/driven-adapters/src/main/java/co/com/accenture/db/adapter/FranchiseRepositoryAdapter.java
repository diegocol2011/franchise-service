package co.com.accenture.db.adapter;

import co.com.accenture.db.config.EntityMapper;
import co.com.accenture.db.model.Franchise;
import co.com.accenture.db.repository.IFranchiseDataRepository;
import co.com.accenture.model.dto.FranchiseDto;
import co.com.accenture.model.gateways.IFranchiseRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class FranchiseRepositoryAdapter implements IFranchiseRepository {

    private final IFranchiseDataRepository franchiseDataRepository;

    private final EntityMapper<Franchise, FranchiseDto> mapper;

    public FranchiseRepositoryAdapter(IFranchiseDataRepository franchiseDataRepository,
                                      @Qualifier("franchiseMapper")
                                      EntityMapper<Franchise, FranchiseDto> mapper) {
        this.franchiseDataRepository = franchiseDataRepository;
        this.mapper = mapper;
    }


    @Override
    public Mono<FranchiseDto> save(FranchiseDto franchiseDto) {
        Franchise franchise = mapper.toEntity(franchiseDto);
        return franchiseDataRepository.save(franchise)
                .map(mapper::toDto);
    }

    @Override
    public Mono<FranchiseDto> findByFranchiseId(String franchiseId) {
        return franchiseDataRepository.findById(franchiseId)
                .map(mapper::toDto);
    }
}

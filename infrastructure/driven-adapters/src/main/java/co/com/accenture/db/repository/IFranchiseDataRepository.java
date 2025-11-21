package co.com.accenture.db.repository;

import co.com.accenture.db.model.Franchise;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IFranchiseDataRepository extends ReactiveMongoRepository<Franchise, String> {
}

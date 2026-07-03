package hct.huaman.leonardo.repository;

import hct.huaman.leonardo.model.Cliente;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends ReactiveCrudRepository <Cliente, Long> {
}

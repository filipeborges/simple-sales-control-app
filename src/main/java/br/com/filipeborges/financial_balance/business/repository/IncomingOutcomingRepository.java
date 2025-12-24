package br.com.filipeborges.financial_balance.business.repository;

import br.com.filipeborges.financial_balance.business.model.IncomingOutcoming;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncomingOutcomingRepository extends CrudRepository<IncomingOutcoming, Long> {
}

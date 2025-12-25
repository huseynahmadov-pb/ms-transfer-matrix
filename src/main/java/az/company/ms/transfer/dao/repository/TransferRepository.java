package az.company.ms.transfer.dao.repository;

import az.company.ms.transfer.dao.entity.TransferEntity;
import org.springframework.data.repository.CrudRepository;

public interface TransferRepository extends CrudRepository<TransferEntity, String> {
}

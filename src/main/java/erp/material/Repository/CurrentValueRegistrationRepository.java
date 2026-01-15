package erp.material.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import erp.material.Model.CurrentValue;

@Repository
public interface CurrentValueRegistrationRepository extends JpaRepository<CurrentValue, Long> {

}

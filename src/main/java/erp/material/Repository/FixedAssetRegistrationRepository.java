package erp.material.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import erp.material.Model.FixedAsset;

@Repository
public interface FixedAssetRegistrationRepository extends JpaRepository<FixedAsset, Long> {

}

package erp.material.Service;
import java.util.List;

import erp.material.Request.FixedAssetRequest;
import erp.material.Response.FixedAssetResponse; 

public interface FixedAssetRegistrationServiceImp {

    FixedAssetResponse create(FixedAssetRequest request);
    FixedAssetResponse update(long id, FixedAssetRequest request);
    FixedAssetResponse findById(long id);
    List<FixedAssetResponse> findAll();
    void delete(long id);
}



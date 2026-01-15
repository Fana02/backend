package erp.material.Service;

import java.util.List;
import erp.material.Request.CurrentValueRequest;
import erp.material.Response.CurrentValueResponse;

public interface CurrentValueRegistrationServiceImp {
    CurrentValueResponse create(CurrentValueRequest request);
    CurrentValueResponse update(long id, CurrentValueRequest request);
    CurrentValueResponse findById(long id);
    List<CurrentValueResponse> findAll();
    void delete(long id);
}

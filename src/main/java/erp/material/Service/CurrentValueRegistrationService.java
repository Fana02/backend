package erp.material.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import erp.material.Model.CurrentValue;
import erp.material.Repository.CurrentValueRegistrationRepository;
import erp.material.Request.CurrentValueRequest;
import erp.material.Response.CurrentValueResponse;

@Service
@Transactional
public class CurrentValueRegistrationService implements CurrentValueRegistrationServiceImp {

    private final CurrentValueRegistrationRepository repository;

    @PersistenceContext
    private EntityManager entityManager;

    @Autowired
    public CurrentValueRegistrationService(CurrentValueRegistrationRepository repository) {
        this.repository = repository;
    }

    @Override
    public CurrentValueResponse create(CurrentValueRequest request) {
        CurrentValue entity = toEntity(request);
        entityManager.persist(entity);
        entityManager.flush();
        return toResponse(entity);
    }

    @Override
    public CurrentValueResponse update(long id, CurrentValueRequest request) {
        CurrentValue existing = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "CurrentValue not found"));

        existing.setAssetId(request.getAssetId());
        existing.setCurrentValue(request.getCurrentValue());
        existing.setDate(request.getDate());

        CurrentValue merged = entityManager.merge(existing);
        entityManager.flush();
        return toResponse(merged);
    }

    @Override
    @Transactional(readOnly = true)
    public CurrentValueResponse findById(long id) {
        CurrentValue entity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "CurrentValue not found"));
        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CurrentValueResponse> findAll() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "CurrentValue not found");
        }
        repository.deleteById(id);
    }

    private CurrentValue toEntity(CurrentValueRequest r) {
        CurrentValue e = new CurrentValue();
        e.setAssetId(r.getAssetId());
        e.setCurrentValue(r.getCurrentValue());
        e.setDate(r.getDate());
        return e;
    }

    private CurrentValueResponse toResponse(CurrentValue e) {
        return CurrentValueResponse.builder()
                .id(e.getId())
                .assetId(e.getAssetId())
                .currentValue(e.getCurrentValue())
                .date(e.getDate())
                .build();
    }
}

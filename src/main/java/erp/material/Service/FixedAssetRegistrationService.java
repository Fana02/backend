package erp.material.Service;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import erp.material.Model.FixedAsset;
import erp.material.Repository.FixedAssetRegistrationRepository;
import erp.material.Request.FixedAssetRequest;
import erp.material.Response.FixedAssetResponse;

@Service
@Transactional

public class FixedAssetRegistrationService implements FixedAssetRegistrationServiceImp 

{
    private final FixedAssetRegistrationRepository repository;
    @Autowired
    public FixedAssetRegistrationService(FixedAssetRegistrationRepository repository) {
        this.repository = repository;
    }

    @Override
    public FixedAssetResponse create(FixedAssetRequest request) {
        FixedAsset entity = toEntity(request);
        FixedAsset saved = repository.save(entity);
        return toResponse(saved);
    }

    @Override
    public FixedAssetResponse update(long id, FixedAssetRequest request) {
        FixedAsset existing = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "FixedAsset not found"));
        // update fields
        existing.setAssetCode(request.getAssetCode());
        existing.setAssetName(request.getAssetName());
        existing.setAssignedTo(request.getAssignedTo());
        existing.setInitialCost(request.getInitialCost());
        existing.setLocation(request.getLocation());
        existing.setPurchaseDate(request.getPurchaseDate());
        existing.setStatus(request.getStatus());

        FixedAsset saved = repository.save(existing);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public FixedAssetResponse findById(long id) {
        FixedAsset entity = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "FixedAsset not found"));
        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<FixedAssetResponse> findAll() {
        return repository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "FixedAsset not found");
        }
        repository.deleteById(id);
    }

    // Simple mappers (could be replaced with ModelMapper/MapStruct)
    private FixedAsset toEntity(FixedAssetRequest r) {
        FixedAsset e = new FixedAsset();
        e.setAssetCode(r.getAssetCode());
        e.setAssetName(r.getAssetName());
        e.setAssignedTo(r.getAssignedTo());
        e.setInitialCost(r.getInitialCost());
        e.setLocation(r.getLocation());
        e.setPurchaseDate(r.getPurchaseDate());
        e.setStatus(r.getStatus());
        return e;
    }

    private FixedAssetResponse toResponse(FixedAsset e) {
        return FixedAssetResponse.builder()
                .id(e.getId())
                .assetCode(e.getAssetCode())
                .assetName(e.getAssetName())
                .assignedTo(e.getAssignedTo())
                .initialCost(e.getInitialCost())
                .location(e.getLocation())
                .purchaseDate(e.getPurchaseDate())
                .status(e.getStatus())
                .build();
    }
}


package erp.material.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import erp.material.Request.FixedAssetRequest;
import erp.material.Response.FixedAssetResponse;
import erp.material.Service.FixedAssetRegistrationServiceImp;


@RestController
@RequestMapping("/api/fixed-assets")
@Validated

public class FixedAssetController {


    private final FixedAssetRegistrationServiceImp service;

    @Autowired
    public FixedAssetController(FixedAssetRegistrationServiceImp service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<FixedAssetResponse> create(@Valid @RequestBody FixedAssetRequest request) {
        FixedAssetResponse created = service.create(request);
        return ResponseEntity.status(201).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FixedAssetResponse> getById(@PathVariable long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<FixedAssetResponse>> list() {
        return ResponseEntity.ok(service.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<FixedAssetResponse> update(@PathVariable long id, @Valid @RequestBody FixedAssetRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}


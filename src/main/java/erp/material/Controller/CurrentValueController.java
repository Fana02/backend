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

import erp.material.Request.CurrentValueRequest;
import erp.material.Response.CurrentValueResponse;
import erp.material.Service.CurrentValueRegistrationServiceImp;

@RestController
@RequestMapping("/api/current-values")
@Validated
public class CurrentValueController {

    private final CurrentValueRegistrationServiceImp service;

    @Autowired
    public CurrentValueController(CurrentValueRegistrationServiceImp service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CurrentValueResponse> create(@Valid @RequestBody CurrentValueRequest request) {
        CurrentValueResponse created = service.create(request);
        return ResponseEntity.status(201).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CurrentValueResponse> getById(@PathVariable long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<CurrentValueResponse>> list() {
        return ResponseEntity.ok(service.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CurrentValueResponse> update(@PathVariable long id, @Valid @RequestBody CurrentValueRequest request) {
        return ResponseEntity.ok(service.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

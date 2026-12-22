package com.renato.approval;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/requests")
public class PurchaseRequestController {
    private final PurchaseRequestRepository repository;

    public PurchaseRequestController(PurchaseRequestRepository repository) {
        this.repository = repository;
    }

    record SaveRequest(@NotBlank String description, @NotNull @Positive BigDecimal amount) {}

    @GetMapping
    public List<PurchaseRequest> list() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public PurchaseRequest get(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Solicitação não encontrada"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PurchaseRequest create(@Valid @RequestBody SaveRequest body) {
        return repository.save(new PurchaseRequest(body.description(), body.amount()));
    }

    @PutMapping("/{id}")
    public PurchaseRequest update(@PathVariable Long id, @Valid @RequestBody SaveRequest body) {
        PurchaseRequest request = get(id);
        request.update(body.description(), body.amount());
        return repository.save(request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        repository.delete(get(id));
    }
}
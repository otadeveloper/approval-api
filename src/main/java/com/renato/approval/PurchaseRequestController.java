package com.renato.approval;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/requests")
public class PurchaseRequestController {
    private final PurchaseRequestRepository repository;

    public PurchaseRequestController(PurchaseRequestRepository repository) {
        this.repository = repository; // injeção de dependência, como no Angular
    }

    record CreateRequest(@NotBlank String description, @NotNull @Positive BigDecimal amount) {}

    @GetMapping
    public List<PurchaseRequest> list() {
        return repository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PurchaseRequest create(@Valid @RequestBody CreateRequest body) {
        return repository.save(new PurchaseRequest(body.description(), body.amount()));
    }
}

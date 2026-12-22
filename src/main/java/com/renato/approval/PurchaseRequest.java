package com.renato.approval;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
public class PurchaseRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String description;
    private BigDecimal amount;

    protected PurchaseRequest() {} // exigido pelo JPA

    public PurchaseRequest(String description, BigDecimal amount) {
        this.description = description;
        this.amount = amount;
    }

    public void update(String description, BigDecimal amount) {
        this.description = description;
        this.amount = amount;
    }

    public Long getId() { return id; }
    public String getDescription() { return description; }
    public BigDecimal getAmount() { return amount; }
}


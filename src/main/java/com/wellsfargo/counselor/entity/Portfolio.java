package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long portfolioId;

    private String createdDate;

    @OneToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @OneToMany(mappedBy = "portfolio", cascade = CascadeType.ALL)
    private List<Security> securities;

    // Constructor initializing all fields
    public Portfolio(Long portfolioId, String createdDate,
                     Client client, List<Security> securities) {
        this.portfolioId = portfolioId;
        this.createdDate = createdDate;
        this.client = client;
        this.securities = securities;
    }

    // Default constructor
    public Portfolio() {}

    // Getters (No setter for ID)
    public Long getPortfolioId() { return portfolioId; }

    public String getCreatedDate() { return createdDate; }
    public void setCreatedDate(String createdDate) { this.createdDate = createdDate; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public List<Security> getSecurities() { return securities; }
    public void setSecurities(List<Security> securities) { this.securities = securities; }
}
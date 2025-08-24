package com.andesairline.model;

import java.time.Instant;
import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.OneToMany;

@Entity
@Table(name = "purchase")
public class Purchase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "purchase_id")
    private int purchaseId;

    @Column(name = "purchase_date")
    private Instant purchaseDate;

    @OneToMany(mappedBy = "purchase")
    private List<BoardingPass> boardingPasses;

    public Purchase(int purchaseId, Instant purchaseDate, List<BoardingPass> boardingPasses) {
        this.purchaseId = purchaseId;
        this.purchaseDate = purchaseDate;
        this.boardingPasses = boardingPasses;
    }

    public Purchase() {
    }

    public int getPurchaseId() {
        return purchaseId;
    }

    public Instant getPurchaseDate() {
        return purchaseDate;
    }

    public List<BoardingPass> getBoardingPasses() {
        return boardingPasses;
    }

    public void setPurchaseId(int purchaseId) {
        this.purchaseId = purchaseId;
    }

    public void setPurchaseDate(Instant purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public void setBoardingPasses(List<BoardingPass> boardingPasses) {
        this.boardingPasses = boardingPasses;
    }
}

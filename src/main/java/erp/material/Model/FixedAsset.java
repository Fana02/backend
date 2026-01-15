package erp.material.Model;

import java.math.BigDecimal;
import java.time.LocalDateTime;


import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Data
@NoArgsConstructor
@Entity
@Table(name = "fixed_asset")
public class FixedAsset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name  = "id")
    private long id;

    @Column(name  = "asset_name")
    private String assetName;

    @Column(name  = "purchase_date")
    private LocalDateTime  purchaseDate;

    @Column(name  = "initial_cost")
    private BigDecimal  initialCost;

    @Column(name = "asset_code")
    private String assetCode;

     @Column(name = "status")
    private String status;

    @Column(name = "location")
    private String location;

    @Column(name = "assigned_to")
    private String assignedTo;

    public FixedAsset(String assetCode, String assetName, String assignedTo, long id, BigDecimal initialCost, String location, LocalDateTime purchaseDate, String status) {
        this.assetCode = assetCode;
        this.assetName = assetName;
        this.assignedTo = assignedTo;
        this.id = id;
        this.initialCost = initialCost;
        this.location = location;
        this.purchaseDate = purchaseDate;
        this.status = status;
    }

        
        
}

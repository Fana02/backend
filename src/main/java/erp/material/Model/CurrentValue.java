package erp.material.Model;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Data
@NoArgsConstructor
@Entity
@Table(name = "current_value")
public class CurrentValue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name  = "id")
    private long id;

    @Column(name  = "asset_id")
    private long assetId;

    @Column(name  = "current_value")
    private double currentValue;

    @Column(name  = "date")
    private java.util.Date date;
    
    public CurrentValue(long assetId, double currentValue, long id, java.util.Date date) {
        this.assetId = assetId;
        this.currentValue = currentValue;
        this.id = id;
        this.date = date;
    }
}

package erp.material.Request;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FixedAssetRequest {

    
    private String assetCode;

    
    private String assetName;

    private String assignedTo;

    private BigDecimal initialCost;

    private String location;

    // Expecting ISO date/time e.g. 2026-01-14T15:30:00
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime purchaseDate;

    private String status;
}

package ng.ourChemo.dtos.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class UpdateDrugResponse {
    private String name;
    private String brand;
    private LocalDate expiryDate;
    private BigDecimal price;

}

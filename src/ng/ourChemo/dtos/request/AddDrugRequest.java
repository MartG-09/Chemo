package ng.ourChemo.dtos.request;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class AddDrugRequest {
    private String name;
    private String brand;
    private LocalDate expiryDate;
    private BigDecimal price;

}

package ng.ourChemo.data.models;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class Drug {
    private int id;
    private String name;
    private String brand;
    private LocalDate expiryDate;
    private BigDecimal price;

}

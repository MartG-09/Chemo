package ng.ourChemo.data.models;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class DispensedDrug {
    private int id;
    private Drug drug;
    private int quantity;
    private BigDecimal totalPrice;
}

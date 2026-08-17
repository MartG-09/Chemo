package ng.ourChemo.data.models;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class DispensedDrugs {
    private int id;
    private List<DispensedDrug> dispensedDrugs;
    private User dispensedBy;
    private LocalDateTime dispensedDate;

}

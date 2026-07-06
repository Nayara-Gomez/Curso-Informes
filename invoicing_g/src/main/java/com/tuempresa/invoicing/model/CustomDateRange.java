package com.tuempresa.invoicing.model;

import java.time.LocalDate;
import lombok.*;
@Getter @Setter
public class CustomDateRange {

    int customerNumber;

    LocalDate startDate;

    LocalDate endDate;

}

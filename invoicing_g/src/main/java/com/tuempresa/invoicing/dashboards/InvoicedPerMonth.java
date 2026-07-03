package com.tuempresa.invoicing.dashboards;
import java.math.*;

import lombok.*;@Getter @Setter @AllArgsConstructor
public class InvoicedPerMonth {

    int month;

    BigDecimal totalAmount;

    BigDecimal vat;

}

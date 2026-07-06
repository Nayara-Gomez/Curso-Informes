package com.tuempresa.invoicing.actions;

import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.openxava.actions.JasperReportBaseAction;
import org.openxava.jpa.XPersistence;

import javax.persistence.Query;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PrintAnnualSummaryAction extends JasperReportBaseAction {

    @Override
    protected JRDataSource getDataSource() throws Exception {
        Query query = XPersistence.getManager()
            .createQuery("select new map(" +
                        "i.customer.name as name, " +
                        "i.customer.address.state as state, " +
                        "i.customer.address.city as city, " +
                        "count(i) as invoice_count, " +
                        "sum(i.totalAmount) as total_amount" +
                        ") from Invoice i " +
                        "group by i.customer.name, i.customer.address.state, i.customer.address.city " +
                        "order by i.customer.name");
        
        List results = query.getResultList();
        return new JRBeanCollectionDataSource(results);
    }

    @Override
    protected String getJRXML() throws Exception {
        return "AnnualBillingSummary.jrxml";
    }

    @Override
    protected Map getParameters() throws Exception {
        return new HashMap();
    }

}
package com.tuempresa.invoicing.actions;

import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.openxava.actions.JasperReportBaseAction;
import org.openxava.model.MapFacade;
import org.openxava.util.Messages;
import org.openxava.jpa.XPersistence;

import javax.persistence.Query;
import javax.validation.ValidationException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PrintCustomerInvoicesByDateRangeAction extends JasperReportBaseAction {

    @Override
    protected JRDataSource getDataSource() throws Exception {
        int customerNumber = getView().getValueInt("customerNumber");
        LocalDate startDate = (LocalDate) getView().getValue("startDate");
        LocalDate endDate = (LocalDate) getView().getValue("endDate");

        Query query = XPersistence.getManager()
            .createQuery("from Invoice i where i.customer.number = :customerNumber " +
                        "and i.date >= :startDate and i.date <= :endDate " +
                        "order by i.date, i.year, i.number");
        query.setParameter("customerNumber", customerNumber);
        query.setParameter("startDate", startDate);
        query.setParameter("endDate", endDate);

        List invoices = query.getResultList();
        return new JRBeanCollectionDataSource(invoices);
    }

    @Override
    protected String getJRXML() throws Exception {
        return "CustomerInvoicesByDateRange.jrxml";
    }

    @Override
    protected Map getParameters() throws Exception {
        Messages errors = MapFacade.validate("CustomDateRange", getView().getValues());
        if (errors.contains()) throw new ValidationException(String.valueOf(errors));
        Map parameters = new HashMap();
        parameters.put("name", getPreviousView().getValue("name"));
        parameters.put("number", getView().getValueInt("customerNumber"));
        parameters.put("startDate", getView().getValue("startDate").toString());
        parameters.put("endDate", getView().getValue("endDate").toString());
        return parameters;
    }

}
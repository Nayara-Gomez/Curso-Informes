package com.tuempresa.invoicing.actions;

import com.tuempresa.invoicing.model.Detail;
import com.tuempresa.invoicing.model.Invoice;
import com.tuempresa.invoicing.model.Order;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.openxava.actions.JasperReportBaseAction;
import org.openxava.model.MapFacade;
import org.openxava.util.Messages;

import javax.validation.ValidationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PrintInvoiceWithOrdersAction extends JasperReportBaseAction {

    private Invoice invoice;

    @Override
    protected JRDataSource getDataSource() throws Exception {
        Invoice invoice = (Invoice) getView().getEntity();

        List<Detail> details = new ArrayList<>();

        for (Order order : invoice.getOrders()) {
            details.addAll(order.getDetails());
        }

        return new JRBeanCollectionDataSource(details);
    }

    @Override
    protected String getJRXML() throws Exception {
        return "InvoiceWithOrders.jrxml";
    }

    @Override
    protected Map getParameters() throws Exception {
        Messages errors = MapFacade.validate("Invoice", getView().getValues());
        if (errors.contains()) throw new ValidationException(String.valueOf(errors));
        Map parameters = new HashMap();
        parameters.put("customerNumber", getInvoice().getCustomer().getNumber());
        parameters.put("customerName", getInvoice().getCustomer().getName());
        parameters.put("invoiceNumber", getInvoice().getNumber());
        parameters.put("date", getInvoice().getDate().toString());
        parameters.put("vatPercentage", getInvoice().getVatPercentage());
        parameters.put("vat", getInvoice().getVat());
        parameters.put("totalAmount", getInvoice().getTotalAmount());

        parameters.put("details", new JRBeanCollectionDataSource(getInvoice().getDetails()));
        parameters.put("orders", new JRBeanCollectionDataSource(getInvoice().getOrders()));
        return parameters;
    }

    private Invoice getInvoice() {
        if (invoice == null) {
            int year = getView().getValueInt("year");
            int number = getView().getValueInt("number");
            invoice = Invoice.findByYearNumber(year, number);
        }
        return invoice;
    }

}
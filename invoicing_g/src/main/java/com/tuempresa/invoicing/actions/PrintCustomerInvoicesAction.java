package com.tuempresa.invoicing.actions;

import net.sf.jasperreports.engine.JRDataSource;
import org.openxava.actions.JasperReportBaseAction;
import org.openxava.model.MapFacade;
import org.openxava.util.Messages;

import javax.validation.ValidationException;
import java.util.HashMap;
import java.util.Map;

public class PrintCustomerInvoicesAction extends JasperReportBaseAction {

    @Override
    protected JRDataSource getDataSource() throws Exception {
        return null;
    }

    @Override
    protected String getJRXML() throws Exception {
        return "CustomerInvoices.jrxml";
    }

    @Override
    protected Map getParameters() throws Exception {
        Messages errors = MapFacade.validate("Customer", getView().getValues());
        if (errors.contains()) throw new ValidationException(String.valueOf(errors));
        Map parameters = new HashMap();
        parameters.put("number", getView().getValueInt("number"));
        parameters.put("name", getView().getValue("name"));
        return parameters;
    }

}



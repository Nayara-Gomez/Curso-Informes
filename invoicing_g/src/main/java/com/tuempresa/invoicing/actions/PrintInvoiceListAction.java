package com.tuempresa.invoicing.actions;

import com.tuempresa.invoicing.model.Invoice;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.openxava.actions.JasperReportBaseAction;
import org.openxava.model.MapFacade;
import org.openxava.tab.Tab;

import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PrintInvoiceListAction extends JasperReportBaseAction {

    @Inject
    private Tab tab;

    @Override
    protected JRDataSource getDataSource() throws Exception {

        List<Invoice> invoiceList = new ArrayList<>();


        if (tab.getSelectedKeys().length > 0) {

            for (Map key : tab.getSelectedKeys()) {

                Invoice invoice = (Invoice)
                        MapFacade.findEntity("Invoice", key);

                if (invoice != null) {
                    invoiceList.add(invoice);
                }
            }

        }

        else {

            for (int i = 0; i < tab.getTableModel().getRowCount(); i++) {

                Map row = (Map) tab.getTableModel().getObjectAt(i);

                Invoice invoice = (Invoice)
                        MapFacade.findEntity("Invoice", row);

                if (invoice != null) {
                    invoiceList.add(invoice);
                }
            }
        }

        return new JRBeanCollectionDataSource(invoiceList);
    }

    @Override
    protected String getJRXML() throws Exception {
        return "InvoiceList.jrxml";
    }

    @Override
    protected Map getParameters() throws Exception {
        return null;
    }
}
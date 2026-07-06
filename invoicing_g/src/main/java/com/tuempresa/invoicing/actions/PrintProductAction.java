package com.tuempresa.invoicing.actions;

import com.tuempresa.invoicing.model.Product;
import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.openxava.actions.JasperReportBaseAction;
import org.openxava.jpa.XPersistence;
import org.openxava.model.MapFacade;
import org.openxava.util.Messages;
import org.openxava.web.editors.AttachedFile;
import org.openxava.web.editors.FilePersistorFactory;

import javax.validation.ValidationException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;


public class PrintProductAction extends JasperReportBaseAction {

    private Product product;

    @Override
    protected JRDataSource getDataSource() throws Exception {
        return new JRBeanCollectionDataSource(FilePersistorFactory.getInstance().findLibrary(getProduct().getPhotos()));
    }

    @Override
    protected String getJRXML() throws Exception {
        return "ProductDetail.jrxml";
    }

    @Override
    protected Map getParameters() throws Exception {
        Messages errors = MapFacade.validate("Product", getView().getValues());
        if (errors.contains()) throw new ValidationException(String.valueOf(errors));

        Map parameters = new HashMap();
        parameters.put("id", (getProduct().getNumber()));
        parameters.put("description", getProduct().getDescription());
        parameters.put("author", getProduct().getAuthor().getName());
        parameters.put("isbn", getProduct().getIsbn());
        parameters.put("category", getProduct().getCategory().getDescription());
        parameters.put("price", getProduct().getPrice());
        Collection<AttachedFile> attachedFiles = FilePersistorFactory.getInstance().findLibrary(getProduct().getPhotos());
        byte[] file = attachedFiles.iterator().next().getData();
        parameters.put("photoFromParameter", file);
        return parameters;
    }

    private Product getProduct() throws Exception {
        if (product == null) {
            int number = getView().getValueInt("number");
            product = XPersistence.getManager().find(Product.class, Integer.valueOf(number));
        }
        return product;
    }

}


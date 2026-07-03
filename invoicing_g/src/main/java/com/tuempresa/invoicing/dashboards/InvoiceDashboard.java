package com.tuempresa.invoicing.dashboards;

import org.openxava.annotations.*;
import org.openxava.jpa.XPersistence;

import javax.persistence.TypedQuery;
import java.math.BigDecimal;
import java.util.Collection;

@View(members="numberOfCustomers, numberOfInvoices, totalInvoiced; invoicingEvolution; topMonth")
public class InvoiceDashboard {
    @LargeDisplay(icon="cash")
    @Money
    public BigDecimal getTotalInvoiced() {
        BigDecimal total = (BigDecimal) XPersistence.getManager()
                .createQuery("select sum(totalAmount) from Invoice").getSingleResult();
        return total;
    }

    @LargeDisplay(icon="account")
    public String getNumberOfCustomers() {
        return XPersistence.getManager()
                .createQuery("select count(distinct customer.number) from Invoice "
                        + "where deleted = false")
                .getSingleResult().toString();
    }

    @LargeDisplay(icon="invoice")
    public String getNumberOfInvoices() {
        return XPersistence.getManager()
                .createQuery("select count(number) from Invoice "
                        + "where deleted = false")
                .getSingleResult().toString();
    }

    @Chart
    public Collection<InvoicedPerMonth> getInvoicingEvolution() {
        String jpql = "select new com.tuempresa.invoicing.dashboards.InvoicedPerMonth("
                + "MONTH(date), sum(totalAmount), sum(vat)) "
                + "from Invoice "
                + "where deleted = false "
                + "group by MONTH(date) "
                + "order by MONTH(date) asc";
        TypedQuery<InvoicedPerMonth> query = XPersistence.getManager()
                .createQuery(jpql, InvoicedPerMonth.class);
        return query.getResultList();
    }

    @SimpleList
    @ListProperties("month, totalAmount")
    public Collection<InvoicedPerMonth> getTopMonth() {
        String jpql = "select new com.tuempresa.invoicing.dashboards.InvoicedPerMonth("
                + "MONTH(date), sum(totalAmount) as totalAmount, sum(vat)) "
                + "from Invoice "
                + "where deleted = false "
                + "group by MONTH(date) "
                + "order by totalAmount desc";
        TypedQuery<InvoicedPerMonth> query = XPersistence.getManager()
                .createQuery(jpql, InvoicedPerMonth.class)
                .setMaxResults(5);
        return query.getResultList();
    }


}

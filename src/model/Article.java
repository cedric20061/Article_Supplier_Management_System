package model;

public class Article {
    private String reference;
    private String designation;
    private int upet;
    private int qtystock;
    private int supplierId;
    private String supplierName;

    public Article(String reference, String designation, int upet, int qtystock, int supplierId, String supplierName) {
        this.reference = reference;
        this.designation = designation;
        this.upet = upet;
        this.qtystock = qtystock;
        this.supplierId = supplierId;
        this.supplierName = supplierName;
    }

    public String getReference() {
        return reference;
    }

    public String getDesignation() {
        return designation;
    }

    public int getUpet() {
        return upet;
    }

    public int getQtystock() {
        return qtystock;
    }

    public int getSupplierId() {
        return supplierId;
    }

    public String getSupplierName(){
        return supplierName;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setUpet(int upet) {
        this.upet = upet;
    }

    public void setQtystock(int qtystock) {
        this.qtystock = qtystock;
    }

    public void setSupplierId(int supplierId) {
        this.supplierId = supplierId;
    }

    public void setSupplierName(String supplierName){
        this.supplierName = supplierName;
    }

    @Override
    public String toString() {
        return "Article{" +
                "reference='" + reference + '\'' +
                ", designation='" + designation + '\'' +
                ", upet=" + upet +
                ", qtystock=" + qtystock +
                ", supplierId=" + supplierId +
                '}';
    }

}

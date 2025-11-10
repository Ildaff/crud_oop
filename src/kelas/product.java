package kelas;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class product extends koneksi{
    
    private int productId,productCategory,productPrice;
    private String productName,productDescription;
    private final Connection koneksi;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;
    
    
    public product(){
        koneksi = super.configDB();
    }

    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public int getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(int productCategory) {
        this.productCategory = productCategory;
    }

    public int getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(int productPrice) {
        this.productPrice = productPrice;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }
    
public void tambahProduct(){
    query = "Insert into product (productName, productCategory, productDescription, productPrice) values(?,?,?,?)";
    
    try {
        ps = koneksi.prepareStatement(query);
        ps.setString(1, productName);
        ps.setInt(2, productCategory);
        ps.setString(3, productDescription);
        ps.setInt(4, productPrice);
        ps.executeUpdate();
        ps.close();
        JOptionPane.showMessageDialog(null, "Product berhasil ditambahkan");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Product gagal ditambahkan "+ e);
    }
}    
public void hapusProduct(){
    query = "Delete from product where productId =?;";
    
    try {
        ps = koneksi.prepareStatement(query);
        ps.setInt(1, productId);
        ps.executeUpdate();
        ps.close();
        JOptionPane.showMessageDialog(null, "Product berhasil dihapus");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Product gagal dihapus "+ e);
    }
}
public void ubahProduct(){
    query = "Update product set productName=?, productCategory=?, productDescription=?, productPrice=? where productId=?;";
    
    try {
        ps = koneksi.prepareStatement(query);
        ps.setString(1, productName);
        ps.setInt(2, productCategory);
        ps.setString(3, productDescription);
        ps.setInt(4, productPrice);
        ps.setInt(5, productId);
        ps.executeUpdate();
        ps.close();
        JOptionPane.showMessageDialog(null, "Product berhasil diubah");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Product gagal diubah "+ e);
    }
}
public ResultSet TampilProduct(){
    query = "Select p.productId, p.productName, p.productCategory, c.categoryName, p.productDescription, p.productPrice from product p inner join category c on p.productCategory = c.categoryId;";
    
    try {
        st = koneksi.prepareStatement(query);
        rs = st.executeQuery(query);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Product gagal ditampilkan ");
    }
    return rs;
}

    
    
    
}

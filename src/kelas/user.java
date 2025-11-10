package kelas;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class user extends koneksi{
    private String userName,userEmail,userPassword,userFullName;
    private int userStatus;
    private final Connection koneksi;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;
    
    public user(){
        koneksi = super.configDB();
        
    }
    
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public String getUserFullName() {
        return userFullName;
    }

    public void setUserFullName(String userFullName) {
        this.userFullName = userFullName;
    }

    public int getUserStatus() {
        return userStatus;
    }

    public void setUserStatus(int userStatus) {
        this.userStatus = userStatus;
    }
    
    public void tambahUser(){
        
        query = "Insert into user values(?,?,MD5(?),?,?);";
        
        try {
            ps = koneksi.prepareStatement(query);
            ps.setString(1, userName);
            ps.setString(2, userEmail);
            ps.setString(3, userPassword);
            ps.setString(4, userFullName);
            ps.setInt(5, userStatus);
            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Data berhasil disimpan");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data gagal disimpan" + e);
        }
    }
    
public void hapusUser(){
    query = "delete from user where userName = ?";
    
    try {
        ps = koneksi.prepareStatement(query);
        ps.setString(1, userName);
        ps.executeUpdate();
        ps.close();
        JOptionPane.showMessageDialog(null, "data berhasil dihapus");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Data gagal dihapus +e");
    }
}
public void ubahUser(){
    query = "update user set userEmail=?,userPassword=MD5(?),userFullname=?,userStatus=? where userName=?;";
        
        try {
            ps = koneksi.prepareStatement(query);
            ps.setString(1, userEmail);
            ps.setString(2, userPassword);
            ps.setString(3, userFullName);
            ps.setInt(4, userStatus);
            ps.setString(5, userName);
            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data gagal diubah");
        }
}
public ResultSet tampilUser(){
    query = "select * from user";
    
    try {
        st = koneksi.createStatement();
        rs = st.executeQuery(query);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Data gagal ditampilkan");
    }
    return rs;
    
}

public void login(){
    query = "SeLECT * FROM user WHERE userName = ? AND userPassword = MD5(?)";
    
    try {
        ps = koneksi.prepareStatement(query);
        ps.setString(1, userName);
        ps.setString(2, userPassword);
        
        rs = ps.executeQuery();
        if (rs.next()){
            session.setUsername(rs.getString("userName"));
            session.setEmail(rs.getString("userEmail"));
            session.setFullName(rs.getString("userFullname"));
            session.setStatus("aktif");
        }else{
            session.setStatus("non aktif");
            JOptionPane.showMessageDialog(null, "Login gagal");
        }
    }
    
    catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "login gagal" + e);
    }
    
}
public void logOut(){
    session.setUsername("");
    session.setEmail("");
    session.setFullName("");
    session.setStatus("");
}

}

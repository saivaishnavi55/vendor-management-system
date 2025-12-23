
import java.sql.*;
import java.util.ArrayList;

public class VendorDAO {

    public void addVendor(Vendor vendor) {
        String sql = "INSERT INTO Vendors (vendor_id, vendor_name, email, phone) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vendor.getVendorId());
            ps.setString(2, vendor.getVendorName());
            ps.setString(3, vendor.getEmail());
            ps.setString(4, vendor.getPhone());

            ps.executeUpdate();
            System.out.println("Vendor added successfully.");

        } catch (SQLException e) {
            System.out.println("Error adding vendor: " + e.getMessage());
        }
    }

    public ArrayList<Vendor> getAllVendors() {
        ArrayList<Vendor> vendors = new ArrayList<>();
        String sql = "SELECT * FROM Vendors";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Vendor v = new Vendor(
                        rs.getInt("vendor_id"),
                        rs.getString("vendor_name"),
                        rs.getString("email"),
                        rs.getString("phone")
                );
                vendors.add(v);
            }
        } catch (SQLException e) {
            System.out.println("Error fetching vendors: " + e.getMessage());
        }
        return vendors;
    }

    public Vendor searchVendor(int id) {
        String sql = "SELECT * FROM Vendors WHERE vendor_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Vendor(
                            rs.getInt("vendor_id"),
                            rs.getString("vendor_name"),
                            rs.getString("email"),
                            rs.getString("phone")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error searching vendor: " + e.getMessage());
        }
        return null;
    }

    public void deleteVendor(int id) {
        String sql = "DELETE FROM Vendors WHERE vendor_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();
            if (rowsDeleted > 0) {
                System.out.println("Vendor deleted successfully.");
            } else {
                System.out.println("Vendor not found.");
            }
        } catch (SQLException e) {
            System.out.println("Error deleting vendor: " + e.getMessage());
        }
    }
}

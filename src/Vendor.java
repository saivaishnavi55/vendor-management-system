
public class Vendor {
    private int vendorId;
    private String vendorName;
    private String email;
    private String phone;

    public Vendor(int vendorId, String vendorName, String email, String phone) {
        this.vendorId = vendorId;
        this.vendorName = vendorName;
        this.email = email;
        this.phone = phone;
    }

    public int getVendorId() {
        return vendorId;
    }

    public String getVendorName() {
        return vendorName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Vendor ID: " + vendorId + ", Name: " + vendorName + ", Email: " + email + ", Phone: " + phone;
    }
}

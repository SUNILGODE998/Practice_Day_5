import java.util.List;

public class Employee {

    private String e;
    private String Role;
   private  int sale;

    public Employee(String e, String role, int sale) {

        this.e = e;
        Role = role;
        this.sale = sale;
    }


    public String getE() {
        return e;
    }

    public void setE(String e) {
        this.e = e;
    }

    public String getRole() {
        return Role;
    }

    public void setRole(String role) {
        Role = role;
    }

    public int getSale() {
        return sale;
    }

    public void setSale(int sale) {
        this.sale = sale;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "e='" + e + '\'' +
                ", Role='" + Role + '\'' +
                ", sale=" + sale +
                '}';
    }
}

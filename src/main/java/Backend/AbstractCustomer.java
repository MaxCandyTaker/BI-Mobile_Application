package Backend;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AbstractCustomer {

    private int customerID;
    private String name;
    private LocalDate birthday;
    private List<Rental> rentals;

    public AbstractCustomer(int customerID, String name, LocalDate birthday) {
        this.customerID = customerID;
        this.name = name;
        this.birthday = birthday;
        this.rentals = new ArrayList<>();
    }


    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }
}

package Backend;

import java.time.LocalDate;

public class Customer extends AbstractCustomer {

    public Customer(int customerID, String name, LocalDate birthday) {
        super(customerID, name, birthday);
    }


}

import Backend.Customer;

import java.time.LocalDate;

public class CustomerAdministration {
    public static void main(String[] args) {
        LocalDate date = LocalDate.now();
        Customer c1 = new Customer(1, "Max Mustermann", date);



    }
}

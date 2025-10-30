package Backend;

import java.time.LocalDate;

public class Rental {

    private int rentalID;
    private LocalDate startDate;
    private LocalDate endDate;
    private double amount;
    private AbstractCustomer customer;

    public Rental(LocalDate startDate, LocalDate endDate, double amount, AbstractCustomer customer) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.amount = amount;
        this.customer = customer;
    }


    public int getRentalID() {
        return rentalID;
    }

    public void setRentalID(int rentalID) {
        this.rentalID = rentalID;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}

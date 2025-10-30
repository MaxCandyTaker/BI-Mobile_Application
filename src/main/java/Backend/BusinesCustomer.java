package Backend;

import java.time.LocalDate;

public class BusinesCustomer extends AbstractCustomer{

    private String company;
    private String companyAdress;


    public BusinesCustomer(int customerID, String name, LocalDate birthday, String company, String companyAdress) {
        super(customerID, name, birthday);
        this.company = company;
        this.companyAdress = companyAdress;
    }



    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getCompanyAdress() {
        return companyAdress;
    }

    public void setCompanyAdress(String companyAdress) {
        this.companyAdress = companyAdress;
    }
}

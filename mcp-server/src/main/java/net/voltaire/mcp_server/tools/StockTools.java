package net.voltaire.mcp_server.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;


public class StockTools {
    private List<Companies> companies = List.of(
         new Companies("Maroc Telecom", "telecom", 3.6, 10600, "Maroc"),
            new Companies("OCP", "Extraction minière", 5.6, 20000, "Maroc")
    );

    @Tool
    public List<Companies> getAllCompanies(){
        return companies;
    }

    @Tool
    public Companies getCompaniesByName(String name){
        return companies.stream().filter(c->
                c.name.equals(name)).findFirst().orElseThrow(
                ()->new RuntimeException("companies not found")
        );
    }

    @Tool
    public Stock getStockByCompanyName(String name){
        return new Stock(name, LocalDate.now(),300+Math.random()*300);
    }

    record Stock(String companyName, LocalDate date, double stock){}

   record Companies(String name, String activity,
                    @Description("The Turnover in Milliard MAD ")
                    double turnover,
                    int employeeCount, String country){}

}

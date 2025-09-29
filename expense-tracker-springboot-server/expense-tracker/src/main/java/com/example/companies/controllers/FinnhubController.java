//The general logic for the controller is that when the user selects an option from the
//dropdown (the dropdown gives them what information they want to find, like stocks,
//financial statements, etc...) and press submit, the frontend will call for an HTTP GET
//Request. The @GetMapping will notice the change, and will call the controller file,
//which will pass the information of the dropdown to the service method, which will build
// the API key
package com.example.companies.controllers;

import com.example.companies.services.FinnhubService;

//For creating web endpoints
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/finnhub")
public class FinnhubController {

    //Stores the service that will do the work. Will reference to it later
    private final FinnhubService finnhubService;

    //The constructor where SpringBoot will autowire thee service
    @Autowired
    public FinnhubController(FinnhubService finnhubService) {
        this.finnhubService = finnhubService;
    }

    //This is to get the information on the company profile (info about the company).
    @GetMapping("/profile/{ticker}")
    public String getCompanyProfile(@PathVariable String ticker) {
        //Calls the finnhub service. It will get the company information based on
        //the given ticker
        return finnhubService.getCompanyProfile(ticker);
    }

    //This is to get the stock price information for differrent companies
    @GetMapping("/stocks")
    public String getStocks (
        @RequestParam(name = "price", required = false, defaultValue = "false") String sortBy,
        @RequestParam(name = "order", required false, defaultValue = "asc") String order,
        @RequestParam(name = "date", required = false, defaultValue = "latest") String date {

            // You would then pass these variables to your service to handle the filtering logic.
            // For now, we'll just print them to show they were captured.
            System.out.println("Fetching stocks with the following filters:");
            System.out.println("Sort By: " + sortBy);
            System.out.println("Order: " + order);
            System.out.println("Date: " + (date != null ? date : "Not provided"));

            // Placeholder response
            return String.format("Returning stocks sorted by %s in %s order for date: %s", sortBy, order, date);
        }
    )
}
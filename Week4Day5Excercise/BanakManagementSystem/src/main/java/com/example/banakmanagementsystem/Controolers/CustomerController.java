package com.example.banakmanagementsystem.Controolers;

import Api.ApiResponse;
import com.example.banakmanagementsystem.Models.Customer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/bank-system")
public class CustomerController {

    private ArrayList<Customer> customers = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Customer> getCustomers(){
        return customers;
    }

    @PostMapping("/add")
    public ApiResponse addCustomer(@RequestBody Customer customer){
        customers.add(customer);
        return new ApiResponse("Customer added successfully");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateCustomer(@PathVariable int index, @RequestBody Customer customer){
        customers.set(index,customer);
        return new ApiResponse("Customer updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteCustomer(@PathVariable int index){
        customers.remove(index);
        return new ApiResponse("Customer deleted successfully");
    }

    @PutMapping("/deposit/{index}/{amount}")
    public ApiResponse depositMoney(@PathVariable int index, @PathVariable double amount){
        Customer c = customers.get(index);
        c.setBalance(c.getBalance() + amount);
        return new ApiResponse("Customer " + c.getUsername() + " deposit " + amount + "SR successfully");
    }

    @PutMapping("/withdraw/{index}/{amount}")
    public ApiResponse withdrawMoney(@PathVariable int index, @PathVariable double amount){
        Customer c = customers.get(index);
        if(c.getBalance() > amount){
            c.setBalance(c.getBalance()-amount);
            return new ApiResponse("Customer " + c.getUsername() + " withdraw " + amount + "SR successfully");
        }
        return new ApiResponse("Customer " + c.getUsername() + " has balance: " + c.getBalance() + " . can't withdraw " + amount + " SR" );
    }



}

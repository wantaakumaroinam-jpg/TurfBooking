    package com.project.TurfBookingManagement.contoller;

    import com.project.TurfBookingManagement.model.Customer;
    import com.project.TurfBookingManagement.service.CustomerService;

    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;
    @CrossOrigin(origins = "http://localhost:4200")
    @RestController
    @RequestMapping("/api/v1/")
    public class CustomerController {
        @Autowired
        CustomerService customerService;

        @GetMapping("/customers")
        public List<Customer> getAllCustomer(){
            return customerService.getAllCustomer();
        }

        @GetMapping("/customers/{id}")
        public Customer getAllCustomer(@PathVariable long id){

            return customerService.getCustomerByid(id);
        }

        @PostMapping("/customers")
        public Customer addCustomer(@RequestBody Customer customer) {
            return customerService.save(customer);
        }

        @PutMapping("/customers/{id}")
        public ResponseEntity<Customer> updateEmployee(@PathVariable long id,@RequestBody Customer customer)
        {
                Customer updatedCustomer=customerService.updateEmployee(id,customer);
                return ResponseEntity.ok(updatedCustomer);

            }
            @DeleteMapping("/customers/{id}")
            public  void deleteCustomer(@PathVariable long id){

            customerService.deleteCusomer(id);

            }


    }

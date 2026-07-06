package in.Project.__Spring_Security_Reg_Login_App.Service;


import in.Project.__Spring_Security_Reg_Login_App.Entity.Customer;
import in.Project.__Spring_Security_Reg_Login_App.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomerService implements UserDetailsService {

    @Autowired
    private CustomerRepository customerRepo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

       Customer c = customerRepo.findByEmail(email);

        return new User(c.getEmail(), c.getPwd(), Collections.emptyList());
    }
}

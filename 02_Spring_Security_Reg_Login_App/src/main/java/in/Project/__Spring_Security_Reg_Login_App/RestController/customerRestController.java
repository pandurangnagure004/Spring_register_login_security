package in.Project.__Spring_Security_Reg_Login_App.RestController;

import in.Project.__Spring_Security_Reg_Login_App.Entity.Customer;
import in.Project.__Spring_Security_Reg_Login_App.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class customerRestController {

    @Autowired
    private CustomerRepository customerRepo;

    @Autowired
    private PasswordEncoder pwdEncoder;

    @Autowired
    private AuthenticationManager authManager;


    @PostMapping("/login")
    public ResponseEntity<String> loginCheck(@RequestBody Customer customer){

        UsernamePasswordAuthenticationToken userToken=
                new UsernamePasswordAuthenticationToken(customer.getEmail(),customer.getPwd());

        try {
            Authentication authenticate = authManager.authenticate(userToken);

            if (authenticate.isAuthenticated()) {
                return new ResponseEntity<>(" Welcome to Spring Security Project", HttpStatus.OK);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return new ResponseEntity<>("Invalid Credentials",HttpStatus.BAD_REQUEST);
    }

    @PostMapping("/register")
    public ResponseEntity<String> saveCustomer(@RequestBody Customer customer){

       String encodedPwd = pwdEncoder.encode(customer.getPwd());
       customer.setPwd(encodedPwd);

        customerRepo.save(customer);

        return new ResponseEntity<>("Customer Successfully registered", HttpStatus.CREATED);
    }
}

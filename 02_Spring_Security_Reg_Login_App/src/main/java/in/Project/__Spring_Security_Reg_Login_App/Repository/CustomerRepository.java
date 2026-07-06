package in.Project.__Spring_Security_Reg_Login_App.Repository;

import in.Project.__Spring_Security_Reg_Login_App.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;



public interface CustomerRepository extends JpaRepository<Customer,Integer> {

        public Customer findByEmail(String email);

}

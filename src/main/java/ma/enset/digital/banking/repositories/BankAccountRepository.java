package ma.enset.digital.banking.repositories;

import ma.enset.digital.banking.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository extends JpaRepository<BankAccount, String>{
}

package com.Assignment.bms.Repositry;

import com.Assignment.bms.Model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankRepository extends JpaRepository <Account,Long>{

}

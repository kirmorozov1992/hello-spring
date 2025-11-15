package com.kirmorozov1992.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.kirmorozov1992.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long>{

}

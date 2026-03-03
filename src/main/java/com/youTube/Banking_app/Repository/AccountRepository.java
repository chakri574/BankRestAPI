package com.youTube.Banking_app.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;

import com.youTube.Banking_app.Entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long>
{

}

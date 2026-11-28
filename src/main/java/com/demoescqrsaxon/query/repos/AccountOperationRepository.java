package com.demoescqrsaxon.query.repos;

import com.demoescqrsaxon.query.entities.Account;
import com.demoescqrsaxon.query.entities.AccountOperation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountOperationRepository extends JpaRepository<AccountOperation,Long> {
    List<AccountOperation> findAllByAccount_Id(String id);
}

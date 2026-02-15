package com.bank.core_api.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.bank.core_api.entity.Account;
import com.bank.core_api.entity.Transaction;
import com.bank.core_api.entity.TransactionType;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // 🔹 Get transaction history
    List<Transaction> findByAccount(Account account);

    // 🔥 Daily Transfer Limit Query
    @Query("SELECT SUM(t.amount) FROM Transaction t " +
           "WHERE t.account.id = :accountId " +
           "AND t.type = :type " +
           "AND t.timestamp BETWEEN :start AND :end")
    BigDecimal getTodayTransferAmount(
            @Param("accountId") Long accountId,
			@Param("type") TransactionType type,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );
}

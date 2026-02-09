package com.gfg;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface WalletRepositoryInterf extends JpaRepository<Wallet, Integer> {

    Wallet findByPhoneNumber(String phoneNumber);

    @Query("update Wallet w set w.balance = :amount where w.phoneNumber = :phone")
    void updateWallet(String phoneNumber, Double amount);
}

package com.ozcan.rental.service;

import com.ozcan.rental.dao.DepositDAO;
import com.ozcan.rental.model.Deposit;

import java.time.LocalDate;

public class DepositService {
    private DepositDAO depositDAO;

    public DepositService(DepositDAO depositDAO) {
        this.depositDAO = depositDAO;
    }

    public void addDeposit(int rentalId, double amount) {
        Deposit d = new Deposit(0, rentalId, amount, LocalDate.now());
        depositDAO.addDeposit(d);
        System.out.println("Deposit eklendi: rentalId=" + rentalId + " amount=" + amount);
    }
}

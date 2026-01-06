package com.finance.tracker.controller;

import com.finance.tracker.model.Transaction;
import com.finance.tracker.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/{walletId}")
    public Transaction createTransaction(@PathVariable Long walletId, @RequestBody Transaction transaction) {
        return transactionService.createTransaction(walletId, transaction);
    }

    @GetMapping("/{walletId}")
    public List<Transaction> getTransactions(@PathVariable Long walletId) {
        return transactionService.getTransactionsByWalletId(walletId);
    }
}
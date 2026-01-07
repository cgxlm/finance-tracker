package com.finance.tracker.service;

import com.finance.tracker.model.Transaction;
import com.finance.tracker.model.Wallet;
import com.finance.tracker.repository.TransactionRepository;
import com.finance.tracker.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private WalletRepository walletRepository;

    public List<Transaction> getTransactionsByWalletId(Long walletId) {
        return transactionRepository.findByWalletId(walletId);
    }

    public Transaction createTransaction(Long walletId, Transaction transaction) {
        transaction.setId(null);
        Optional<Wallet> walletOptional = walletRepository.findById(walletId);

        if (walletOptional.isPresent()) {
            Wallet wallet = walletOptional.get();

            transaction.setWallet(wallet);
            transaction.setDate(LocalDateTime.now());

            wallet.setBalance(wallet.getBalance().add(transaction.getAmount()));

            walletRepository.save(wallet);

            return transactionRepository.save(transaction);
        }
        return null;
    }

    public void deleteTransaction(Long transactionId) {
        Optional<Transaction> transactionOp = transactionRepository.findById(transactionId);

        if (transactionOp.isPresent()) {
            Transaction transaction = transactionOp.get();
            Wallet wallet = transaction.getWallet();

            BigDecimal newBalance = wallet.getBalance().subtract(transaction.getAmount());
            wallet.setBalance(newBalance);

            walletRepository.save(wallet);

            transactionRepository.deleteById(transactionId);
        }
    }

    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id).orElseThrow(() -> new RuntimeException("Transaction not found"));
    }
}
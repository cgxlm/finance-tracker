package com.finance.tracker.service;

import com.finance.tracker.model.Wallet;
import com.finance.tracker.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    public List<Wallet> getAllWallets() {
        return walletRepository.findAll();
    }

    public Wallet createWallet(String name) {
        Optional<Wallet> existingWallet = walletRepository.findByName(name);

        if (existingWallet.isPresent()) {
            return existingWallet.get();
        }

        Wallet newWallet = new Wallet();
        newWallet.setName(name);
        newWallet.setBalance(java.math.BigDecimal.ZERO);
        return walletRepository.save(newWallet);
    }

    public Optional<Wallet> getWalletById(Long id) {
        return walletRepository.findById(id);
    }
}
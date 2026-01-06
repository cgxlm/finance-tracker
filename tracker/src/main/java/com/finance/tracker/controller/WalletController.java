package com.finance.tracker.controller;

import com.finance.tracker.model.Wallet;
import com.finance.tracker.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wallets") // The address is localhost:8080/wallets
public class WalletController {

    @Autowired
    private WalletService walletService;

    @GetMapping
    public List<Wallet> getAllWallets() {
        return walletService.getAllWallets();
    }

    @PostMapping
    public Wallet createWallet(@RequestBody Wallet wallet) {
        // We expect the user to send JSON like: { "name": "Monzo" }
        return walletService.createWallet(wallet.getName());
    }

    @GetMapping("/{id}")
    public Wallet getWalletById(@PathVariable Long id) {
        return walletService.getWalletById(id).orElseThrow(() -> new RuntimeException("Wallet not found"));
    }
}
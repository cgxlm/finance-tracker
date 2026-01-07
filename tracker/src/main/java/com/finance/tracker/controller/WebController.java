package com.finance.tracker.controller;

import com.finance.tracker.model.Transaction;
import com.finance.tracker.model.Wallet;
import com.finance.tracker.service.TransactionService;
import com.finance.tracker.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {

    @Autowired
    private WalletService walletService;

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/")
    public String showHome(Model model) {
        model.addAttribute("wallets", walletService.getAllWallets());
        return "home";
    }

    @PostMapping("/createWallet")
    public String createWallet(@RequestParam String name) {
        Wallet newWallet = walletService.createWallet(name);
        return "redirect:/wallet/" + newWallet.getId();
    }

    @GetMapping("/wallet/{id}")
    public String showWallet(@PathVariable Long id, Model model) {
        Wallet wallet = walletService.getWalletById(id).orElseThrow(() -> new RuntimeException("Wallet not found"));
        model.addAttribute("wallet", wallet);
        return "wallet";
    }

    @PostMapping("/wallet/{id}/add")
    public String addTransaction(@PathVariable Long id, @ModelAttribute Transaction transaction) {
        transactionService.createTransaction(id, transaction);
        return "redirect:/wallet/" + id;
    }

    @GetMapping("/transaction/{id}/delete")
    public String deleteTransaction(@PathVariable Long id) {
        Transaction transaction = transactionService.getTransactionById(id);
        Long walletId = transaction.getWallet().getId();

        transactionService.deleteTransaction(id);

        return "redirect:/wallet/" + walletId;
    }
}
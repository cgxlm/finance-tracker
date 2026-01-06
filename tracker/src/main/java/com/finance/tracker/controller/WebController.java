package com.finance.tracker.controller;

import com.finance.tracker.model.Transaction;
import com.finance.tracker.model.Wallet;
import com.finance.tracker.service.TransactionService;
import com.finance.tracker.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WebController {

    @Autowired
    private WalletService walletService;

    @Autowired
    private TransactionService transactionService;

    @GetMapping("/wallet/{id}")
    public String showWallet(@PathVariable Long id, Model model) {
        Wallet wallet = walletService.getWalletById(id).orElseThrow(() -> new RuntimeException("Wallet not found"));
        model.addAttribute("wallet", wallet);
        model.addAttribute("newTransaction", new Transaction());
        return "wallet";
    }

    @PostMapping("/wallet/{id}/add")
    public String addTransaction(@PathVariable Long id, @ModelAttribute Transaction transaction) {
        transactionService.createTransaction(id, transaction);
        return "redirect:/wallet/" + id;
    }
}
package org.example.controllers;

import org.example.services.AccountService;
import org.example.dto.DepositRequest;
import org.example.dto.FindTransactionResponse;
import org.example.dto.TransferRequest;
import org.example.dto.WithdrawRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final AccountService accService;

    public TransactionController(AccountService accService) {
        this.accService = accService;
    }

    @PutMapping("/deposit")
    public ResponseEntity<?> deposit(@RequestBody DepositRequest request) {

        int transactionId = accService.deposit(request.getAccountNumber(), request.getAmount());

        return ResponseEntity.status(HttpStatus.OK).body(transactionId);
    }

    @PutMapping("/withdraw")
    public ResponseEntity<?> withdraw(@RequestBody WithdrawRequest request) {

        int transactionId = accService.withdraw(request.getAccountNumber(), request.getAmount());

        return ResponseEntity.status(HttpStatus.OK).body(transactionId);
    }

    @GetMapping
    public ResponseEntity<?> findTransaction(@RequestParam int accountNumber, @RequestParam int transactionId) {

        FindTransactionResponse requestResponse =
                accService.getTransaction(accountNumber, transactionId);

        return ResponseEntity.status(HttpStatus.OK).body(requestResponse);
    }

    @GetMapping("/{accountNumber}")
    public ResponseEntity<?> accountTransactionHistory(@PathVariable int accountNumber) {

        List<FindTransactionResponse> requestResponseList = accService.getAccountTransactions(accountNumber);

        return ResponseEntity.status(HttpStatus.OK).body(requestResponseList);
    }

    @PutMapping("/transfer")
    public ResponseEntity<?> transfer(@RequestBody TransferRequest request) {

        int transferId = accService.transfer(
                request.getSenderAccount(),
                request.getRecipientAccount(),
                request.getAmount());

        return ResponseEntity.status(HttpStatus.OK).body(transferId);
    }

    @GetMapping("/{accountNumber}/{date}")
    public ResponseEntity<?> transactionsByDateList(
            @PathVariable int accountNumber, @PathVariable LocalDate date) {

        List<FindTransactionResponse> transactionsByDateList =
                accService.searchTransactionsByDate(accountNumber, date);

        return ResponseEntity.status(HttpStatus.OK).body(transactionsByDateList);
    }

    @GetMapping("/deposits/{accountNumber}")
    public ResponseEntity<?> depositList(@PathVariable int accountNumber) {

        List<FindTransactionResponse> depositList = accService.depositList(accountNumber);

        return ResponseEntity.status(HttpStatus.OK).body(depositList); // Status 200
    }

    @GetMapping("/withdraws/{accountNumber}")
    public ResponseEntity<?> withdrawList(@PathVariable int accountNumber) {

        List<FindTransactionResponse> withdrawList = accService.withdrawList(accountNumber);

        return ResponseEntity.status(HttpStatus.OK).body(withdrawList); // Status 200
    }

}

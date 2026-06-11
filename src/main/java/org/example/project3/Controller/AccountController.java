package org.example.project3.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiResponse;
import org.example.project3.DTO.AccountDTOin;
import org.example.project3.Model.User;
import org.example.project3.Service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/account")
public class AccountController {

    private final AccountService accountService;


    @GetMapping("/get/{account_id}")
    public ResponseEntity<?> getAll(@AuthenticationPrincipal User user, @PathVariable Integer account_id) {
        return ResponseEntity.status(200).body(accountService.getAccount(user.getId(), account_id));
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAll(@AuthenticationPrincipal User user) {
        return ResponseEntity.status(200).body(accountService.getAll(user.getId()));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAccount(@AuthenticationPrincipal User user, @RequestBody @Valid AccountDTOin accountDTOin) {
        accountService.addAccount(user.getId(), accountDTOin);
        return ResponseEntity.status(200).body(new ApiResponse("account added successfully"));
    }

    @PutMapping("/update/{account_id}")
    public ResponseEntity<?> updateAccount(@AuthenticationPrincipal User user, @PathVariable Integer account_id, @RequestBody @Valid AccountDTOin accountDTOin) {
        accountService.updateAccount(user.getId(), account_id, accountDTOin);
        return ResponseEntity.status(200).body(new ApiResponse("account updated successfully"));
    }

    @DeleteMapping("/delete/{account_id}")
    public ResponseEntity<?> deleteAccount(@AuthenticationPrincipal User user, @PathVariable Integer account_id) {
        accountService.deleteAccount(user.getId(), account_id);
        return ResponseEntity.status(200).body(new ApiResponse("account deleted successfully"));
    }



    @PutMapping("/activate/{account_id}")
    public ResponseEntity<?> activateAccount(@AuthenticationPrincipal User user, @PathVariable Integer account_id) {
        accountService.activateAccount(user.getId(), account_id);
        return ResponseEntity.status(200).body(new ApiResponse("account activated successfully"));
    }

    @PutMapping("/block/{account_id}")
    public ResponseEntity<?> blockAccount(@AuthenticationPrincipal User user, @PathVariable Integer account_id) {
        accountService.blockAccount(user.getId(), account_id);
        return ResponseEntity.status(200).body(new ApiResponse("account blocked successfully"));
    }


    @PutMapping("/deposit/{account_id}")
    public ResponseEntity<?> deposit(@AuthenticationPrincipal User user, @PathVariable Integer account_id, @RequestParam Double amount) {
        accountService.deposit(user.getId(), account_id, amount);
        return ResponseEntity.status(200).body(new ApiResponse("deposit successful"));
    }

    @PutMapping("/withdraw/{account_id}")
    public ResponseEntity<?> withdraw(@AuthenticationPrincipal User user, @PathVariable Integer account_id, @RequestParam Double amount) {
        accountService.withdraw(user.getId(), account_id, amount);
        return ResponseEntity.status(200).body(new ApiResponse("withdrawal successful"));
    }

    @PutMapping("/transfer/{from_account_id}/{to_account_id}")
    public ResponseEntity<?> transfer(@AuthenticationPrincipal User user, @PathVariable Integer from_account_id, @PathVariable Integer to_account_id, @RequestParam Double amount) {
        accountService.transfer(user.getId(), from_account_id, to_account_id, amount);
        return ResponseEntity.status(200).body(new ApiResponse("transfer successful"));
    }



}

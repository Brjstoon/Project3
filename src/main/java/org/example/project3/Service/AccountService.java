package org.example.project3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiException;
import org.example.project3.DTO.AccountDTOin;
import org.example.project3.Model.Account;
import org.example.project3.Model.Customer;
import org.example.project3.Model.User;
import org.example.project3.Repository.AccountRepository;
import org.example.project3.Repository.AuthRepository;
import org.example.project3.Repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AuthRepository authRepository;
    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;


    public Account getAccount(Integer user_id, Integer account_id){
        User user = authRepository.findUserById(user_id);
        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer == null) {
            throw new ApiException("customer not found");
        }
        return accountRepository.findAccountById(account_id);
    }

    public List<Account> getAll(Integer user_id) {
        User user = authRepository.findUserById(user_id);
        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer == null) {
            throw new ApiException("customer not found");
        }
        return accountRepository.findAccountsByCustomer(customer);
    }

    public void addAccount(Integer user_id, AccountDTOin accountDTOin) {
        User user = authRepository.findUserById(user_id);
        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer == null) {
            throw new ApiException("customer not found");
        }

        Account account = new Account();
        account.setAccountNumber(accountDTOin.getAccountNumber());
        account.setBalance(accountDTOin.getBalance());
        account.setIsActive(false);
        account.setCustomer(customer);

        accountRepository.save(account);
    }

    public void updateAccount(Integer user_id, Integer account_id, AccountDTOin accountDTOin) {
        User user = authRepository.findUserById(user_id);
        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer == null) {
            throw new ApiException("customer not found");
        }

        Account account = accountRepository.findAccountById(account_id);
        if (account == null) {
            throw new ApiException("account not found");
        }
        if (account.getCustomer() != customer){
            throw new ApiException("you don't have authority");
        }

        account.setAccountNumber(accountDTOin.getAccountNumber());
        account.setBalance(accountDTOin.getBalance());

        accountRepository.save(account);
    }

    public void deleteAccount(Integer user_id, Integer account_id) {
        User user = authRepository.findUserById(user_id);
        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer == null) {
            throw new ApiException("customer not found");
        }

        Account account = accountRepository.findAccountById(account_id);
        if (account == null) {
            throw new ApiException("account not found");
        }
        if (account.getCustomer() != customer){
            throw new ApiException("you don't have authority");
        }

        accountRepository.delete(account);
    }



    public void activateAccount(Integer user_id, Integer account_id) {
        User user = authRepository.findUserById(user_id);
        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer == null) {
            throw new ApiException("customer not found");
        }

        Account account = accountRepository.findAccountById(account_id);
        if (account == null) {
            throw new ApiException("account not found");
        }
        if (account.getCustomer() != customer){
            throw new ApiException("you don't have authority");
        }

        account.setIsActive(true);
        accountRepository.save(account);
    }

    public void blockAccount(Integer user_id, Integer account_id) {
        User user = authRepository.findUserById(user_id);
        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer == null) {
            throw new ApiException("customer not found");
        }

        Account account = accountRepository.findAccountById(account_id);
        if (account == null) {
            throw new ApiException("account not found");
        }
        if (account.getCustomer() != customer){
            throw new ApiException("you don't have authority");
        }

        account.setIsActive(false);
        accountRepository.save(account);
    }

    public void deposit(Integer user_id, Integer account_id, Double amount) {
        User user = authRepository.findUserById(user_id);
        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer == null) {
            throw new ApiException("customer not found");
        }

        Account account = accountRepository.findAccountById(account_id);
        if (account == null) {
            throw new ApiException("account not found");
        }
        if (account.getCustomer() != customer){
            throw new ApiException("you don't have authority");
        }
        if (!account.getIsActive()) {
            throw new ApiException("account is blocked");
        }

        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);
    }

    public void withdraw(Integer user_id, Integer account_id, Double amount) {
        User user = authRepository.findUserById(user_id);
        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer == null) {
            throw new ApiException("customer not found");
        }

        Account account = accountRepository.findAccountById(account_id);
        if (account == null) {
            throw new ApiException("account not found");
        }
        if (account.getCustomer() != customer){
            throw new ApiException("you don't have authority");
        }
        if (!account.getIsActive()) {
            throw new ApiException("account is blocked");
        }
        if (account.getBalance() < amount) {
            throw new ApiException("insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);
    }

    public void transfer(Integer user_id, Integer from_account_id, Integer to_account_id, Double amount) {
        User user = authRepository.findUserById(user_id);
        Customer customer = customerRepository.findCustomerByUser(user);
        if (customer == null) {
            throw new ApiException("customer not found");
        }

        Account fromAccount = accountRepository.findAccountById(from_account_id);
        if (fromAccount == null) {
            throw new ApiException("account not found");
        }
        if (fromAccount.getCustomer() != customer){
            throw new ApiException("you don't have authority");
        }
        if (!fromAccount.getIsActive()) {
            throw new ApiException("source account is blocked");
        }
        if (fromAccount.getBalance() < amount) {
            throw new ApiException("insufficient balance");
        }

        Account toAccount = accountRepository.findById(to_account_id)
                .orElseThrow(() -> new ApiException("destination account not found"));
        if (!toAccount.getIsActive()) {
            throw new ApiException("destination account is blocked");
        }

        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);
    }

}

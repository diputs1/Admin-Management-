package com.portal.service;

import com.portal.dto.AccountRequestDTO;
import com.portal.dto.AccountResponseDTO;
import java.util.List;

public interface AccountService {
    List<AccountResponseDTO> getAllAccounts();
    AccountResponseDTO createAccount(AccountRequestDTO requestDTO);
    AccountResponseDTO updateAccount(Integer id, AccountRequestDTO requestDTO);
    void deleteAccount(Integer id);
}

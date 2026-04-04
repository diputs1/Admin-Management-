package com.portal.service.impl;

import com.portal.dto.AccountRequestDTO;
import com.portal.dto.AccountResponseDTO;
import com.portal.entity.Account;
import com.portal.entity.Group;
import com.portal.exception.AppException;
import com.portal.exception.ErrorCode;
import com.portal.repository.AccountRepository;
import com.portal.repository.GroupRepository;
import com.portal.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final GroupRepository groupRepository;

    @Override
    public List<AccountResponseDTO> getAllAccounts() {
        return accountRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public AccountResponseDTO createAccount(AccountRequestDTO requestDTO) {
        if (accountRepository.existsByUsername(requestDTO.getUsername())) {
            throw new AppException(ErrorCode.NAME_ALREADY_EXISTS);
        }

        Account account = new Account();
        account.setUsername(requestDTO.getUsername());
        account.setFullName(requestDTO.getFullName());
        account.setEmail(requestDTO.getEmail());
        account.setPassword(requestDTO.getPassword());

        if (requestDTO.getGroupIds() != null && !requestDTO.getGroupIds().isEmpty()) {
            Set<Group> groups = new HashSet<>(groupRepository.findAllById(requestDTO.getGroupIds()));
            account.setGroups(groups);
        }

        return toDTO(accountRepository.save(account));
    }

    @Override
    public AccountResponseDTO updateAccount(Integer id, AccountRequestDTO requestDTO) {
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.ENTITY_NOT_FOUND));

        account.setFullName(requestDTO.getFullName());
        account.setEmail(requestDTO.getEmail());

        if (requestDTO.getPassword() != null && !requestDTO.getPassword().isBlank()) {
            account.setPassword(requestDTO.getPassword());
        }

        if (requestDTO.getGroupIds() != null) {
            Set<Group> groups = new HashSet<>(groupRepository.findAllById(requestDTO.getGroupIds()));
            account.setGroups(groups);
        }

        return toDTO(accountRepository.save(account));
    }

    @Override
    public void deleteAccount(Integer id) {
        if (!accountRepository.existsById(id)) {
            throw new AppException(ErrorCode.ENTITY_NOT_FOUND);
        }
        accountRepository.deleteById(id);
    }

    private AccountResponseDTO toDTO(Account account) {
        Set<String> groupNames = account.getGroups() == null ? new HashSet<>() :
                account.getGroups().stream()
                        .map(Group::getName)
                        .collect(Collectors.toSet());

        return AccountResponseDTO.builder()
                .id(account.getId())
                .username(account.getUsername())
                .fullName(account.getFullName())
                .email(account.getEmail())
                .groupNames(groupNames)
                .build();
    }
}

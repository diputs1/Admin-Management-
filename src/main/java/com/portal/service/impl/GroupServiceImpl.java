package com.portal.service.impl;

import com.portal.dto.GroupDTO;
import com.portal.entity.Group;
import com.portal.exception.AppException;
import com.portal.exception.ErrorCode;
import com.portal.repository.GroupRepository;
import com.portal.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class GroupServiceImpl implements GroupService {

    private final GroupRepository groupRepo;

    @Override
    public List<GroupDTO> getAllGroups() {
        return groupRepo.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public GroupDTO createGroup(GroupDTO groupDTO) {
        if (groupRepo.existsByName(groupDTO.getName())) {
            throw new AppException(ErrorCode.NAME_ALREADY_EXISTS);
        }
        Group group = new Group();
        group.setName(groupDTO.getName());
        return toDTO(groupRepo.save(group));
    }

    @Override
    public GroupDTO updateGroup(Integer id, GroupDTO groupDTO) {
        Group group = groupRepo.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.ENTITY_NOT_FOUND));
        group.setName(groupDTO.getName());
        return toDTO(groupRepo.save(group));
    }

    @Override
    public void deleteGroup(Integer id) {
        if (!groupRepo.existsById(id)) throw new AppException(ErrorCode.ENTITY_NOT_FOUND);
        groupRepo.deleteById(id);
    }

    private GroupDTO toDTO(Group group) {
        return GroupDTO.builder()
                .id(group.getId())
                .name(group.getName())
                .createDate(group.getCreateDate())
                .build();
    }
}

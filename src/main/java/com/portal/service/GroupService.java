package com.portal.service;

import com.portal.dto.GroupDTO;
import java.util.List;

public interface GroupService {
    List<GroupDTO> getAllGroups();
    GroupDTO createGroup(GroupDTO groupDTO);
    GroupDTO updateGroup(Integer id, GroupDTO groupDTO);
    void deleteGroup(Integer id);
}

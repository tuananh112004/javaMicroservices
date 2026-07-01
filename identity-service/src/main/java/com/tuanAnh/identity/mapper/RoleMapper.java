package com.tuanAnh.identity.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.tuanAnh.identity.dto.request.RoleRequest;
import com.tuanAnh.identity.dto.response.RoleResponse;
import com.tuanAnh.identity.entity.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest request);

    RoleResponse toRoleResponse(Role role);
}

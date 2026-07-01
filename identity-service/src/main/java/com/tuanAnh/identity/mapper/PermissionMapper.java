package com.tuanAnh.identity.mapper;

import org.mapstruct.Mapper;

import com.tuanAnh.identity.dto.request.PermissionRequest;
import com.tuanAnh.identity.dto.response.PermissionResponse;
import com.tuanAnh.identity.entity.Permission;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);

    PermissionResponse toPermissionResponse(Permission permission);
}

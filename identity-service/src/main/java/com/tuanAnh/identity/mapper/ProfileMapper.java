package com.tuanAnh.identity.mapper;

import org.mapstruct.Mapper;

import com.tuanAnh.identity.dto.request.ProfileCreationRequest;
import com.tuanAnh.identity.dto.request.UserCreationRequest;

@Mapper(componentModel = "spring")
public interface ProfileMapper {
    ProfileCreationRequest toProfileCreationRequest(UserCreationRequest request);
}

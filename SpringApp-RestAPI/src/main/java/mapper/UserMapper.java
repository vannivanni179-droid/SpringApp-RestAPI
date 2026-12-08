package com.spring.restapi.mapper;

import com.spring.restapi.dto.UserAddDto;
import com.spring.restapi.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
        // @Mapping(source = "fullName", target = "name")
    User userAddDtoToUser(UserAddDto userAddDto);
}
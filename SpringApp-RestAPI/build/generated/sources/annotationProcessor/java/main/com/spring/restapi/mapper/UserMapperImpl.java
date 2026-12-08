package com.spring.restapi.mapper;

import com.spring.restapi.dto.UserAddDto;
import com.spring.restapi.model.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-12-08T18:33:33+0700",
    comments = "version: 1.6.3, compiler: IncrementalProcessingEnvironment from gradle-java-compiler-worker-9.8.2.jar, environment: Java 27 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User userAddDtoToUser(UserAddDto userAddDto) {
        if ( userAddDto == null ) {
            return null;
        }

        User user = new User();

        user.setName( userAddDto.name() );
        user.setPassword( userAddDto.password() );
        user.setFullName( userAddDto.fullName() );

        return user;
    }
}

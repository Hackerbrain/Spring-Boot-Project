package com.student.student.mapper;

import com.student.student.entity.StudentEntity;
import com.student.student.model.StudentDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    StudentMapper INSTANCE = Mappers.getMapper(StudentMapper.class);

    @Mappings({
            @Mapping(target = "firstName", source = "firstName"),
            @Mapping(target = "lastName", source = "lastName"),
            @Mapping(target = "rollNo", source = "rollNo"),
            @Mapping(target = "email", source = "email")
    })
    StudentDTO toDto(StudentEntity student);

    @Mappings({
            @Mapping(target = "firstName", source = "firstName"),
            @Mapping(target = "lastName", source = "lastName"),
            @Mapping(target = "rollNo", source = "rollNo"),
            @Mapping(target = "email", source = "email")
    })
    StudentEntity toEntity(StudentDTO student);
}


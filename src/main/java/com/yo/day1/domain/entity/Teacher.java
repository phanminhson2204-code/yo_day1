package com.yo.day1.domain.entity;

import com.yo.day1.domain.AuditableEntity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "teachers")
public class Teacher extends AuditableEntity {
    @Id
    @Column(columnDefinition = "varchar(20)")
    private String teacherCode;

    @Column(columnDefinition = "varchar(100)")
    private String fullName;

    @Column(columnDefinition = "varchar(20)")
    private String email;

    @Column(columnDefinition = "varchar(100)")
    private String phone;

    @Enumerated(EnumType.STRING)
    private TeacherRole teacherRole;
}

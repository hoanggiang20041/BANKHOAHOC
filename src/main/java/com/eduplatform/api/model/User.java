package com.eduplatform.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;

import java.time.LocalDateTime;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    private String id;

    private String name;
    private String email;
    private String avatar;

    private String role; // student | admin

    private String joinDate; // usually string in frontend, could be ZonedDateTime in backend but we use
                             // string for simplicity if it matches frontend
    private String status; // active | inactive | pending | locked

    private Integer coursesEnrolled;
    private String phone;
}

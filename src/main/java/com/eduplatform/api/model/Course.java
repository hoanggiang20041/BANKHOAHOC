package com.eduplatform.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    private String id;

    private String title;
    private String instructor;
    private String thumbnail;
    private String category;

    private double rating;
    private int reviews;
    private double price;
    private double originalPrice;

    private Integer progress;
    private Integer totalLessons;
    private Integer completedLessons;
}

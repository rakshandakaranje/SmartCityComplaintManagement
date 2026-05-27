package com.project.smartcity.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter

public class Complaint {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)

    private Long id;

    private String name;

    private String phone;

    private String address;

    private String category;

    private String description;

    private String location;

    private String status="Pending";

    public Complaint(){}

}
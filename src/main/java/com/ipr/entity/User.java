package com.ipr.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class User {

    private UUID uuid;

    private String surname;

    private String name;

    private String middleName;

    private String address;

    public User(String surname, String name, String middleName, String address) {
        this.uuid = UUID.randomUUID();
        this.surname = surname;
        this.name = name;
        this.middleName = middleName;
        this.address = address;
    }
}

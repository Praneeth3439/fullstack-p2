package com.klu.entity;

import javax.persistence.*;

@Entity
@Table(name = "mine_site")
public class MineSite {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int mineId;

    private String name;
    private String location;
    private String status;

    public int getMineId() {
        return mineId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

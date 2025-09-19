package com.rs.user.service.entities;

import com.rs.user.service.entities.Rating;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="users")
@AllArgsConstructor
@NoArgsConstructor
//@Getter
//@Setter
//@Builder
public class User {
    @Id
    @Column(name="ID")
    private String id;

    @Column(name="NAME", length=20)
    private String name;

    @Column(name="email")
    private String email;

    @Column(name="ABOUT")
    private String about;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }

    public List<Rating> getRatings() {
        return ratings;
    }

    public void setRatings(List<Rating> ratings) {
        this.ratings = ratings;
    }

    @Transient  //Used when we don't want to include the field in the database
    private List<Rating> ratings = new ArrayList<>();
}

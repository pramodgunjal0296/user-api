package com.pramod.user_api.entities;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import java.util.HashSet;
import java.util.Set;




@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(name = "tags")
public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

   @ManyToMany(mappedBy = "tags")
   @ToString.Exclude
    private Set<User> users= new HashSet<>();

    public Tag(String name) {
        this.name = name;
    }
}
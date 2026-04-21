package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Table(name = "posts")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "post_gen")
    @SequenceGenerator(name = "post_gen",sequenceName = "post_seq",allocationSize = 1)
    Long id;
    String title;

    @ManyToMany(mappedBy = "posts")
    List<User> users;

    @OneToMany(mappedBy = "post")
    List<Comment> comments;

    @ManyToMany
    List<Tag> tags;
}

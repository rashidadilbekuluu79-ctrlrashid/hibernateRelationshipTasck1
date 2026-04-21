package org.example.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
@Entity
@Table(name = "user_profiles")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "user_profile_gen")
    @SequenceGenerator(name = "user_profile_gen", sequenceName = "user_profile_seq", allocationSize = 1)
    Long id;
    String bio;

    @OneToOne(mappedBy = "profile")
    User user;

}

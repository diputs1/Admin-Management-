package com.portal.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "Groups")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Group {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(name = "create_date")
    private LocalDate createDate = LocalDate.now();

    @ManyToMany(mappedBy = "groups")
    @JsonIgnoreProperties("groups")
    private Set<Account> accounts;
}

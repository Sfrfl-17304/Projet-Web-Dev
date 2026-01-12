package com.academiapp.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "etudiants")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    @Column(nullable = false)
    private String filiere;

    @Column(nullable = false)
    private String niveau;

    @Column(name = "groupe_td_tp")
    private String groupeTdTp;

    @ElementCollection
    @CollectionTable(name = "etudiant_competences", joinColumns = @JoinColumn(name = "etudiant_id"))
    @Column(name = "competence")
    private Set<String> competences = new HashSet<>();

    @ManyToMany(mappedBy = "etudiants")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Module> modules = new HashSet<>();

    @OneToMany(mappedBy = "etudiant", cascade = CascadeType.ALL)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Evaluation> evaluations = new HashSet<>();
}

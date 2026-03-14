package io.github.odevfred.sis_realtime_vote.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Entidade que representa uma enquete.
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Poll {
    // Identificador único da enquete.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Título exibido para os participantes.
    private String title;

    // Descrição opcional da enquete.
    private String description;

    // Opções de votação vinculadas à enquete.
    @OneToMany(mappedBy = "poll", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<VoteOption> options;
}

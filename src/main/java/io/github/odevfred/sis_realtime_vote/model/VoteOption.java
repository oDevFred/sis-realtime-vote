package io.github.odevfred.sis_realtime_vote.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Entidade que representa uma opção dentro de uma enquete.
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VoteOption {
    // Identificador único da opção de voto.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Texto da opção exibida ao usuário.
    private String title;

    // Quantidade total de votos recebidos por esta opção.
    private Long voteCount = 0L;

    // Referência para a enquete dona desta opção.
    @ManyToOne
    @JoinColumn(name = "poll_id")
    @JsonBackReference
    private Poll poll;

}

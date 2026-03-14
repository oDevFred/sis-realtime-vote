package io.github.odevfred.sis_realtime_vote.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.odevfred.sis_realtime_vote.model.VoteOption;

// Repositório JPA para operações de persistência da entidade VoteOption.
public interface VoteOptionRepository extends JpaRepository<VoteOption, Long> {

}

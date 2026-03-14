package io.github.odevfred.sis_realtime_vote.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.odevfred.sis_realtime_vote.model.Poll;

// Repositório JPA para operações de persistência da entidade Poll.
public interface PollRepository extends JpaRepository<Poll, Long> {

}

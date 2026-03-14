package io.github.odevfred.sis_realtime_vote.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.odevfred.sis_realtime_vote.model.Poll;

public interface PollRepository extends JpaRepository<Poll, Long> {

}

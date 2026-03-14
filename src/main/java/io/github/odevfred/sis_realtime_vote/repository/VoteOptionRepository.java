package io.github.odevfred.sis_realtime_vote.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.odevfred.sis_realtime_vote.model.VoteOption;

public interface VoteOptionRepository extends JpaRepository<VoteOption, Long> {

}

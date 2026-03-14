package io.github.odevfred.sis_realtime_vote.service;

import java.util.List;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import io.github.odevfred.sis_realtime_vote.model.Poll;
import io.github.odevfred.sis_realtime_vote.model.VoteOption;
import io.github.odevfred.sis_realtime_vote.repository.PollRepository;
import io.github.odevfred.sis_realtime_vote.repository.VoteOptionRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PollService {
    private final PollRepository pollRepository;
    private final VoteOptionRepository voteOptionRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public Poll createPoll(Poll poll) {
        if (poll.getOptions() != null) {
            poll.getOptions().forEach(option -> {
                option.setPoll(poll);
                option.setVoteCount(0L);
            });
        }
        Poll savedPoll = pollRepository.save(poll);
        
        messagingTemplate.convertAndSend("/topic/polls", pollRepository.findAll());
        
        return savedPoll;
    }

    public void vote(Long optionId) {
        VoteOption option = voteOptionRepository.findById(optionId)
                        .orElseThrow(() -> new RuntimeException("Opção de voto não encontrada com o ID: " + optionId));
        
        option.setVoteCount(option.getVoteCount() + 1);

        voteOptionRepository.save(option);
        messagingTemplate.convertAndSend("/topic/polls", pollRepository.findAll());
    }

    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

}

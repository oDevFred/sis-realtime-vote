package io.github.odevfred.sis_realtime_vote.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.odevfred.sis_realtime_vote.model.Poll;
import io.github.odevfred.sis_realtime_vote.service.PollService;
import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api/polls")
@RequiredArgsConstructor
public class PollController {
    private final PollService pollService;

    @PostMapping
    public Poll createPoll(@RequestBody Poll poll) {
        return pollService.createPoll(poll);
    }

    @GetMapping
    public List<Poll> getAllPolls() {
        return pollService.getAllPolls();
    }
    
    @PostMapping("/vote/{optionId}")
    public void vote(@PathVariable Long optionId) {
        pollService.vote(optionId);
    }
    
}

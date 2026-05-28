package com.example.rewards_api.controller;

import com.example.rewards_api.dto.response.CustomerRewardResponseDTO;
import com.example.rewards_api.service.RewardService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/rewards")
public class RewardController {

    private final RewardService rewardService;

    public RewardController(
            RewardService rewardService) {

        this.rewardService = rewardService;
    }

    @GetMapping
    public List<CustomerRewardResponseDTO>
    getRewards() {

        return rewardService.getRewards();
    }

    @GetMapping("/date-range")
    public List<CustomerRewardResponseDTO>
    getRewardsByDateRange(

            @RequestParam String startDate,

            @RequestParam String endDate) {

        return rewardService
                .getRewardsByDateRange(
                        startDate,
                        endDate
                );
    }
}
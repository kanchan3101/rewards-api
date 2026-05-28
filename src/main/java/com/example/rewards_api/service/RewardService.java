package com.example.rewards_api.service;

import com.example.rewards_api.dto.response.CustomerRewardResponseDTO;

import java.util.List;

public interface RewardService {

    List<CustomerRewardResponseDTO>
    getRewards();

    List<CustomerRewardResponseDTO>
    getRewardsByDateRange(
            String startDate,
            String endDate
    );
}
package com.rs.rating.service.services.impl;

import com.rs.rating.service.entities.Rating;
import com.rs.rating.service.repositories.RatingRepository;
import com.rs.rating.service.services.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RatingServiceImpl implements RatingService {

    @Autowired
    private RatingRepository ratingRepository;
    @Override
    public Rating saveRating(Rating rating) {
        String randomRatingId = UUID.randomUUID().toString();
        rating.setRatingId(randomRatingId);
        return ratingRepository.save(rating);
    }

    @Override
    public List<Rating> getAllRating() {
        return ratingRepository.findAll();
    }

    @Override
    public Rating getRatingbyId(String ratingId) {
        return null;
    }

    @Override
    public List<Rating> getAllByUser(String userId) {
        return ratingRepository.findByUserId(userId);
    }

    @Override
    public List<Rating> getAllByHotel(String hotelId) {
        return ratingRepository.findByHotelId(hotelId);
    }
}

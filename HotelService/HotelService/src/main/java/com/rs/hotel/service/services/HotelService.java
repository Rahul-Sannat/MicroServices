package com.rs.hotel.service.services;

import com.rs.hotel.service.entities.Hotel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface HotelService {

    //Create hotel
    Hotel saveHotel(Hotel hotel);

    //Get all Hotels
    List<Hotel> getAllHotels();

    //Get single Hotel
    Hotel getHotelById(String hotelId);
}

package com.Booking.movie;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Movies {
	
	@GetMapping("/user")
	public String allUser() {

        return "welcome user";
	}
}

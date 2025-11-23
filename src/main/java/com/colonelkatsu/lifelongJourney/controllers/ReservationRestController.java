package com.colonelkatsu.lifelongJourney.controllers;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.colonelkatsu.lifelongJourney.entity.Reservation;
import com.colonelkatsu.lifelongJourney.services.ReservationService;

@RestController
public class ReservationRestController {

	//private static Sheets sheetsService;
	//private static String SPREADSHEET_ID = "1xStDSu-Mz55THvzZaS9PzmjIkiAKQCZG5ND_W5JPFMU";

	@Autowired
	private ReservationService reservationService;

	@GetMapping("/get-reservations")
	public List<Reservation> getReservations() {
		return reservationService.findAllByOrderByCreatedAtDesc();
	}

	@PostMapping(value = "/save-reservation", consumes = { "application/json" })
	public Reservation saveReservation(@Valid @RequestBody Reservation reservation)
			throws IOException, GeneralSecurityException {

		if (reservation.getAttendee() == null) {
			reservation.setAttendee(0);
		}
		/*
		sheetsService = SheetsServiceUtil.getSheetsService();
		ValueRange body = new ValueRange()
				.setValues(Arrays.asList(
						Arrays.asList("Expenses January"),
						Arrays.asList("books", "30"),
						Arrays.asList("pens", "10"),
						Arrays.asList("Expenses February"),
						Arrays.asList("clothes", "20"),
						Arrays.asList("shoes", "5")));
		UpdateValuesResponse result = sheetsService.spreadsheets().values()
				.update(SPREADSHEET_ID, "A1", body)
				.setValueInputOption("RAW")
				.execute();
		 */
		return reservationService.save(reservation);
	}
}
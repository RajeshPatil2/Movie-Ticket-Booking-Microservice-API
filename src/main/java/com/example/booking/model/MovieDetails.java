package com.example.booking.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class MovieDetails  {

	@Id
	private int movieId;
	private String movieTitle;
	private String leadActorName;
	private String directorName;
	private float ticketPrice;
	private String startTime;
	private String endTime;
	private int scrrenNo;

	public int getMovieId() {
		return movieId;
	}

	public void setMovieId(int movieId) {
		this.movieId = movieId;
	}

	public String getMovieTitle() {
		return movieTitle;
	}

	public void setMovieTitle(String movieTitle) {
		this.movieTitle = movieTitle;
	}

	public String getLeadActorName() {
		return leadActorName;
	}

	public void setLeadActorName(String leadActorName) {
		this.leadActorName = leadActorName;
	}

	public String getDirectorName() {
		return directorName;
	}

	public void setDirectorName(String directorName) {
		this.directorName = directorName;
	}

	public float getTicketPrice() {
		return ticketPrice;
	}

	public void setTicketPrice(float ticketPrice) {
		this.ticketPrice = ticketPrice;
	}

	public String getStartTime() {
		return startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getEndTime() {
		return endTime;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	public int getScrrenNo() {
		return scrrenNo;
	}

	public void setScrrenNo(int scrrenNo) {
		this.scrrenNo = scrrenNo;
	}
}

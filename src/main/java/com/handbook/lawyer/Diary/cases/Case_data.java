package com.handbook.lawyer.Diary.cases;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Component
@Entity
@Table(name="Case_data")
public class Case_data {

	private LocalDate regDate;
	private LocalDate prevDate;
	private String nameofCourt;
	private String typeofCourt;
	
	@Id
	private int caseno;
	private String nameofParty;
	private String particular;
	private String particularType;
	private String year;
	private String stage;
	private String stageType;
	private LocalDate nextDate;
	
	public Case_data()
	{
		
	}

	public Case_data(LocalDate regDate, LocalDate prevDate, String nameofCourt, String typeofCourt, int caseno,
			String nameofParty, String particular, String particularType, String year, String stage, String stageType,
			LocalDate nextDate) {
		super();
		this.regDate = regDate;
		this.prevDate = prevDate;
		this.nameofCourt = nameofCourt;
		this.typeofCourt = typeofCourt;
		this.caseno = caseno;
		this.nameofParty = nameofParty;
		this.particular = particular;
		this.particularType = particularType;
		this.year = year;
		this.stage = stage;
		this.stageType = stageType;
		this.nextDate = nextDate;
	}

	public LocalDate getRegDate() {
		return regDate;
	}

	public void setRegDate(LocalDate regDate) {
		this.regDate = regDate;
	}

	public LocalDate getPrevDate() {
		return prevDate;
	}

	public void setPrevDate(LocalDate prevDate) {
		this.prevDate = prevDate;
	}

	public String getNameofCourt() {
		return nameofCourt;
	}

	public void setNameofCourt(String nameofCourt) {
		this.nameofCourt = nameofCourt;
	}

	public String getTypeofCourt() {
		return typeofCourt;
	}

	public void setTypeofCourt(String typeofCourt) {
		this.typeofCourt = typeofCourt;
	}

	public int getCaseno() {
		return caseno;
	}

	public void setCaseno(int caseno) {
		this.caseno = caseno;
	}

	public String getNameofParty() {
		return nameofParty;
	}

	public void setNameofParty(String nameofParty) {
		this.nameofParty = nameofParty;
	}

	public String getParticular() {
		return particular;
	}

	public void setParticular(String particular) {
		this.particular = particular;
	}

	public String getParticularType() {
		return particularType;
	}

	public void setParticularType(String particularType) {
		this.particularType = particularType;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getStage() {
		return stage;
	}

	public void setStage(String stage) {
		this.stage = stage;
	}

	public String getStageType() {
		return stageType;
	}

	public void setStageType(String stageType) {
		this.stageType = stageType;
	}

	public LocalDate getNextDate() {
		return nextDate;
	}

	public void setNextDate(LocalDate nextDate) {
		nextDate = nextDate;
	}

	@Override
	public String toString() {
		return "Case [regDate=" + regDate + ", prevDate=" + prevDate + ", nameofCourt=" + nameofCourt + ", typeofCourt="
				+ typeofCourt + ", caseno=" + caseno + ", nameofParty=" + nameofParty + ", particular=" + particular
				+ ", particularType=" + particularType + ", year=" + year + ", stage=" + stage + ", stageType="
				+ stageType + ", NextDate=" + nextDate + "]";
	}
	
	
	
}

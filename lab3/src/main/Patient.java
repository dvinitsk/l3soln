package main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Patient {
	String patientId;
	String name;
	String dateOfBirth;
	Insurance insurance;

	private List<Consultation> scheduledAppointments = new ArrayList<>();

	public Patient(String patientId, String name, String dateOfBirth, Insurance insurance) {
		
		if (patientId == null || patientId.isBlank()) {
            throw new IllegalArgumentException("Patient Id can't be empty");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Patient Name can't be empty");
        }

		this.patientId = patientId;
		this.name = name;
		this.dateOfBirth = dateOfBirth;
		this.insurance = insurance;
	}

	public List<Consultation> getScheduledAppointments() {
		return Collections.unmodifiableList(this.scheduledAppointments);
	}

	public int getScheduledAppointmentsCount() {
		return scheduledAppointments.size();
	}

	void addAppointment(Consultation c) {
		scheduledAppointments.add(c);
	}

	boolean removeAppointmentAt(int idx) {
		if (idx < 0 || idx >= scheduledAppointments.size())
			return false;
		scheduledAppointments.remove(idx);
		return true;
	}

	public String getDateOfBirth() {
		return this.dateOfBirth;
	}

	public Insurance getInsurance() {
		return this.insurance;
	}

	public String getName() {
		return this.name;
	}

	public String getPatientId() {
		return this.patientId;
	}

}
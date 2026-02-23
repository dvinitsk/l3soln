package main;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PMSystem {

	private static final int MAX_ACTIVE_APPTS_PER_PATIENT = 3;

	private final Map<String, Patient> patients = new HashMap<>();

	private final List<Consultation> allAppointments = new ArrayList<>();

	public PMSystem() {

	}

	public Consultation createConsultation(MedicalConsultationFactory factory, String patientName, String doctorName) {
		if (factory == null)
			throw new IllegalArgumentException("Factory can't be null");
		return factory.createConsultation(patientName, doctorName);
	}

	public void registerPatient(String patientId, String name, String dateOfBirth, Insurance insurance) {
		
		Patient p = new Patient(patientId, name, dateOfBirth, insurance);
		patients.put(patientId, p);
	}

	public Patient getPatient(String patientId) {
		return patients.get(patientId);
	}

	public List<Patient> getAllPatients() {
		return new ArrayList<>(patients.values());
	}

	public List<Consultation> getAllAppointments() {
		return new ArrayList<>(allAppointments);
	}

	public boolean scheduleConsultation(String patientId, MedicalConsultationFactory factory, String doctorName) {
		Patient p = patients.get(patientId);
		if (p == null)
			return false;

		if (p.getScheduledAppointmentsCount() >= MAX_ACTIVE_APPTS_PER_PATIENT) {
			return false;
		}

		Consultation c = createConsultation(factory, p.getName(), doctorName);
		p.addAppointment(c);
		allAppointments.add(c);
		return true;
	}

	public boolean cancelConsultation(String patientId, int appointmentIndex) {
		Patient p = patients.get(patientId);
		if (p == null) {
			return false;
		}

		if (!p.removeAppointmentAt(appointmentIndex)) {
			return false;
		}

		return true;
	}

}

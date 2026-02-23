package main;

public class EmergencyConsultationFactory implements MedicalConsultationFactory {
	@Override
	public Consultation createConsultation(String patientName, String doctorName) {
		return new EmergencyConsultation(patientName, doctorName);
	}
}
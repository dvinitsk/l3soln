package main;

public interface MedicalConsultationFactory {
	Consultation createConsultation(String patientName, String doctorName);
}
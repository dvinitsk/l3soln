package main;

public class InPersonConsultationFactory implements MedicalConsultationFactory {
	@Override
	public Consultation createConsultation(String patientName, String doctorName) {
		return new InPersonConsultation(patientName, doctorName);
	}
}
package main;

public class TelemedicineConsultationFactory implements MedicalConsultationFactory {

	@Override
	public Consultation createConsultation(String patientName, String doctorName) {
		return new TelemedicineConsultation(patientName, doctorName);

	}

}
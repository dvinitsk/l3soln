package main;

public class TelemedicineConsultation extends Consultation {

	public TelemedicineConsultation(String patientName, String doctorName) {
		super(patientName, doctorName);
	}

	@Override
	public String getDetails() {

		return "Telemedicine Consultation, Patient: " + this.patientName + ", Doctor: " + this.doctorName;
	}

}

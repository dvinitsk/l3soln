package main;

public class InPersonConsultation extends Consultation {
	public InPersonConsultation(String patientName, String doctorName) {
		super(patientName, doctorName);

	}

	@Override
	public String getDetails() {
		return "In-Person Consultation, Patient: " + this.patientName + ", Doctor: " + this.doctorName;
	}

}

package main;

public class EmergencyConsultation extends Consultation {
	// TODO complete the class

	public EmergencyConsultation(String patientName, String doctorName) {
		super(patientName, doctorName);
	}

	@Override
	public String getDetails() {
		return "Emergency Visit, Patient: " + this.patientName + ", Doctor: " + this.doctorName;
	}
}

package main;

public abstract class Consultation {

	protected String patientName;
	protected String doctorName;

	public Consultation(String patientName, String doctorName) {
		this.patientName = patientName;
		this.doctorName = doctorName;
	}

	public String getPatientName() {
		return this.patientName;
	}

	public String getDoctorName() {
		return this.doctorName;
	}

	public abstract String getDetails();
}

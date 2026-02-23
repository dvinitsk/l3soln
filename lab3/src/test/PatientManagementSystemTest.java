package test;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import main.Consultation;
import main.EmergencyConsultation;
import main.EmergencyConsultationFactory;
import main.InPersonConsultation;
import main.InPersonConsultationFactory;
import main.Insurance;
import main.PMSystem;
import main.Patient;
import main.TelemedicineConsultation;
import main.TelemedicineConsultationFactory;

public class PatientManagementSystemTest {

	private PMSystem system;

	@Before
	public void setUp() {
		system = new PMSystem();
	}

	@Test
	public void testCreateInPersonConsultation() {
		Consultation consultation = system.createConsultation(new InPersonConsultationFactory(), "John Doe",
				"Dr. Smith");
		assertNotNull(consultation);
		assertEquals("In-Person Consultation", consultation.getDetails().split(",")[0]);
		assertTrue(consultation instanceof InPersonConsultation);
	}

	@Test
	public void testCreateTelemedicineConsultation() {
		Consultation consultation = system.createConsultation(new TelemedicineConsultationFactory(), "Jane Doe",
				"Dr. Brown");
		assertNotNull(consultation);
		assertEquals("Telemedicine Consultation", consultation.getDetails().split(",")[0]);
		assertTrue(consultation instanceof TelemedicineConsultation);
	}

	@Test
	public void testCreateEmergencyConsultation() {
		Consultation consultation = system.createConsultation(new EmergencyConsultationFactory(), "Mike Ross",
				"Dr. Adams");
		assertNotNull(consultation);
		assertEquals("Emergency Visit", consultation.getDetails().split(",")[0]);
		assertTrue(consultation instanceof EmergencyConsultation);
	}

	@Test
	public void testPatientRegistration() {
//    	Doctor doctor = new Doctor();
		Insurance insurance = new Insurance();
		system.registerPatient("P001", "Alice Johnson", "1970-01-01", insurance);
		Patient patient = system.getPatient("P001");

		assertNotNull(patient);
		assertEquals("Alice Johnson", patient.getName());
		assertEquals("P001", patient.getPatientId());
	}

	@Test
	public void testScheduleConsultationForPatient() {

		Insurance insurance = new Insurance();
		system.registerPatient("P002", "Bob Marley", "1970-01-01", insurance);

		assertTrue(system.scheduleConsultation("P002", new InPersonConsultationFactory(), "Dr. Smith"));
		Patient patient = system.getPatient("P002");
		assertEquals(1, patient.getScheduledAppointmentsCount());
	}

	@Test
	public void testMaxAppointmentLimit() {
		Insurance insurance = new Insurance();
		system.registerPatient("P003", "Charlie Brown", "1999-01-01", insurance);

		// Schedule maximum allowed consultations
		for (int i = 1; i <= 3; i++) {
			assertTrue(system.scheduleConsultation("P003", new TelemedicineConsultationFactory(), "Dr. Adams"));
		}

		// Try to schedule one more consultation
		assertFalse(system.scheduleConsultation("P003", new EmergencyConsultationFactory(), "Dr. Smith"));

		Patient patient = system.getPatient("P003");
		assertEquals(3, patient.getScheduledAppointmentsCount());
	}

	@Test
	public void testCancelConsultation() {
		Insurance insurance = new Insurance();

		system.registerPatient("P004", "David Lee", "1999-01-01", insurance);
		system.scheduleConsultation("P004", new InPersonConsultationFactory(), "Dr. White");

		assertTrue(system.cancelConsultation("P004", 0));

		Patient patient = system.getPatient("P004");
		assertEquals(0, patient.getScheduledAppointmentsCount());

		// Test canceling non-existent consultation
		assertFalse(system.cancelConsultation("P004", 0));
	}

	@Test
	public void testInvalidConsultationType() {
		assertThrows(IllegalArgumentException.class, () -> {
			system.createConsultation(null, "Eve Carter", "Dr. Watson");
		});
	}

	@Test
	public void testInvalidPatientRegistration() {
		assertThrows(IllegalArgumentException.class, () -> {
			system.registerPatient("", "Invalid Patient", null, null);
		});

		assertThrows(IllegalArgumentException.class, () -> {
			system.registerPatient("P005", "", null, null);
		});
	}

	@Test
	public void testAppointmentSchedulingWithInvalidPatientId() {
		assertFalse(system.scheduleConsultation("INVALID", new InPersonConsultationFactory(), "Dr. Smith"));
	}

	@Test
	public void testCancelConsultationWithInvalidIds() {
		assertFalse(system.cancelConsultation("INVALID", 0));
	}

	@Test
	public void testGetAllPatientsAndAppointments() {
		system.registerPatient("P006", "Franklin West", "1970-01-01", null);
		system.registerPatient("P007", "Grace Kelly", "1970-01-01", null);

		system.scheduleConsultation("P006", new InPersonConsultationFactory(), "Dr. Green");
		system.scheduleConsultation("P007", new TelemedicineConsultationFactory(), "Dr. Blue");

		assertEquals(2, system.getAllPatients().size());
		assertEquals(2, system.getAllAppointments().size());
	}

	@Test
	public void testAppointmentCapacity() {
		system.registerPatient("P008", "Henry Ford", "1970-01-01", null);
		system.scheduleConsultation("P008", new InPersonConsultationFactory(), "Dr. Smith");

		Consultation consultation = system.getPatient("P008").getScheduledAppointments().get(0);
		assertTrue(consultation instanceof InPersonConsultation);
		// Try to cancel and reschedule
		assertTrue(system.cancelConsultation("P008", 0));
		assertEquals(0, system.getPatient("P008").getScheduledAppointmentsCount());
		assertTrue(system.scheduleConsultation("P008", new EmergencyConsultationFactory(), "Dr. Watson"));
		assertEquals(1, system.getPatient("P008").getScheduledAppointmentsCount());
	}

}

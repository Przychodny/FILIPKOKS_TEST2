package zadanie2;

import java.time.LocalDate;

public class Appointment {
    private Doctor doctor;
    private Patient patient;
    private LocalDate dateOfAppointment;

    public Appointment(Doctor doctor, Patient patient, LocalDate dateOfAppointment) {
        this.doctor = doctor;
        doctor.addAppointment(this);
        this.patient = patient;
        patient.addAppointment(this);
        this.dateOfAppointment = dateOfAppointment;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public LocalDate getDateOfAppointment() {
        return dateOfAppointment;
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "doctor=" + doctor +
                ", patient=" + patient +
                ", dateOfAppointment=" + dateOfAppointment +
                '}';
    }
}

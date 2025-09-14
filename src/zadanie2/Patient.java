package zadanie2;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Patient {
    private int id;
    private String surname;
    private String name;
    private String pesel;
    private LocalDate dateOfBirth;
    private List<Appointment> appointments;

    public Patient(int id, String surname, String name, String pesel, LocalDate dateOfBirth) {
        this.id = id;
        this.surname = surname;
        this.name = name;
        this.pesel = pesel;
        this.dateOfBirth = dateOfBirth;
        this.appointments = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public int getNumberOfAppointments() {
        return appointments.size();
    }

    public void addAppointment(Appointment appointment) {
        if (!appointments.contains(appointment)) {
            appointments.add(appointment);
        }
    }

    @Override
    public String toString() {
        return "Patient{" +
                "idOfPatient=" + id +
                ", surname='" + surname + '\'' +
                ", name='" + name + '\'' +
                ", pesel='" + pesel + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                '}';
    }
}

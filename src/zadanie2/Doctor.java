package zadanie2;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class Doctor {
    private int id;
    private String surname;
    private String name;
    private String specialization;
    private LocalDate dayOfBirth;
    private String nip;
    private String pesel;
    private List<Appointment> appointments;

    public Doctor(int id, String surname, String name, String specialization, LocalDate dayOfBirth, String nip, String pesel) {
        this.id = id;
        this.surname = surname;
        this.name = name;
        this.specialization = specialization;
        this.dayOfBirth = dayOfBirth;
        this.nip = nip;
        this.pesel = pesel;
        this.appointments = new ArrayList<>();
    }

    public int getId() {
        return id;
    }
    public String getSpecialization() {
        return specialization;
    }

    public LocalDate getDayOfBirth() {
        return dayOfBirth;
    }

    public int getNumberOfAppointments() {
        return appointments.size();
    }
    public void addAppointment(Appointment appointment) {
        if (!appointments.contains(appointment)) {
            appointments.add(appointment);
        }
    }

    public int getNumbersOfPatient() {
//        var set = new HashSet<Patient>();
//        for (Appointment appointment : appointments) {
//            set.add(appointment.getPatient());
//        }
//        return set.size();

        return appointments.stream()
                .map(Appointment::getPatient)
                .collect(Collectors.toSet()).size();
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "idOfDoctor=" + id +
                ", surname='" + surname + '\'' +
                ", name='" + name + '\'' +
                ", specialization='" + specialization + '\'' +
                ", dayOfBirth=" + dayOfBirth +
                ", nip='" + nip + '\'' +
                ", pesel='" + pesel + '\'' +
                '}';
    }
}

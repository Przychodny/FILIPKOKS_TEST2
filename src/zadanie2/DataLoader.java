package zadanie2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class DataLoader {
    public static List<Patient> loadPatients(String filePath) throws Exception {
        List<Patient> patients = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine();

            String line;
            while ((line = br.readLine()) != null) {

                Patient patient = createPatient(line);
                if (patient != null) {
                    patients.add(patient);
                }
            }
        }
        return patients;
    }

    private static Patient createPatient(String line) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-M-d");

        try {
            String[] data = line.split("\t");
            int id = Integer.parseInt(data[0]);
            String surname = data[1];
            String name = data[2];
            String pesel = data[3];
            LocalDate dateOfBirth = LocalDate.parse(data[4], formatter);

            return new Patient(id, surname, name, pesel, dateOfBirth);
        } catch (Exception e) {
            return null;
        }
    }

    public static List<Doctor> loadDoctors(String filePath) throws Exception {
        List<Doctor> doctors = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine();

            String line;
            while ((line = br.readLine()) != null) {
                Doctor doctor = createDoctors(line);
                if (doctor != null) {
                    doctors.add(doctor);
                }
            }
        } //catch
        return doctors;
    }

    private static Doctor createDoctors(String line) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");                                    //todo try catch
            String[] data = line.split("\t");
            int id = Integer.parseInt(data[0]);
            String surname = data[1];
            String name = data[2];
            String specialization = data[3];
            LocalDate dateOfBirth;
            dateOfBirth = LocalDate.parse(data[4], formatter);
            String nip = data[5];
            String pesel = data[6];

            return new Doctor(id, surname, name, specialization, dateOfBirth, nip, pesel);
        } catch (Exception e) {
            return null;
        }
    }

    public static List<Appointment> loadAppointment(String filePath, List<Doctor> listOfDoctors,
                                                    List<Patient> listOfPatient) throws Exception {
        List<Appointment> appointments = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            br.readLine();

            String line;
            while ((line = br.readLine()) != null) {
                Appointment appointment = createAppointment(line, listOfDoctors, listOfPatient);
                appointments.add(appointment);
            }
        }
        return appointments;
    }

    private static Appointment createAppointment(String line, List<Doctor> listOfDoctors, List<Patient> listOfPatients) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-M-d");

        String[] dane = line.split("\t");
        int idOfDoctor = Integer.parseInt(dane[0]);
        int idOfPatient = Integer.parseInt(dane[1]);

        Doctor doctor = findDoctorById(listOfDoctors, idOfDoctor);
        Patient patient = findPatientById(listOfPatients, idOfPatient);

        if (doctor != null && patient != null) {
            try {
                LocalDate dateOfAppointment = LocalDate.parse(dane[2], formatter);
                return new Appointment(doctor, patient, dateOfAppointment);
            } catch (DateTimeParseException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    private static Patient findPatientById(List<Patient> listOfPatients, int idOfPatient) {
        for (Patient patient : listOfPatients) {
            if (patient.getId() == idOfPatient) {
                return patient;
            }
        }
        return null;
    }

    private static Doctor findDoctorById(List<Doctor> listOfDoctor, int idOfDoctor) {
        for (Doctor doctor : listOfDoctor) {
            if (doctor.getId() == idOfDoctor) {
                return doctor;
            }
        }
        return null;
    }
}

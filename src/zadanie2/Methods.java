package zadanie2;

import java.util.*;

public class Methods {

    public static Doctor getDoctorWithMaxAppointments(List<Doctor> doctors) {
        if (doctors == null || doctors.isEmpty()) {
            throw new IllegalArgumentException();
        }
        return Collections.max(doctors, Comparator.comparing(Doctor::getNumberOfAppointments));
    }
    public static Patient getPatientWithMaxAppointments(List<Patient> patients) {
        if (patients == null || patients.isEmpty()) {
            throw new IllegalArgumentException();
        }
        patients.sort(Comparator.comparing(Patient::getNumberOfAppointments).reversed());

        return patients.get(0);
    }
    private static Map<String, Integer> specializationsCounter(List<Doctor> listOfDoctors) {
        if (listOfDoctors == null || listOfDoctors.isEmpty()) {
            throw new IllegalArgumentException();
        }
        Map<String, Integer> counter = new HashMap<>();

        for (Doctor doctor : listOfDoctors) {
            String specialization = doctor.getSpecialization();
            counter.put(specialization, counter.getOrDefault(specialization, 0) + 1);
        }
        return counter;
    }

    private static String findTheMostPopularSpecialization(Map<String, Integer> specializationCounter) {
        String theMostPopularSpecialization = null;
        int maxNumber = 0;

        for (Map.Entry<String, Integer> entry : specializationCounter.entrySet()) {
            if (entry.getValue() > maxNumber) {
                maxNumber = entry.getValue();
                theMostPopularSpecialization = entry.getKey();
            }
        }
        return theMostPopularSpecialization;
    }

    public static String getTheMostPopularSpecialization(List<Doctor> listOfDoctors) {
        Map<String, Integer> counter = specializationsCounter(listOfDoctors);

        return findTheMostPopularSpecialization(counter);
    }

    private static Map<Integer, Integer> mapNumberOfAppointmentsInTheYear(List<Appointment> listOfAppointments) {
        Map<Integer, Integer> numbersOfAppointmentInTheYear = new HashMap<>();

        for (Appointment appointment : listOfAppointments) {
            int year = appointment.getDateOfAppointment().getYear();
            numbersOfAppointmentInTheYear.put(year, numbersOfAppointmentInTheYear.getOrDefault(year, 0) + 1);
        }
        return numbersOfAppointmentInTheYear;
    }

    private static int findYearWithTheBiggestNumberOfAppointments(Map<Integer, Integer> numberOfAppointment) {
        int theMostPopularYear = 0;
        int maxNumber = 0;

        for (Map.Entry<Integer, Integer> entry : numberOfAppointment.entrySet()) {
            if (entry.getValue() > maxNumber) {
                maxNumber = entry.getValue();
                theMostPopularYear = entry.getKey();
            }
        }
        return theMostPopularYear;
    }

    public static int getYearWithTheBiggestNumberOfAppointments(List<Appointment> listOfAppointments) {
        if (listOfAppointments == null || listOfAppointments.isEmpty()) {
            throw new IllegalArgumentException();
        }
        Map<Integer, Integer> counter = mapNumberOfAppointmentsInTheYear(listOfAppointments);

        return findYearWithTheBiggestNumberOfAppointments(counter);
    }

    public static List<Doctor> getTheOldestDoctors(List<Doctor> listOfDoctors, int numbersOfDoctors) {
        if (listOfDoctors == null || listOfDoctors.isEmpty()) {
            throw new IllegalArgumentException();
        }
        listOfDoctors.sort(Comparator.comparing(Doctor::getDayOfBirth).reversed());

        return listOfDoctors.subList(0, numbersOfDoctors);
    }

    public static List<Doctor> getDoctorsWithMaxAppointments(List<Doctor> listOfDoctos, int numbersOfDoctors) {
        if (listOfDoctos == null || listOfDoctos.isEmpty()) {
            throw new IllegalArgumentException();
        }
        listOfDoctos.sort(Comparator.comparing(Doctor::getNumberOfAppointments).reversed());

        return listOfDoctos.subList(0, numbersOfDoctors);
    }
    private static Map<Patient, Set<Doctor>> mapDoctorsOfPatient(List<Appointment> listOfAppointments) {
        if (listOfAppointments == null || listOfAppointments.isEmpty()) {
            throw new IllegalArgumentException();
        }
        Map<Patient, Set<Doctor>> doctorsOfPatient = new HashMap<>();

        for (Appointment appointment : listOfAppointments) {
            Patient patient = appointment.getPatient();
            Doctor doctor = appointment.getDoctor();

            doctorsOfPatient.putIfAbsent(patient, new HashSet<>());
            doctorsOfPatient.get(patient).add(doctor);
        }
        return doctorsOfPatient;
    }

    public static List<Patient> getPatientsWithNumberOfDoctors(List<Appointment> listOfAppointments, int numberOfDoctors) {
        if (listOfAppointments == null || listOfAppointments.isEmpty()) {
            throw new IllegalArgumentException();
        }
        List<Patient> patients = new ArrayList<>();
        Map<Patient, Set<Doctor>> doctorsOfPatien = mapDoctorsOfPatient(listOfAppointments);

        for (Map.Entry<Patient, Set<Doctor>> entry : doctorsOfPatien.entrySet()) {
            if (entry.getValue().size() >= numberOfDoctors) {
                patients.add(entry.getKey());
            }
        }
        return patients;
    }

    private static Map<Doctor, Set<Patient>> mapPatiensOfDoctor(List<Appointment> listOfAppointments) {
        if (listOfAppointments == null || listOfAppointments.isEmpty()) {
            throw new IllegalArgumentException();
        }
        Map<Doctor, Set<Patient>> patientsOfDoctor = new HashMap<>();

        for (Appointment appointment : listOfAppointments) {
            Doctor lekarz = appointment.getDoctor();
            Patient pacjent = appointment.getPatient();

            patientsOfDoctor.putIfAbsent(lekarz, new HashSet<>());
            patientsOfDoctor.get(lekarz).add(pacjent);
        }
        return patientsOfDoctor;
    }

    public static Set<Doctor> getDoctorsWithNumberOfPatiens(List<Doctor> doctorList, int numberOfPatiens) {
        if (doctorList == null || doctorList.isEmpty()) {
            throw new IllegalArgumentException();
        }
        Set<Doctor> doctors = new HashSet<>();

        for (Doctor doctor : doctorList) {
            if (doctor.getNumberOfAppointments() == numberOfPatiens) {
                doctors.add(doctor);
            }
        }

        return doctors;
    }
}

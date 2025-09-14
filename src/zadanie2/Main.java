package zadanie2;

import java.util.*;

import static zadanie2.Methods.*;
import static zadanie2.DataLoader.*;

public class Main {
    public static void main(String[] args) throws Exception {

        String pathOfDoctors = "C:\\Users\\Filip\\IdeaProjects\\Test2\\lekarze.txt";
        String pathOfPatients = "C:\\Users\\Filip\\IdeaProjects\\Test2\\pacjenci.txt";
        String pathOfAppointment = "C:\\Users\\Filip\\IdeaProjects\\Test2\\wizyty.txt";

        List<Doctor> listOfDoctors = loadDoctors(pathOfDoctors);
        List<Patient> listOfPatients = loadPatients(pathOfPatients);
        List<Appointment> listOfAppointment = loadAppointment(pathOfAppointment, listOfDoctors, listOfPatients);

        //znajdź lekarza ktory miał najwięcej wizyt
        System.out.println("Doctor with the biggest number of appointments: ");
        var doctorWithTheBiggestNumberOfAppointments = getDoctorWithMaxAppointments(listOfDoctors);
        System.out.println(doctorWithTheBiggestNumberOfAppointments);

        System.out.println();

        //znajdź pacjenta który miał najwięcej wizyt
        System.out.println("Patient with the biggest number of appointments: ");
        Patient patientWithTheBiggestNumberOfAppointments = getPatientWithMaxAppointments(listOfPatients);
        System.out.println(patientWithTheBiggestNumberOfAppointments);

        System.out.println();

        //która specalizacja cieszy się największym powodzeniem?
        System.out.println("The most popular specialization: ");
        String mostPopularSpecialization = getTheMostPopularSpecialization(listOfDoctors);
        System.out.println(mostPopularSpecialization);

        System.out.println();

        //którego roku było najwięcej wizyt?
        System.out.println("Year with the biggest number of appointments: ");
        int yearWithTheBiggestNumberOfAppointments = getYearWithTheBiggestNumberOfAppointments(listOfAppointment);
        System.out.println(yearWithTheBiggestNumberOfAppointments);

        System.out.println();

        //wypisz top 5 najstarszych lekarzy
        System.out.println("The oldest doctors: ");
        var oldestDoctors = getTheOldestDoctors(listOfDoctors, 5);
        for (Doctor doctor : oldestDoctors) {
            System.out.println(doctor);
        }

        System.out.println();

        //wypisz top 5 lekarzy co mieli najwiecej wizyt
        System.out.println("Doctors with the biggest number of appointments: ");
        var topDoctors = getDoctorsWithMaxAppointments(listOfDoctors, 5);
        for (Doctor doctor : topDoctors) {
            System.out.println(doctor);
        }

        System.out.println();

        //zwroc pacientow ktorzy byli u minumum 5ciu roznych lekarzy
        System.out.println("Patiens with min. five doctors: ");
        var patientsWith5Doctors = getPatientsWithNumberOfDoctors(listOfAppointment, 5);
        for (Patient p : patientsWith5Doctors) {
            System.out.println(p);
        }

        System.out.println();

        //zwroc lekarzy ktorzy przyjeli tylko jednego pacjenta
        System.out.println("Doctors with one patients: ");
        var doctorsWithOnePatients = getDoctorsWithNumberOfPatiens(listOfDoctors, 1);
        for (Doctor doctor : doctorsWithOnePatients) {
            System.out.println(doctor);
        }
    }
}

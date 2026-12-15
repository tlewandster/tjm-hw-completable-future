package com.github.tlewandster;

import java.util.concurrent.CompletableFuture;

public class Reception {
    public static void main(String[] args) {
        fetchDataSequentially();
        fetchDataAsync();
    }

    static void fetchDataSequentially() {
        System.out.println("Fetch data sequentially");
        long start = System.nanoTime();
        Patient patient = PatientRegistration.ask(1);
        Doctor doctor = DoctorsSchedule.ask(1);
        long duration = millisSince(start);
        System.out.println(patient.name() + " - " + patient.phone());
        System.out.println(doctor.name() + " - " + doctor.specialization());
        System.out.println("took: " + duration + " ms");
        System.out.println();
    }

    static void fetchDataAsync() {
        System.out.println("Fetch data asynchronously");
        long start = System.nanoTime();
        CompletableFuture<Patient> futurePatient = CompletableFuture.supplyAsync(() -> PatientRegistration.ask(2));
        CompletableFuture<Doctor> futureDoctor = CompletableFuture.supplyAsync(() -> DoctorsSchedule.ask(2));
        Patient patient = futurePatient.join();
        Doctor doctor = futureDoctor.join();
        long duration = millisSince(start);
        System.out.println(patient.name() + " - " + patient.phone());
        System.out.println(doctor.name() + " - " + doctor.specialization());
        System.out.println("took: " + duration + " ms");
        System.out.println();
    }

    static long millisSince(long startNanos) {
        return (System.nanoTime() - startNanos) / 1_000_000;
    }
}

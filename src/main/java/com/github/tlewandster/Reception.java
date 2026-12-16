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
        System.out.println(summaryLine(patient, doctor));
        long duration = millisSince(start);
        System.out.println("took: " + duration + " ms");
        System.out.println();
    }

    static void fetchDataAsync() {
        System.out.println("Fetch data asynchronously");
        long start = System.nanoTime();
        CompletableFuture<Patient> futurePatient = CompletableFuture.supplyAsync(() -> PatientRegistration.ask(2));
        CompletableFuture<Doctor> futureDoctor = CompletableFuture.supplyAsync(() -> DoctorsSchedule.ask(2));
        System.out.println(futurePatient.thenCombine(futureDoctor,Reception::summaryLine).join());
        long duration = millisSince(start);
        System.out.println("took: " + duration + " ms");
        System.out.println();
    }

    static String summaryLine(Patient patient, Doctor doctor) {
        return patient.name() + " - " + patient.phone() + " -> " + doctor.name() + " - " + doctor.specialization();
    }

    static long millisSince(long startNanos) {
        return (System.nanoTime() - startNanos) / 1_000_000;
    }
}

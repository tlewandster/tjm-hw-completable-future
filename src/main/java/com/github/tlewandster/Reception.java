package com.github.tlewandster;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Reception {

    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(4);
        try {
            fetchDataSequentially(1);
            fetchDataSequentially(2);
            fetchDataAsync(3, pool);
            fetchDataAsync(4, pool);
        } finally {
            pool.shutdown();
        }
    }

    static void fetchDataSequentially(int id) {
        System.out.println("Fetch data sequentially");
        long start = System.nanoTime();
        Patient patient = PatientRegistration.ask(id);
        Doctor doctor;
        try {
            doctor = DoctorsSchedule.ask(id);
        } catch (IllegalStateException e) {
            doctor = Doctor.unavailable(id);
        }
        System.out.println(summaryLine(patient, doctor));
        long duration = millisSince(start);
        System.out.println("took: " + duration + " ms");
        System.out.println();
    }

    static void fetchDataAsync(int id, ExecutorService pool) {
        System.out.println("Fetch data asynchronously");
        long start = System.nanoTime();
        CompletableFuture<Patient> futurePatient = CompletableFuture.supplyAsync(() -> PatientRegistration.ask(id), pool);
        CompletableFuture<Doctor> futureDoctor = CompletableFuture.supplyAsync(() -> DoctorsSchedule.ask(id), pool).exceptionally(ex -> Doctor.unavailable(id));
        System.out.println(futurePatient.thenCombine(futureDoctor, Reception::summaryLine).join());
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

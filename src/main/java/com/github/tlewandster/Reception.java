package com.github.tlewandster;

public class Reception {
    public static void main(String[] args) {
        fetchDataSequentially();
    }

    static void fetchDataSequentially(){
        System.out.println("Fetch data sequentially");
        long start = System.nanoTime();
        Patient patient = PatientRegistration.ask(1);
        Doctor doctor = DoctorsSchedule.ask(1);
        long duration = millisSince(start);
        System.out.println(patient.name() + " - " + patient.phone());
        System.out.println(doctor.name() + " - " + doctor.specialization());
        System.out.println("took: " + duration + " ms");
    }

    static long millisSince(long startNanos) {
        return (System.nanoTime() - startNanos) / 1_000_000;
    }
}

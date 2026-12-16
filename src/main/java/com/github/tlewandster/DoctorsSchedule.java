package com.github.tlewandster;

import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class DoctorsSchedule {

    private static final Map<Integer, Doctor> DOCTORS = Map.of(
            1, new Doctor(1, "Szczepan Szczepionka", "pediatrician"),
            2, new Doctor(2, "Katarzyna Kichalska", "allergist"),
            3, new Doctor(3, "Leokadia Lewatywa", "proctologist"),
            4, new Doctor(4, "Dariusz Bąk", "gastroenterologist")
    );
    private static final AtomicInteger FAILURE_COUNTER = new AtomicInteger();

    static Doctor ask(int id) {
        System.out.println("  asking doctor with id " + id + " on thread "
                + Thread.currentThread().getName());
        pause(200);
        if (FAILURE_COUNTER.addAndGet(1) % 2 == 0) {
            throw new IllegalStateException("System Failure");
        }
        return DOCTORS.get(id);
    }

    private static void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("interrupted while waiting", e);
        }
    }
}

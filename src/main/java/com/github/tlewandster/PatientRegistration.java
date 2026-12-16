package com.github.tlewandster;

import java.util.Map;

public class PatientRegistration {
    private static final Map<Integer, Patient> PATIENTS = Map.of(
            1, new Patient(1, "Piotr Kowalski", "111 222 333"),
            2, new Patient(2, "Katarzyna Niedomagała", "444 555 666"),
            3, new Patient(3, "Mściwój Bogoboli", "777 888 999"),
            4, new Patient(4, "Lucyna Pecyna", "111 444 777")
    );

    static Patient ask(int id){
         System.out.println("  asking patient with id " + id + " on thread "
                 + Thread.currentThread().getName());
         pause(200);
         return PATIENTS.get(id);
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

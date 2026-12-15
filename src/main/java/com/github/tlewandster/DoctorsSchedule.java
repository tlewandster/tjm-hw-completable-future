package com.github.tlewandster;

import java.util.Map;

public class DoctorsSchedule {
    static final Map<Integer, Doctor> doctors = Map.of(
            1, new Doctor(1, "Szczepan Szczepionka", "pediatrician"),
            2, new Doctor(2, "Katarzyna Kichalska", "allergist"),
            3, new Doctor(3, "Leokadia Lewatywa", "proctologist")
    );

    static Doctor ask(int id){
         System.out.println("  asking doctor with id " + id + " on thread "
                 + Thread.currentThread().getName());
         pause(200);
         return doctors.get(id);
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

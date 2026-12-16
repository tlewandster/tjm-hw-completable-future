package com.github.tlewandster;

public record Doctor(int id, String name, String specialization) {

    static Doctor unavailable(int id){
        return new Doctor(id, "System failure", "Data not available");
    }
}

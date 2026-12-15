
package com.example.healthmate;

public class HealthRecord {

    private int id;
    private String heartRate;
    private String bloodPressure;
    private String weight;
    private String date;

    public HealthRecord(int id, String heartRate,
                        String bloodPressure,
                        String weight, String date) {

        this.id = id;
        this.heartRate = heartRate;
        this.bloodPressure = bloodPressure;
        this.weight = weight;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public String getHeartRate() {
        return heartRate;
    }

    public String getBloodPressure() {
        return bloodPressure;
    }

    public String getWeight() {
        return weight;
    }

    public String getDate() {
        return date;
    }
}

package com.example.se_512_assignment;

public class CityModel {
    int image;
    String cityName;
    String cityDescription;

    public void setCityDescription(String cityDescription) {
        this.cityDescription = cityDescription;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public void setImage(int image) {
        this.image = image;
    }

    // 1. Constructor:
    public CityModel(int image, String cityName, String cityDescription) {
        this.image = image;
        this.cityName = cityName;
        this.cityDescription = cityDescription;
    }

    // 2. Getters:
    public int getImage() {
        return image;
    }

    public String getCityName() {
        return cityName;
    }

    public String getCityDescription() {
        return cityDescription;
    }
}

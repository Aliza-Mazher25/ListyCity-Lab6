package com.example.listycity;

import java.util.Objects;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {

    /**
     * The name of the city.
     */
    private String city;

    /**
     * The name of the province.
     */
    private String province;

    /**
     * This is a constructor for City.
     *
     * @param city     the name of the city
     * @param province the name of the province
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * This returns the name of the city.
     *
     * @return the city name
     */
    public String getCityName() {
        return this.city;
    }

    /**
     * This returns the name of the province.
     *
     * @return the province name
     */
    public String getProvinceName() {
        return this.province;
    }

    /**
     * Compares this city with another city by their city names.
     *
     * @param other the other City to compare to
     * @return a negative integer, zero, or a positive integer as this city's
     *         name is less than, equal to, or greater than the specified city's name
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Two cities are equal if they have the same city and province names.
     *
     * @param o the other object to compare to
     * @return true if the cities are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof City)) return false;
        City city1 = (City) o;
        return Objects.equals(city, city1.city)
                && Objects.equals(province, city1.province);
    }

    /**
     * Returns a hash code for this city, based on its city and province.
     *
     * @return the hash code
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
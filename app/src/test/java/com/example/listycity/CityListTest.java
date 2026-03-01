package com.example.listycity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CityListTest {

    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    @Test
    void testAdd() {
        CityList cityList = mockCityList();

        assertEquals(1, cityList.getCities().size());

        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);

        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException() {
        CityList cityList = mockCityList();

        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);

        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    void testGetCities() {
        CityList cityList = mockCityList();

        // First city should be Edmonton (only one city)
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));

        // Add a city that should come before Edmonton alphabetically
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);

        // Now in sorted order: Charlottetown, then Edmonton
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    @Test
    void testHasCity() {
        CityList cityList = mockCityList();
        City city = mockCity(); // Edmonton from helper

        // list already has the mock city
        assertTrue(cityList.hasCity(city));

        City other = new City("Regina", "Saskatchewan");
        assertFalse(cityList.hasCity(other));
    }

    @Test
    void testDelete() {
        CityList cityList = mockCityList();
        City city = mockCity();

        // make sure city is there first
        assertTrue(cityList.hasCity(city));
        int initialCount = cityList.countCities();

        cityList.delete(city);

        // now it should be gone and count decreased by 1
        assertFalse(cityList.hasCity(city));
        assertEquals(initialCount - 1, cityList.countCities());
    }

    @Test
    void testDeleteException() {
        CityList cityList = mockCityList();
        City city = new City("Regina", "Saskatchewan");

        // Regina is not in the mock list, so delete should throw
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.delete(city);
        });
    }

    @Test
    void testCountCities() {
        CityList cityList = mockCityList(); // starts with 1

        assertEquals(1, cityList.countCities());

        cityList.add(new City("Regina", "Saskatchewan"));
        cityList.add(new City("Calgary", "Alberta"));

        assertEquals(3, cityList.countCities());
    }
}
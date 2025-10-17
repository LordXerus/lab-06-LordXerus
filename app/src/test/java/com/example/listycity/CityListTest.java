package com.example.listycity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

/**
 * Test class for CityList
 * tests add, get, delete, has, count,
 */
class CityListTest {
    /**
     * Returns a CityList containing one city
     * @return
     */
    private CityList mockCityList() {
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    /**
     * Returns one example city
     * @return Example city
     */
    private City mockCity() {
        return new City("Edmonton", "Alberta");
    }

    /**
     * Returns a list of example cities
     * @return Example cities
     */
    private City[] mockCities() {
        return new City[]{
                // Alberta
                new City("Calgary", "Alberta"),
                new City("Edmonton", "Alberta"), // capital
                // British Columbia
                new City("Vancouver", "British Columbia"),
                new City("Victoria", "British Columbia"), // capital
                // Manitoba
                new City("Winnipeg", "Manitoba"), // capital
                new City("Brandon", "Manitoba"),
                // New Brunswick
                new City("Fredericton", "New Brunswick"), // capital
                new City("Moncton", "New Brunswick"),
                new City("Saint John", "New Brunswick"),
                // Newfoundland and Labrador
                new City("St. John's", "Newfoundland and Labrador"), // capital
                new City("Corner Brook", "Newfoundland and Labrador"),
                // Nova Scotia
                new City("Halifax", "Nova Scotia"), // capital
                new City("Sydney", "Nova Scotia"),
                // Ontario
                new City("Toronto", "Ontario"), // capital
                new City("Ottawa", "Ontario"),
                new City("Mississauga", "Ontario"),
                // Prince Edward Island
                new City("Charlottetown", "Prince Edward Island"), // capital
                new City("Summerside", "Prince Edward Island"),
                // Quebec
                new City("Quebec City", "Quebec"), // capital
                new City("Montreal", "Quebec"),
                // Saskatchewan
                new City("Regina", "Saskatchewan"), // capital
                new City("Saskatoon", "Saskatchewan"),
                // Northwest Territories
                new City("Yellowknife", "Northwest Territories"), // capital
                new City("Inuvik", "Northwest Territories"),
                // Nunavut
                new City("Iqaluit", "Nunavut"), // capital
                new City("Rankin Inlet", "Nunavut"),
                // Yukon
                new City("Whitehorse", "Yukon"), // capital
                new City("Dawson City", "Yukon")
        };
    }

    /**
     * Tests that adding increases the length
     */
    @Test
    void testAdd() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    /**
     * Tests that adding identical cities throws an exception
     */
    @Test
    void testAddSame() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        assertThrows(IllegalArgumentException.class, () -> cityList.add(mockCity()));
    }

    /**
     * Tests whether contains detects items added and removed
     */
    @Test
    void testContains() {
        CityList cityList = new CityList();
        assertFalse(cityList.contains(mockCity()));
        cityList.add(mockCity());
        assertTrue(cityList.contains(mockCity()));
        cityList.delete(mockCity());
        assertFalse(cityList.contains(mockCity()));
    }

    /**
     * Tests that deleting decreases the length
     */
    @Test
    void testDelete() {
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        cityList.delete(mockCity());
        assertEquals(0, cityList.getCities().size());
        assertFalse(cityList.getCities().contains(mockCity()));
    }

    /**
     * Adds mockCities to a CityList and test if they're sorted in ascending order
     */
    @Test
    void testGetSorted() {
        CityList cityList = new CityList();

        for(City c : mockCities()) {
            cityList.add(c);
        }

        City first = null;
        City second = null;

        for(City c : cityList.getCities()) {
            if(first == null) {
                first = c;
                continue;
            }
            if(second == null) {
                second = c;
                continue;
            }
            assertTrue(second.compareTo(first) > 0);
            first = second;
            second = c;
        }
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
        // This line checks if the first city in the cityList (retrieved by cityList.getCities().get(0))
        // is the same as the city returned by mockCity()
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        // This pushes down the original city
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        // Now the original city should be at position 1
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));
    }

    /**
     * Tests that adding increases the length
     */
    @Test
    void testCount() {
        CityList cityList = new CityList();
        assertEquals(0, cityList.getCities().size());
        int i = 0;
        for(City c : mockCities()) {
            cityList.add(c);
            i++;
            assertEquals(i, cityList.countCities());

        }
    }


}
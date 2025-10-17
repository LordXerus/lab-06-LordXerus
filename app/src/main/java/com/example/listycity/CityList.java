package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CityList {
    private final List<City> cities = new ArrayList<>();

    /**
     * This as a city to the list if the city does not exist
     * @param city This is a candidate city to add
     */
    public void add(City city) {
        if(contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * Returns a *Sorted* cities.
     * @return Sorted list of cities
     */
    public List<City> getCities() {
        List<City> list = cities;
        Collections.sort(list);
        return list;
    }

    /**
     * Returns whether this CityList contains a City equal to the given City.
     * @param city a city
     * @return `true` if the CityList contains the City. `false` otherwise.
     */
    public boolean contains(City city) {
        return cities.contains(city);
    }

    /**
     * Deletes a City with the same name and province from the CityList.
     * @param city a city
     */
    public void delete(City city) {
        if(!contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }

    /**
     * Counts the number of cities in the current CityList
     * @return size of CityList
     */
    public int countCities() {
        return cities.size();
    }


}

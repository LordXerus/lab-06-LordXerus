package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {

    /** Name of the city */
    private final String name;

    /** Name of the province */
    private final String provinceName;

    /**
     * Constructor for the city
     * @param name City name
     * @param provinceName Province name
     */
    City(String name, String provinceName){
        this.name = name;
        this.provinceName = provinceName;
    }

    /**
     * Getter for name
     * @return Name of city
     */
    String getName(){
        return this.name;
    }

    /**
     * Getter for provinceName
     * @return Name of Province that contains the City
     */
    String getProvinceName(){
        return this.provinceName;
    }

    /**
     * Compares Cities.
     * Cities are compared by city name, then by province name if city name is equal.
     * @param city
     * @return
     */
    @Override
    public int compareTo(City city) {
        int cityCompare = name.compareTo(city.name);

        if(cityCompare != 0) {
            return cityCompare;
        }
        return provinceName.compareTo(city.provinceName);
    }

    /**
     * Calculates hashCode for City
     * @return hashcode
     */
    @Override
    public int hashCode() {
        return 31 * name.hashCode() + provinceName.hashCode();
    }

    /**
     * Tests whether this city is equal to another one
     * Two Cities are considered equal if the name and provinceName are equal
     * @param obj Another city
     * @return true when the cities are equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if(!(obj instanceof City)) return false;
        return
                name.equals(((City) obj).name) &&
                provinceName.equals(((City) obj).provinceName);
    }


}



package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable<City> {
    /**
     * The name of the city.
     */
    private String city;

    /** The name of the province the city belongs to. */
    private String province;

    /**
     * Constructs a new City object with the given city name and province.
     * @param city The name of the city.
     * @param province The name of the province.
     */
    public City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the name of the city
     * @return The city name as a String.
     */
    public String getCityName(){
        return this.city;
    }

    /**
     * Returns the name of the province.
     * @return The province name as a String.
     */
    public String getProvinceName(){
        return this.province;
    }

    /**
     * Compares this city to another city by name.
     * @param o The object to compare to.
     * @return A negative integer, zero, or positive integer based on alphabetical order.
     */
    @Override
    public int compareTo(City o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName());
    }

    /**
     * Checks if this city is equal to another object based on city name.
     * @param obj The object to compare to.
     * @return True if the cities have the same name, false otherwise.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        City other = (City) obj;
        return this.city.equals(other.getCityName());
    }
}

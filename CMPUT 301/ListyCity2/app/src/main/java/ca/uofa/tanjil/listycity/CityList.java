package ca.uofa.tanjil.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class CityList {

    private final List<City> cities = new ArrayList<>();


    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException("City already exists in list");
        }
        cities.add(city);
    }


    public List<City> getCities() {
        List<City> copy = new ArrayList<>(cities);
        Collections.sort(copy);
        return copy;
    }


    public boolean hasCity(City city) {
        return cities.contains(city);
    }


    public void delete(City city) {
        boolean removed = cities.remove(city);
        if (!removed) {
            throw new IllegalArgumentException("City not found in list");
        }
    }


    public int countCities() {
        return cities.size();
    }
}

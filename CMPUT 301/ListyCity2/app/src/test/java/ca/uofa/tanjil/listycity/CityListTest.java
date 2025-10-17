package ca.uofa.tanjil.listycity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CityListTest {

    private CityList fresh() {
        return new CityList();
    }

    private City edm() { return new City("Edmonton", "Alberta"); }
    private City reg() { return new City("Regina", "Saskatchewan"); }
    private City yk()  { return new City("Yellowknife", "Northwest Territories"); }

    @Test
    void testHasCity_true_false() {
        CityList list = fresh();
        list.add(edm());
        assertTrue(list.hasCity(edm()));
        assertFalse(list.hasCity(reg()));
    }

    @Test
    void testDelete_removes_when_present() {
        CityList list = fresh();
        list.add(yk());
        assertTrue(list.hasCity(yk()));
        list.delete(yk());
        assertFalse(list.hasCity(yk()));
        assertEquals(0, list.countCities());
    }

    @Test
    void testDelete_throws_when_absent() {
        CityList list = fresh();
        assertThrows(IllegalArgumentException.class, () -> list.delete(reg()));
    }

    @Test
    void testCountCities() {
        CityList list = fresh();
        assertEquals(0, list.countCities());
        list.add(edm());
        list.add(reg());
        assertEquals(2, list.countCities());
    }

    @Test
    void testGetCities_sorted_copy() {
        CityList list = fresh();
        list.add(reg());
        list.add(edm());
        assertEquals("Edmonton", list.getCities().get(0).getCityName());
        assertEquals("Regina", list.getCities().get(1).getCityName());
    }

    @Test
    void testAdd_throws_on_duplicate_value() {
        CityList list = fresh();
        list.add(edm());
        assertThrows(IllegalArgumentException.class, () -> list.add(new City("Edmonton", "Alberta")));
    }
}

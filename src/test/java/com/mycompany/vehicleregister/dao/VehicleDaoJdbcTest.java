package com.mycompany.vehicleregister.dao;

import com.mycompany.vehicleregister.model.Car;
import com.mycompany.vehicleregister.model.Motorbike;
import com.mycompany.vehicleregister.model.Vehicle;
import java.sql.SQLException;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import static org.junit.jupiter.api.Assertions.*;

@EnabledIfEnvironmentVariable(named = "VEHICLE_TEST_DB_SERVER", matches = ".+")
class VehicleDaoJdbcTest {
    private VehicleDaoJdbc dao;

    @BeforeEach
    void setUp() throws SQLException {
        dao = new VehicleDaoJdbc(System.getenv("VEHICLE_TEST_DB_SERVER"),
                System.getenv().getOrDefault("VEHICLE_TEST_DB_USER", "root"),
                System.getenv().getOrDefault("VEHICLE_TEST_DB_PASSWORD", ""));
        dao.deleteAll();
    }

    @Test
    void savesFindsListsAndDeletesBothVehicleTypes() throws SQLException {
        dao.add(new Car("Ford", "Focus", "CAR", "ABC123", 5));
        dao.add(new Motorbike("Honda", "CB", "MOTORBIKE", "XYZ987", 4));

        VehicleDaoJdbc reopened = new VehicleDaoJdbc(System.getenv("VEHICLE_TEST_DB_SERVER"),
                System.getenv().getOrDefault("VEHICLE_TEST_DB_USER", "root"),
                System.getenv().getOrDefault("VEHICLE_TEST_DB_PASSWORD", ""));
        Vehicle car = reopened.findByLicenseplate("abc123").orElseThrow();
        Vehicle motorbike = reopened.findByLicenseplate("XYZ987").orElseThrow();
        assertEquals(5, ((Car) car).getNumberSeats());
        assertEquals("Ford", car.getBrand());
        assertEquals(4, ((Motorbike) motorbike).getMotorCylinders());
        assertEquals("CB", motorbike.getModel());
        List<Vehicle> cars = dao.findByType("CAR");
        assertEquals(1, cars.size());
        assertEquals("ABC123", cars.get(0).getLicenseplate());
        assertEquals(1, dao.findByType("MOTORBIKE").size());
        assertTrue(dao.findByLicenseplate("MISSING").isEmpty());
        assertTrue(dao.delete("abc123"));
        assertFalse(dao.delete("abc123"));
        assertTrue(dao.findByLicenseplate("ABC123").isEmpty());
        dao.deleteAll();
        assertTrue(dao.findByType("MOTORBIKE").isEmpty());
    }

    @Test
    void rejectsDuplicateLicenseplatesWithoutChangingTheOriginal() throws SQLException {
        dao.add(new Car("Ford", "Focus", "CAR", "ABC123", 5));
        assertThrows(SQLException.class,
                () -> dao.add(new Motorbike("Honda", "CB", "MOTORBIKE", "abc123", 4)));
        assertEquals("Ford", dao.findByLicenseplate("ABC123").orElseThrow().getBrand());
    }
}

package ro.ulbs.parkinglot.ejb;

import de.hilling.junit.cdi.CdiTestJunitExtension;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.List;

@ExtendWith(CdiTestJunitExtension.class)
class CarsBeanTest {

    @Inject
    UsersBean usersBean;

    @Inject
    CarsBean carsBean;

    @Test
    void createCar() {
        usersBean.createUser("owner1", "owner1@test.com", "pass123", List.of("READ_CARS"));
        Long ownerId = usersBean.findAllUsers().get(0).getId();

        carsBean.createCar("SB01ABC", "Spot 1", ownerId);

        Assertions.assertEquals(1, carsBean.findAllCars().size());
        Assertions.assertEquals(1, carsBean.countCars());
    }
}
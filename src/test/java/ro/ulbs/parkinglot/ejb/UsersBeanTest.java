package ro.ulbs.parkinglot.ejb;

import de.hilling.junit.cdi.CdiTestJunitExtension;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.List;

@ExtendWith(CdiTestJunitExtension.class)
class UsersBeanTest {

    @Inject
    UsersBean usersBean;

    @Test
    void createUser() {
        int initialCount = usersBean.findAllUsers().size();
        usersBean.createUser("john", "john@test.com", "parola123", List.of("READ_CARS"));
        Assertions.assertEquals(initialCount + 1, usersBean.findAllUsers().size());
    }
}

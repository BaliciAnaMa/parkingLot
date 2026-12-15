package ro.ulbs.parkinglot.ejb;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PasswordBeanTest {

    @Test
    void convertToSha256() {
        PasswordBean passwordBean = new PasswordBean();
        String hash = passwordBean.convertToSha256("admin");
        assertEquals("8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918", hash);
    }
}

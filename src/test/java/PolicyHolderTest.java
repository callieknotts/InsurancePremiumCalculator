import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PolicyHolderTest {

    @Test
    void noArg() {
        PolicyHolder object = new PolicyHolder();
        assertNotNull(object);
    }

    @Test
    void Parameterized() {
        PolicyHolder object = new PolicyHolder("Callie Smith", "78 Briar Lane", 49221);
        assertAll("testing",
                () -> assertEquals("Callie Smith", object.getName()),
                () -> assertEquals("78 Briar Lane", object.getAddress()),
                () -> assertEquals(49221, object.getZipCode())
        );
    }

    @Test
    void setName() {
        PolicyHolder object = new PolicyHolder();
        object.setName("JJ Jones");
        assertEquals("JJ Jones", object.getName());
    }

    @Test
    void setAddress() {
        PolicyHolder object = new PolicyHolder();
        object.setAddress("1200 Mulberry Drive");
        assertEquals("1200 Mulberry Drive", object.getAddress());
    }

    @Test
    void setZipCode() {
        PolicyHolder object = new PolicyHolder();
        object.setZipCode(39094);
        assertEquals(39094, object.getZipCode());
    }

    @Test
    void constantYear() {
        PolicyHolder object = new PolicyHolder();
        assertEquals(2025, object.YEAR);
    }

    @Test
    void addAutoInsurance() {
        PolicyHolder object = new PolicyHolder();
        object.addAutoInsurance("Nov 12, 2024", "1 year", "3C8FY68B72T322831", 123, "Honda", "Civic", 2000);
        assertNotNull(object.getAutoInsurance());
    }

    @Test
    void addHomeownersInsurance() {
        PolicyHolder object = new PolicyHolder();
        object.addHomeownersInsurance("May 12, 2000", "1 year", 1500, 2000, true);
        assertNotNull(object.getHomeownersInsurance());
    }

    @Test
    void addLifeInsurance() {
        PolicyHolder object = new PolicyHolder();
        object.addLifeInsurance("Nov 12, 2024", "1 year", "123-456", 1234, 34, "100000");
        assertNotNull(object.getLifeInsurance());
    }

}
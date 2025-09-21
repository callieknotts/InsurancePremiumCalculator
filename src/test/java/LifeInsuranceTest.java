import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LifeInsuranceTest {

    @Test
    void noArg() {
        LifeInsurance object = new LifeInsurance();
        assertNotNull(object);
    }

    @Test
    void Parameterized() {
        LifeInsurance object = new LifeInsurance("23-99", "123-45-6789", 29424, 48, "$250,000");
        assertAll("testing",
                () -> assertEquals("23-99", object.getPolicyNumber()),
                () -> assertEquals("123-45-6789", object.getSSNumber()),
                () -> assertEquals(29424, object.getLicenseNumber()),
                () -> assertEquals(48, object.getAge()),
                () -> assertEquals("$250,000", object.getCoverageAmt())
                );
    }

    @Test
    void setPolicyNumber() {
        LifeInsurance object = new LifeInsurance();
        object.setPolicyNumber("53-32");
        assertEquals("53-32", object.getPolicyNumber());
    }

    @Test
    void setSSNumber() {
        LifeInsurance object = new LifeInsurance();
        object.setSSNumber("432-23-6942");
        assertEquals("432-23-6942", object.getSSNumber());
    }

    @Test
    void setLicenseNumber() {
        LifeInsurance object = new LifeInsurance();
        object.setLicenseNumber(6324);
        assertEquals(6324, object.getLicenseNumber());
    }

    @Test
    void setAge() {
        LifeInsurance object = new LifeInsurance();
        object.setAge(73);
        assertEquals(73, object.getAge());
    }

    @Test
    void setCoverageAmt() {
        LifeInsurance object = new LifeInsurance();
        object.setCoverageAmt("$493,000");
        assertEquals("$493,000", object.getCoverageAmt());
    }
}
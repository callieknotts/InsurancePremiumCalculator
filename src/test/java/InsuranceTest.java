import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InsuranceTest {

    @Test
    void setStartDate() {
        AutoInsurance object = new AutoInsurance();
        object.setStartDate("May 7");
        assertEquals("May 7", object.getStartDate());
    }

    @Test
    void setTerm() {
        AutoInsurance object = new AutoInsurance();
        object.setTerm("5 years");
        assertEquals("5 years", object.getTerm());
    }

    @Test
    void generatePolicyNumber() {
        PolicyHolder object = new PolicyHolder("Lonnie Del", "123 Drive", 12345);
        AutoInsurance objectAuto = new AutoInsurance();
        objectAuto.generatePolicyNumber(object.name);
        assertNotNull(objectAuto);
    }
}
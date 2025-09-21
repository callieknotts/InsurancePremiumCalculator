import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
//requires 6 tests

class HomeownersInsuranceTest {

    @Test
    void noArg() {
        HomeownersInsurance object = new HomeownersInsurance();
        assertNotNull(object);
    }

    @Test
    void Parameterized() {
        HomeownersInsurance object = new HomeownersInsurance("93-77", 2000, 1987, true);
        assertAll("testing",
                () -> assertEquals("93-77", object.getPolicyNumber()),
                () -> assertEquals(2000, object.getSqFootage()),
                () -> assertEquals(1987, object.getYearBuilt()),
                () -> assertTrue(object.getPool())
                );
    }

    @Test
    void setPolicyNumber() {
        HomeownersInsurance object = new HomeownersInsurance();
        object.setPolicyNumber("55-32");
        assertEquals("55-32", object.getPolicyNumber());
    }

    @Test
    void setSqFootage() {
        HomeownersInsurance object = new HomeownersInsurance();
        object.setSqFootage(3050);
        assertEquals(3050, object.getSqFootage());
    }

    @Test
    void setYearBuilt() {
        HomeownersInsurance object = new HomeownersInsurance();
        object.setYearBuilt(2001);
        assertEquals(2001, object.getYearBuilt());
    }

    @Test
    void setPool() {
        HomeownersInsurance object = new HomeownersInsurance();
        object.setPool(false);
        assertFalse(object.getPool());
    }
}
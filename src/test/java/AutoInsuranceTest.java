import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AutoInsuranceTest {

    @Test
    void noArg() {
        AutoInsurance object = new AutoInsurance();
        assertNotNull(object);
    }

    @Test
    void Parameterized() {
        AutoInsurance object = new AutoInsurance("87-33", "K832J93", 12345678, "Chevrolet", "Honda", 2005);
        assertAll("testing",
                () -> assertEquals("87-33", object.getPolicyNumber()),
                () -> assertEquals("K832J93", object.getVinNum()),
                () -> assertEquals(12345678, object.getLicenseNum()),
                () -> assertEquals("Chevrolet", object.getVehicleMake()),
                () -> assertEquals("Honda", object.getModel()),
                () -> assertEquals(2005, object.getVehicleYear())
        );
    }

    @Test
    void setPolicyNumber() {
        AutoInsurance object = new AutoInsurance();
        object.setPolicyNumber("208-84-9567");
        assertEquals("208-84-9567", object.getPolicyNumber());
    }

    @Test
    void setVinNum() {
        AutoInsurance object = new AutoInsurance();
        object.setVinNum("3C8FY68B72T322831");
        assertEquals("3C8FY68B72T322831", object.getVinNum());
    }

    @Test
    void setLicenseNum() {
        AutoInsurance object = new AutoInsurance();
        object.setLicenseNum(890401085);
        assertEquals(890401085, object.getLicenseNum());
    }

    @Test
    void setVehicleMake() {
        AutoInsurance object = new AutoInsurance();
        object.setVehicleMake("Acura");
        assertEquals("Acura", object.getVehicleMake());
    }

    @Test
    void setModel() {
        AutoInsurance object = new AutoInsurance();
        object.setModel("Civic");
        assertEquals("Civic", object.getModel());
    }

    @Test
    void setVehicleYear() {
        AutoInsurance object = new AutoInsurance();
        object.setVehicleYear(2012);
        assertEquals(2012, object.getVehicleYear());
    }

}
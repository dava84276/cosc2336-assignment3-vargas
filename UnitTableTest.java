package edu.epcc.cosc2336;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;

import edu.epcc.cosc2336.impl.UnitTableImpl;
import edu.epcc.cosc2336.model.Unit;
import edu.epcc.cosc2336.model.UnitStatus;

public class UnitTableTest {

    @Test
    public void testFindMissingUnit() {
        UnitTableImpl table = new UnitTableImpl();
        assertNull(table.find("AMB-9999"));
    }

    @Test
    public void testUpdateStatus() {
        UnitTableImpl table = new UnitTableImpl();
        Unit ambulance = new Unit("AMB-001", "AMBULANCE", UnitStatus.AVAILABLE, 10);
        table.insert("AMB-001", ambulance);
        table.updateStatus("AMB-001", UnitStatus.EN_ROUTE);
        assertEquals(UnitStatus.EN_ROUTE, table.find("AMB-001").getStatus());
    }

    @Test
    public void testRemoveUnit() {
        UnitTableImpl table = new UnitTableImpl();
        Unit ambulance = new Unit("AMB-002", "AMBULANCE", UnitStatus.AVAILABLE, 20);
        table.insert("AMB-002", ambulance);
        table.remove("AMB-002");
        assertNull(table.find("AMB-002"));
    }

    @Test 
    public void testHashCollisions() {
        UnitTableImpl table = new UnitTableImpl();
        Unit u1 = new Unit("AMB-Aa", "AMBULANCE", UnitStatus.AVAILABLE, 30);
        Unit u2 = new Unit("AMB-BB", "AMBULANCE", UnitStatus.AVAILABLE, 40);
        table.insert("AMB-Aa", u1);
        table.insert("AMB-BB", u2);
        assertEquals(u1, table.find("AMB-Aa"));
        assertEquals(u2, table.find("AMB-BB"));
    }

    @Test
    public void testUpdateAfterDeletion() {
        UnitTableImpl table = new UnitTableImpl();
        Unit u = new Unit("AMB-005", "AMBULANCE", UnitStatus.AVAILABLE, 50);
        table.insert("AMB-005", u);
        table.remove("AMB-005");
        table.updateStatus("AMB-005", UnitStatus.EN_ROUTE);
        assertNull(table.find("AMB-005"));
    }

    @Test 
    public void testResizeAndRehash() {
        UnitTableImpl table = new UnitTableImpl();
        for (int i = 0; i < 20; i++) {
            table.insert("AMB-" + i, new Unit("AMB-" + i, "AMBULANCE", UnitStatus.AVAILABLE, i));
        }
        for (int i = 0; i < 20; i++) {
            assertEquals(UnitStatus.AVAILABLE, table.find("AMB-" + i).getStatus());
        }
        assertEquals(20.0/32, table.loadFactor());

    }


    
}

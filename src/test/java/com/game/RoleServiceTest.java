package com.game;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class RoleServiceTest {
    @Test void rejectsBlankNameBeforeOpeningDatabase() {
        assertThrows(IllegalArgumentException.class, () ->
            new RoleService().save(null,"VALID","  ","战士","SR",null,""));
    }
    @Test void rejectsInvalidCodeBeforeOpeningDatabase() {
        assertThrows(IllegalArgumentException.class, () ->
            new RoleService().save(null,"bad-code","角色","战士","SR",null,""));
    }
    @Test void rejectsInvalidRarityBeforeOpeningDatabase() {
        assertThrows(IllegalArgumentException.class, () ->
            new RoleService().save(null,"VALID","角色","战士","X",null,""));
    }
}

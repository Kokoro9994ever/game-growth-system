package com.game;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class RoleServiceTest {
    @Test void rejectsOversizeSearchBeforeDatabase() {
        char[] chars=new char[121]; java.util.Arrays.fill(chars,'x');
        assertThrows(IllegalArgumentException.class, () -> new RoleService().search(new String(chars)));
    }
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

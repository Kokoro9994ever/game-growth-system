package com.game;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public final class RoleDao {
    public List<Map<String,Object>> search(String keyword) throws SQLException {
        return Db.query("SELECT r.*,t.name template_name FROM game_role r " +
            "LEFT JOIN growth_template t ON r.growth_template_id=t.id " +
            "WHERE r.name LIKE ? OR r.code LIKE ? ORDER BY r.id DESC",
            "%"+keyword+"%", "%"+keyword+"%");
    }
    public int save(Integer id,String code,String name,String profession,
            String rarity,Integer template,String description) throws SQLException {
        if(id!=null)return Db.update("UPDATE game_role SET code=?,name=?,profession=?,"+
            "rarity=?,growth_template_id=?,description=? WHERE id=?",
            code,name,profession,rarity,template,description,id);
        return Db.update("INSERT INTO game_role(code,name,profession,rarity,"+
            "growth_template_id,description) VALUES(?,?,?,?,?,?)",
            code,name,profession,rarity,template,description);
    }
}

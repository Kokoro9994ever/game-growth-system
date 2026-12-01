package com.game;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public final class RoleService {
    private final RoleDao dao;
    public RoleService(){this(new RoleDao());}
    RoleService(RoleDao dao){this.dao=dao;}
    public List<Map<String,Object>> search(String keyword) throws SQLException {
        String q=keyword==null?"":keyword.trim();
        if(q.length()>120)throw new IllegalArgumentException("搜索内容不能超过120个字符");
        return dao.search(q);
    }
    public void save(Integer id,String code,String name,String profession,
            String rarity,Integer template,String description) throws SQLException {
        if(name==null || name.trim().isEmpty() || name.trim().length()>80)
            throw new IllegalArgumentException("角色名称不能为空，且不能超过80个字符");
        if(code==null || !code.matches("[A-Z][A-Z0-9_]{0,31}"))
            throw new IllegalArgumentException("角色编码格式错误");
        if(profession==null || profession.trim().isEmpty() || profession.length()>40)
            throw new IllegalArgumentException("职业不能为空，且不能超过40个字符");
        if(!"R".equals(rarity) && !"SR".equals(rarity) && !"SSR".equals(rarity))
            throw new IllegalArgumentException("稀有度无效");
        if(description==null)description="";
        if(description.length()>500)throw new IllegalArgumentException("描述过长");
        if(id!=null && id<1)throw new IllegalArgumentException("编号必须为正整数");
        dao.save(id,code,name.trim(),profession.trim(),rarity,template,description);
    }
}

package me.ningpp.mmegp.plugins;

import org.junit.jupiter.api.Test;
import org.mybatis.generator.api.IntrospectedTable;

import java.util.Properties;

import static me.ningpp.mmegp.plugins.EntityQueryConditionGeneratePlugin.getEntityQueryType;
import static org.junit.jupiter.api.Assertions.assertEquals;

class EntityQueryConditionGeneratePluginTest extends BasePluginTest {

    @Test
    void getEntityQueryTypeTest() {
        IntrospectedTable table = buildTable("entity.SysUser");
        assertEquals("query.SysUserQueryDTO",
                getEntityQueryType(table, new Properties()).getFullyQualifiedName());
    }

    @Test
    void getEntityQueryType2Test() {
        IntrospectedTable table = buildTable("me.ningpp.mmegpexample.entity.SysUser");
        assertEquals("me.ningpp.mmegpexample.query.SysUserQueryDTO",
                getEntityQueryType(table, new Properties()).getFullyQualifiedName());
    }

}

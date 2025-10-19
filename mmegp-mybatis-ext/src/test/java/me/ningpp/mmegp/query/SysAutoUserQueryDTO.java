package me.ningpp.mmegp.query;

import me.ningpp.mmegp.dss.SysAutoUserDynamicSqlSupport;
import me.ningpp.mmegp.mybatis.dsql.AbstractEntityQueryDTO;
import me.ningpp.mmegp.mybatis.dsql.DynamicSqlUtil;
import me.ningpp.mmegp.mybatis.dsql.QueryDTO;
import org.mybatis.dynamic.sql.BasicColumn;
import org.mybatis.dynamic.sql.CriteriaGroup;
import org.mybatis.dynamic.sql.SortSpecification;
import org.mybatis.dynamic.sql.SqlCriterion;
import org.mybatis.dynamic.sql.delete.DeleteModel;
import org.mybatis.dynamic.sql.select.SelectModel;

import java.util.ArrayList;
import java.util.List;

public class SysAutoUserQueryDTO extends AbstractEntityQueryDTO<SysAutoUserQueryDTO> {
    private PropertyConditionDTO<Integer> id;

    private PropertyConditionDTO<String> firstName;

    private PropertyConditionDTO<String> lastName;

    private PropertyConditionDTO<Byte> deleted;

    private List<SysAutoUserQueryDTO> children;

    @Override
    public List<SysAutoUserQueryDTO> getChildren() {
        return children;
    }

    @Override
    public void setChildren(List<SysAutoUserQueryDTO> children) {
        this.children = children;
    }

    public static SysAutoUserQueryDTO null2Empty(SysAutoUserQueryDTO dto) {
        return dto == null ? new SysAutoUserQueryDTO() : dto;
    }

    @Override
    public CriteriaGroup buildCriteriaGroup() {
        List<SqlCriterion> criterions = new ArrayList<>();
        criterions.add(PropertyConditionDTO.toCriterion(SysAutoUserDynamicSqlSupport.id, id));
        criterions.add(PropertyConditionDTO.toCriterion(SysAutoUserDynamicSqlSupport.firstName, firstName));
        criterions.add(PropertyConditionDTO.toCriterion(SysAutoUserDynamicSqlSupport.lastName, lastName));
        criterions.add(PropertyConditionDTO.toCriterion(SysAutoUserDynamicSqlSupport.deleted, deleted));
        return DynamicSqlUtil.buildCriteriaGroup(criterions);
    }

    @Override
    public SelectModel toSelect(SortSpecification ... sortSpecs) {
        return toSelect(SysAutoUserDynamicSqlSupport.ALL_COLUMNS, sortSpecs);
    }

    @Override
    public SelectModel toSelect(BasicColumn[] columns, SortSpecification ... sortSpecs) {
        return conditions(QueryDTO.of(SysAutoUserDynamicSqlSupport.sysAutoUser).columns(columns).orderBy(sortSpecs)).toSelectModel();
    }

    @Override
    public DeleteModel toDelete() {
        return conditions(QueryDTO.of(SysAutoUserDynamicSqlSupport.sysAutoUser)).toDeleteModel();
    }

    public SysAutoUserQueryDTO id(PropertyConditionDTO<Integer> id) {
        this.id = id;
        return this;
    }

    public SysAutoUserQueryDTO firstName(PropertyConditionDTO<String> firstName) {
        this.firstName = firstName;
        return this;
    }

    public SysAutoUserQueryDTO lastName(PropertyConditionDTO<String> lastName) {
        this.lastName = lastName;
        return this;
    }

    public SysAutoUserQueryDTO deleted(PropertyConditionDTO<Byte> deleted) {
        this.deleted = deleted;
        return this;
    }

    public PropertyConditionDTO<Integer> getId() {
        return id;
    }

    public PropertyConditionDTO<String> getFirstName() {
        return firstName;
    }

    public PropertyConditionDTO<String> getLastName() {
        return lastName;
    }

    public PropertyConditionDTO<Byte> getDeleted() {
        return deleted;
    }
}
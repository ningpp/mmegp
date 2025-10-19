/*
 *    Copyright 2025 the original author or authors.
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 */
package me.ningpp.mmegp.demo.mapper;

import me.ningpp.mmegp.demo.entity3.SysCompany;
import me.ningpp.mmegp.demo.query.SysCompanyQueryDTO;
import org.mybatis.dynamic.sql.SortSpecification;

import java.util.Collection;
import java.util.List;

import static me.ningpp.mmegp.query.PropertyConditionDTO.in;

public interface SysCompanyMapperExt extends SysCompanyMapper {

    default List<SysCompany> handwritingSelectByIds(Collection<String> ids, SortSpecification... sortSpecs) {
        if (ids == null || ids.isEmpty()) {
            return List.of();
        }
        return selectByQuery(new SysCompanyQueryDTO().id(in(ids)), null, null, sortSpecs);
    }

    default int handwritingDeleteByIds(Collection<String> ids) {
        if (ids == null || ids.isEmpty()) {
            return 0;
        }
        return deleteByQuery(new SysCompanyQueryDTO().id(in(ids)));
    }

}

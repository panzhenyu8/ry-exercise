package com.ruoyi.department.mapper;

import java.util.List;
import com.ruoyi.department.domain.Department;

/**
 * 部门信息Mapper接口
 * 
 * @author panzhenyu
 * @date 2026-04-14
 */
public interface DepartmentMapper 
{
    /**
     * 查询部门信息
     * 
     * @param departmentId 部门信息主键
     * @return 部门信息
     */
    public Department selectDepartmentByDepartmentId(Long departmentId);

    /**
     * 查询部门信息列表
     * 
     * @param department 部门信息
     * @return 部门信息集合
     */
    public List<Department> selectDepartmentList(Department department);

    /**
     * 新增部门信息
     * 
     * @param department 部门信息
     * @return 结果
     */
    public int insertDepartment(Department department);

    /**
     * 修改部门信息
     * 
     * @param department 部门信息
     * @return 结果
     */
    public int updateDepartment(Department department);

    /**
     * 删除部门信息
     * 
     * @param departmentId 部门信息主键
     * @return 结果
     */
    public int deleteDepartmentByDepartmentId(Long departmentId);

    /**
     * 批量删除部门信息
     * 
     * @param departmentIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDepartmentByDepartmentIds(Long[] departmentIds);
}

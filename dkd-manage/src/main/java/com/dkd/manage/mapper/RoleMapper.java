package com.dkd.manage.mapper;

import java.util.List;
import com.dkd.manage.domain.Role;

/**
 * 员工角色Mapper接口
 * 
 * @author itwgz
 * @date 2024-07-18
 */
public interface RoleMapper 
{
    /**
     * 查询员工角色
     * 
     * @param roleId 员工角色主键
     * @return 员工角色
     */
    public Role selectRoleByRoleId(Long roleId);

    /**
     * 查询员工角色列表
     * 
     * @param role 员工角色
     * @return 员工角色集合
     */
    public List<Role> selectRoleList(Role role);

    /**
     * 新增员工角色
     * 
     * @param role 员工角色
     * @return 结果
     */
    public int insertRole(Role role);

    /**
     * 修改员工角色
     * 
     * @param role 员工角色
     * @return 结果
     */
    public int updateRole(Role role);

    /**
     * 删除员工角色
     * 
     * @param roleId 员工角色主键
     * @return 结果
     */
    public int deleteRoleByRoleId(Long roleId);

    /**
     * 批量删除员工角色
     * 
     * @param roleIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteRoleByRoleIds(Long[] roleIds);
}

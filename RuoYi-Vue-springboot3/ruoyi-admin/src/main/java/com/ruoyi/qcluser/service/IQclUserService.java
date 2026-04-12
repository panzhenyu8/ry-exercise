package com.ruoyi.qcluser.service;

import java.util.List;
import com.ruoyi.qcluser.domain.QclUser;

/**
 * 用户表管理Service接口
 * 
 * @author panzhenyu
 * @date 2026-04-12
 */
public interface IQclUserService 
{
    /**
     * 查询用户表管理
     * 
     * @param id 用户表管理主键
     * @return 用户表管理
     */
    public QclUser selectQclUserById(Long id);

    /**
     * 查询用户表管理列表
     * 
     * @param qclUser 用户表管理
     * @return 用户表管理集合
     */
    public List<QclUser> selectQclUserList(QclUser qclUser);

    /**
     * 新增用户表管理
     * 
     * @param qclUser 用户表管理
     * @return 结果
     */
    public int insertQclUser(QclUser qclUser);

    /**
     * 修改用户表管理
     * 
     * @param qclUser 用户表管理
     * @return 结果
     */
    public int updateQclUser(QclUser qclUser);

    /**
     * 批量删除用户表管理
     * 
     * @param ids 需要删除的用户表管理主键集合
     * @return 结果
     */
    public int deleteQclUserByIds(Long[] ids);

    /**
     * 删除用户表管理信息
     * 
     * @param id 用户表管理主键
     * @return 结果
     */
    public int deleteQclUserById(Long id);
}

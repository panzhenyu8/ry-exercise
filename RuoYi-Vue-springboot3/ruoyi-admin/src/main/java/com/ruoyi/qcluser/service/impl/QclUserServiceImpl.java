package com.ruoyi.qcluser.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.qcluser.mapper.QclUserMapper;
import com.ruoyi.qcluser.domain.QclUser;
import com.ruoyi.qcluser.service.IQclUserService;

/**
 * 用户表管理Service业务层处理
 * 
 * @author panzhenyu
 * @date 2026-04-12
 */
@Service
public class QclUserServiceImpl implements IQclUserService 
{
    @Autowired
    private QclUserMapper qclUserMapper;

    /**
     * 查询用户表管理
     * 
     * @param id 用户表管理主键
     * @return 用户表管理
     */
    @Override
    public QclUser selectQclUserById(Long id)
    {
        return qclUserMapper.selectQclUserById(id);
    }

    /**
     * 查询用户表管理列表
     * 
     * @param qclUser 用户表管理
     * @return 用户表管理
     */
    @Override
    public List<QclUser> selectQclUserList(QclUser qclUser)
    {
        return qclUserMapper.selectQclUserList(qclUser);
    }

    /**
     * 新增用户表管理
     * 
     * @param qclUser 用户表管理
     * @return 结果
     */
    @Override
    public int insertQclUser(QclUser qclUser)
    {
        return qclUserMapper.insertQclUser(qclUser);
    }

    /**
     * 修改用户表管理
     * 
     * @param qclUser 用户表管理
     * @return 结果
     */
    @Override
    public int updateQclUser(QclUser qclUser)
    {
        return qclUserMapper.updateQclUser(qclUser);
    }

    /**
     * 批量删除用户表管理
     * 
     * @param ids 需要删除的用户表管理主键
     * @return 结果
     */
    @Override
    public int deleteQclUserByIds(Long[] ids)
    {
        return qclUserMapper.deleteQclUserByIds(ids);
    }

    /**
     * 删除用户表管理信息
     * 
     * @param id 用户表管理主键
     * @return 结果
     */
    @Override
    public int deleteQclUserById(Long id)
    {
        return qclUserMapper.deleteQclUserById(id);
    }
}

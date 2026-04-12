package com.ruoyi.goodsSys.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import com.ruoyi.common.utils.StringUtils;
import org.springframework.transaction.annotation.Transactional;
import com.ruoyi.goodsSys.domain.Good;
import com.ruoyi.goodsSys.mapper.GoodTypeMapper;
import com.ruoyi.goodsSys.domain.GoodType;
import com.ruoyi.goodsSys.service.IGoodTypeService;

/**
 * 商品类型Service业务层处理
 * 
 * @author panzhenyu
 * @date 2026-04-12
 */
@Service
public class GoodTypeServiceImpl implements IGoodTypeService 
{
    @Autowired
    private GoodTypeMapper goodTypeMapper;

    /**
     * 查询商品类型
     * 
     * @param typeId 商品类型主键
     * @return 商品类型
     */
    @Override
    public GoodType selectGoodTypeByTypeId(Long typeId)
    {
        return goodTypeMapper.selectGoodTypeByTypeId(typeId);
    }

    /**
     * 查询商品类型列表
     * 
     * @param goodType 商品类型
     * @return 商品类型
     */
    @Override
    public List<GoodType> selectGoodTypeList(GoodType goodType)
    {
        return goodTypeMapper.selectGoodTypeList(goodType);
    }

    /**
     * 新增商品类型
     * 
     * @param goodType 商品类型
     * @return 结果
     */
    @Transactional
    @Override
    public int insertGoodType(GoodType goodType)
    {
        int rows = goodTypeMapper.insertGoodType(goodType);
        insertGood(goodType);
        return rows;
    }

    /**
     * 修改商品类型
     * 
     * @param goodType 商品类型
     * @return 结果
     */
    @Transactional
    @Override
    public int updateGoodType(GoodType goodType)
    {
        goodTypeMapper.deleteGoodByTypeId(goodType.getTypeId());
        insertGood(goodType);
        return goodTypeMapper.updateGoodType(goodType);
    }

    /**
     * 批量删除商品类型
     * 
     * @param typeIds 需要删除的商品类型主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteGoodTypeByTypeIds(Long[] typeIds)
    {
        goodTypeMapper.deleteGoodByTypeIds(typeIds);
        return goodTypeMapper.deleteGoodTypeByTypeIds(typeIds);
    }

    /**
     * 删除商品类型信息
     * 
     * @param typeId 商品类型主键
     * @return 结果
     */
    @Transactional
    @Override
    public int deleteGoodTypeByTypeId(Long typeId)
    {
        goodTypeMapper.deleteGoodByTypeId(typeId);
        return goodTypeMapper.deleteGoodTypeByTypeId(typeId);
    }

    /**
     * 新增商品信息信息
     * 
     * @param goodType 商品类型对象
     */
    public void insertGood(GoodType goodType)
    {
        List<Good> goodList = goodType.getGoodList();
        Long typeId = goodType.getTypeId();
        if (StringUtils.isNotNull(goodList))
        {
            List<Good> list = new ArrayList<Good>();
            for (Good good : goodList)
            {
                good.setTypeId(typeId);
                list.add(good);
            }
            if (list.size() > 0)
            {
                goodTypeMapper.batchGood(list);
            }
        }
    }
}

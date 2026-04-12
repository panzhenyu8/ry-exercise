package com.ruoyi.goodsSys.mapper;

import java.util.List;
import com.ruoyi.goodsSys.domain.GoodType;
import com.ruoyi.goodsSys.domain.Good;

/**
 * 商品类型Mapper接口
 * 
 * @author panzhenyu
 * @date 2026-04-12
 */
public interface GoodTypeMapper 
{
    /**
     * 查询商品类型
     * 
     * @param typeId 商品类型主键
     * @return 商品类型
     */
    public GoodType selectGoodTypeByTypeId(Long typeId);

    /**
     * 查询商品类型列表
     * 
     * @param goodType 商品类型
     * @return 商品类型集合
     */
    public List<GoodType> selectGoodTypeList(GoodType goodType);

    /**
     * 新增商品类型
     * 
     * @param goodType 商品类型
     * @return 结果
     */
    public int insertGoodType(GoodType goodType);

    /**
     * 修改商品类型
     * 
     * @param goodType 商品类型
     * @return 结果
     */
    public int updateGoodType(GoodType goodType);

    /**
     * 删除商品类型
     * 
     * @param typeId 商品类型主键
     * @return 结果
     */
    public int deleteGoodTypeByTypeId(Long typeId);

    /**
     * 批量删除商品类型
     * 
     * @param typeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGoodTypeByTypeIds(Long[] typeIds);

    /**
     * 批量删除商品信息
     * 
     * @param typeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGoodByTypeIds(Long[] typeIds);
    
    /**
     * 批量新增商品信息
     * 
     * @param goodList 商品信息列表
     * @return 结果
     */
    public int batchGood(List<Good> goodList);
    

    /**
     * 通过商品类型主键删除商品信息信息
     * 
     * @param typeId 商品类型ID
     * @return 结果
     */
    public int deleteGoodByTypeId(Long typeId);
}

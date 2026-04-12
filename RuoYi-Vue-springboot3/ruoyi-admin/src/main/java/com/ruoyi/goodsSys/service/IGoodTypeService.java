package com.ruoyi.goodsSys.service;

import java.util.List;
import com.ruoyi.goodsSys.domain.GoodType;

/**
 * 商品类型Service接口
 * 
 * @author panzhenyu
 * @date 2026-04-12
 */
public interface IGoodTypeService 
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
     * 批量删除商品类型
     * 
     * @param typeIds 需要删除的商品类型主键集合
     * @return 结果
     */
    public int deleteGoodTypeByTypeIds(Long[] typeIds);

    /**
     * 删除商品类型信息
     * 
     * @param typeId 商品类型主键
     * @return 结果
     */
    public int deleteGoodTypeByTypeId(Long typeId);
}

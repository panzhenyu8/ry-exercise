import request from '@/utils/request'

// 查询商品类型列表
export function listType(query) {
  return request({
    url: '/goodsSys/type/list',
    method: 'get',
    params: query
  })
}

// 查询商品类型详细
export function getType(typeId) {
  return request({
    url: '/goodsSys/type/' + typeId,
    method: 'get'
  })
}

// 新增商品类型
export function addType(data) {
  return request({
    url: '/goodsSys/type',
    method: 'post',
    data: data
  })
}

// 修改商品类型
export function updateType(data) {
  return request({
    url: '/goodsSys/type',
    method: 'put',
    data: data
  })
}

// 删除商品类型
export function delType(typeId) {
  return request({
    url: '/goodsSys/type/' + typeId,
    method: 'delete'
  })
}

import request from '@/utils/request'

// 查询用户表管理列表
export function listQcluser(query) {
  return request({
    url: '/qcluser/qcluser/list',
    method: 'get',
    params: query
  })
}

// 查询用户表管理详细
export function getQcluser(id) {
  return request({
    url: '/qcluser/qcluser/' + id,
    method: 'get'
  })
}

// 新增用户表管理
export function addQcluser(data) {
  return request({
    url: '/qcluser/qcluser',
    method: 'post',
    data: data
  })
}

// 修改用户表管理
export function updateQcluser(data) {
  return request({
    url: '/qcluser/qcluser',
    method: 'put',
    data: data
  })
}

// 删除用户表管理
export function delQcluser(id) {
  return request({
    url: '/qcluser/qcluser/' + id,
    method: 'delete'
  })
}

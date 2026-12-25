package com.dao;

import com.entity.SheyingshixinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.SheyingshixinxiVO;
import com.entity.view.SheyingshixinxiView;


/**
 * 摄影师信息
 * 
 * @author 
 * @email 
 * @date 2023-02-02 11:25:40
 */
public interface SheyingshixinxiDao extends BaseMapper<SheyingshixinxiEntity> {
	
	List<SheyingshixinxiVO> selectListVO(@Param("ew") Wrapper<SheyingshixinxiEntity> wrapper);
	
	SheyingshixinxiVO selectVO(@Param("ew") Wrapper<SheyingshixinxiEntity> wrapper);
	
	List<SheyingshixinxiView> selectListView(@Param("ew") Wrapper<SheyingshixinxiEntity> wrapper);

	List<SheyingshixinxiView> selectListView(Pagination page,@Param("ew") Wrapper<SheyingshixinxiEntity> wrapper);
	
	SheyingshixinxiView selectView(@Param("ew") Wrapper<SheyingshixinxiEntity> wrapper);
	

}

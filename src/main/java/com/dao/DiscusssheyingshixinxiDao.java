package com.dao;

import com.entity.DiscusssheyingshixinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DiscusssheyingshixinxiVO;
import com.entity.view.DiscusssheyingshixinxiView;


/**
 * 摄影师信息评论表
 * 
 * @author 
 * @email 
 * @date 2023-02-02 11:25:40
 */
public interface DiscusssheyingshixinxiDao extends BaseMapper<DiscusssheyingshixinxiEntity> {
	
	List<DiscusssheyingshixinxiVO> selectListVO(@Param("ew") Wrapper<DiscusssheyingshixinxiEntity> wrapper);
	
	DiscusssheyingshixinxiVO selectVO(@Param("ew") Wrapper<DiscusssheyingshixinxiEntity> wrapper);
	
	List<DiscusssheyingshixinxiView> selectListView(@Param("ew") Wrapper<DiscusssheyingshixinxiEntity> wrapper);

	List<DiscusssheyingshixinxiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscusssheyingshixinxiEntity> wrapper);
	
	DiscusssheyingshixinxiView selectView(@Param("ew") Wrapper<DiscusssheyingshixinxiEntity> wrapper);
	

}

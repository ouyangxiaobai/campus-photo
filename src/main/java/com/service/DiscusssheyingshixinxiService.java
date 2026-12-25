package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DiscusssheyingshixinxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DiscusssheyingshixinxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DiscusssheyingshixinxiView;


/**
 * 摄影师信息评论表
 *
 * @author 
 * @email 
 * @date 2023-02-02 11:25:40
 */
public interface DiscusssheyingshixinxiService extends IService<DiscusssheyingshixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscusssheyingshixinxiVO> selectListVO(Wrapper<DiscusssheyingshixinxiEntity> wrapper);
   	
   	DiscusssheyingshixinxiVO selectVO(@Param("ew") Wrapper<DiscusssheyingshixinxiEntity> wrapper);
   	
   	List<DiscusssheyingshixinxiView> selectListView(Wrapper<DiscusssheyingshixinxiEntity> wrapper);
   	
   	DiscusssheyingshixinxiView selectView(@Param("ew") Wrapper<DiscusssheyingshixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscusssheyingshixinxiEntity> wrapper);
   	

}


package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.SheyingshixinxiEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.SheyingshixinxiVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.SheyingshixinxiView;


/**
 * 摄影师信息
 *
 * @author 
 * @email 
 * @date 2023-02-02 11:25:40
 */
public interface SheyingshixinxiService extends IService<SheyingshixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<SheyingshixinxiVO> selectListVO(Wrapper<SheyingshixinxiEntity> wrapper);
   	
   	SheyingshixinxiVO selectVO(@Param("ew") Wrapper<SheyingshixinxiEntity> wrapper);
   	
   	List<SheyingshixinxiView> selectListView(Wrapper<SheyingshixinxiEntity> wrapper);
   	
   	SheyingshixinxiView selectView(@Param("ew") Wrapper<SheyingshixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<SheyingshixinxiEntity> wrapper);
   	

}


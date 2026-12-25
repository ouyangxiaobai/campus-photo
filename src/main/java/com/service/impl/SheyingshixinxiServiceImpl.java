package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.SheyingshixinxiDao;
import com.entity.SheyingshixinxiEntity;
import com.service.SheyingshixinxiService;
import com.entity.vo.SheyingshixinxiVO;
import com.entity.view.SheyingshixinxiView;

@Service("sheyingshixinxiService")
public class SheyingshixinxiServiceImpl extends ServiceImpl<SheyingshixinxiDao, SheyingshixinxiEntity> implements SheyingshixinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<SheyingshixinxiEntity> page = this.selectPage(
                new Query<SheyingshixinxiEntity>(params).getPage(),
                new EntityWrapper<SheyingshixinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<SheyingshixinxiEntity> wrapper) {
		  Page<SheyingshixinxiView> page =new Query<SheyingshixinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<SheyingshixinxiVO> selectListVO(Wrapper<SheyingshixinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public SheyingshixinxiVO selectVO(Wrapper<SheyingshixinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<SheyingshixinxiView> selectListView(Wrapper<SheyingshixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public SheyingshixinxiView selectView(Wrapper<SheyingshixinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}

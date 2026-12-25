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


import com.dao.DiscusssheyingshixinxiDao;
import com.entity.DiscusssheyingshixinxiEntity;
import com.service.DiscusssheyingshixinxiService;
import com.entity.vo.DiscusssheyingshixinxiVO;
import com.entity.view.DiscusssheyingshixinxiView;

@Service("discusssheyingshixinxiService")
public class DiscusssheyingshixinxiServiceImpl extends ServiceImpl<DiscusssheyingshixinxiDao, DiscusssheyingshixinxiEntity> implements DiscusssheyingshixinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscusssheyingshixinxiEntity> page = this.selectPage(
                new Query<DiscusssheyingshixinxiEntity>(params).getPage(),
                new EntityWrapper<DiscusssheyingshixinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscusssheyingshixinxiEntity> wrapper) {
		  Page<DiscusssheyingshixinxiView> page =new Query<DiscusssheyingshixinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
    @Override
	public List<DiscusssheyingshixinxiVO> selectListVO(Wrapper<DiscusssheyingshixinxiEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DiscusssheyingshixinxiVO selectVO(Wrapper<DiscusssheyingshixinxiEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DiscusssheyingshixinxiView> selectListView(Wrapper<DiscusssheyingshixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscusssheyingshixinxiView selectView(Wrapper<DiscusssheyingshixinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}

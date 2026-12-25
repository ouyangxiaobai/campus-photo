package com.controller;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.entity.YonghuEntity;
import com.service.YonghuService;
import com.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.SheyingyuyueEntity;
import com.entity.view.SheyingyuyueView;

import com.service.SheyingyuyueService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MD5Util;
import com.utils.MPUtil;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 摄影预约
 * 后端接口
 * @author 
 * @email 
 * @date 2023-02-02 11:25:40
 */
@RestController
@RequestMapping("/sheyingyuyue")
public class SheyingyuyueController {
    @Autowired
    private SheyingyuyueService sheyingyuyueService;
    @Autowired
	private YonghuService yonghuService;

    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,SheyingyuyueEntity sheyingyuyue,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			sheyingyuyue.setZhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("sheyingshi")) {
			sheyingyuyue.setSheyingshizhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<SheyingyuyueEntity> ew = new EntityWrapper<SheyingyuyueEntity>();

		PageUtils page = sheyingyuyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, sheyingyuyue), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,SheyingyuyueEntity sheyingyuyue, 
		HttpServletRequest request){
        EntityWrapper<SheyingyuyueEntity> ew = new EntityWrapper<SheyingyuyueEntity>();

		PageUtils page = sheyingyuyueService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, sheyingyuyue), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( SheyingyuyueEntity sheyingyuyue){
       	EntityWrapper<SheyingyuyueEntity> ew = new EntityWrapper<SheyingyuyueEntity>();
      	ew.allEq(MPUtil.allEQMapPre( sheyingyuyue, "sheyingyuyue")); 
        return R.ok().put("data", sheyingyuyueService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(SheyingyuyueEntity sheyingyuyue){
        EntityWrapper< SheyingyuyueEntity> ew = new EntityWrapper< SheyingyuyueEntity>();
 		ew.allEq(MPUtil.allEQMapPre( sheyingyuyue, "sheyingyuyue")); 
		SheyingyuyueView sheyingyuyueView =  sheyingyuyueService.selectView(ew);
		return R.ok("查询摄影预约成功").put("data", sheyingyuyueView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        SheyingyuyueEntity sheyingyuyue = sheyingyuyueService.selectById(id);
        return R.ok().put("data", sheyingyuyue);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        SheyingyuyueEntity sheyingyuyue = sheyingyuyueService.selectById(id);
        return R.ok().put("data", sheyingyuyue);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody SheyingyuyueEntity sheyingyuyue, HttpServletRequest request){
    	sheyingyuyue.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(sheyingyuyue);
        sheyingyuyueService.insert(sheyingyuyue);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody SheyingyuyueEntity sheyingyuyue, HttpServletRequest request){
		Long id = (Long)request.getSession().getAttribute("userId");
		YonghuEntity u = yonghuService.selectById(id);
		if(u.getSfsh().equals("否")){
			return R.error("账号审核通过后再进行预约");
		}
	    sheyingyuyue.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(sheyingyuyue);
        sheyingyuyueService.insert(sheyingyuyue);
        return R.ok();

    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody SheyingyuyueEntity sheyingyuyue, HttpServletRequest request){
        //ValidatorUtils.validateEntity(sheyingyuyue);
        sheyingyuyueService.updateById(sheyingyuyue);//全部更新
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        sheyingyuyueService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
    /**
     * 提醒接口
     */
	@RequestMapping("/remind/{columnName}/{type}")
	public R remindCount(@PathVariable("columnName") String columnName, HttpServletRequest request, 
						 @PathVariable("type") String type,@RequestParam Map<String, Object> map) {
		map.put("column", columnName);
		map.put("type", type);
		
		if(type.equals("2")) {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Calendar c = Calendar.getInstance();
			Date remindStartDate = null;
			Date remindEndDate = null;
			if(map.get("remindstart")!=null) {
				Integer remindStart = Integer.parseInt(map.get("remindstart").toString());
				c.setTime(new Date()); 
				c.add(Calendar.DAY_OF_MONTH,remindStart);
				remindStartDate = c.getTime();
				map.put("remindstart", sdf.format(remindStartDate));
			}
			if(map.get("remindend")!=null) {
				Integer remindEnd = Integer.parseInt(map.get("remindend").toString());
				c.setTime(new Date());
				c.add(Calendar.DAY_OF_MONTH,remindEnd);
				remindEndDate = c.getTime();
				map.put("remindend", sdf.format(remindEndDate));
			}
		}
		
		Wrapper<SheyingyuyueEntity> wrapper = new EntityWrapper<SheyingyuyueEntity>();
		if(map.get("remindstart")!=null) {
			wrapper.ge(columnName, map.get("remindstart"));
		}
		if(map.get("remindend")!=null) {
			wrapper.le(columnName, map.get("remindend"));
		}

		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("yonghu")) {
			wrapper.eq("zhanghao", (String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("sheyingshi")) {
			wrapper.eq("sheyingshizhanghao", (String)request.getSession().getAttribute("username"));
		}

		int count = sheyingyuyueService.selectCount(wrapper);
		return R.ok().put("count", count);
	}
	









}

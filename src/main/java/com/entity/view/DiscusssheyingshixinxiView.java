package com.entity.view;

import com.entity.DiscusssheyingshixinxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
 

/**
 * 摄影师信息评论表
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2023-02-02 11:25:40
 */
@TableName("discusssheyingshixinxi")
public class DiscusssheyingshixinxiView  extends DiscusssheyingshixinxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DiscusssheyingshixinxiView(){
	}
 
 	public DiscusssheyingshixinxiView(DiscusssheyingshixinxiEntity discusssheyingshixinxiEntity){
 	try {
			BeanUtils.copyProperties(this, discusssheyingshixinxiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}
}

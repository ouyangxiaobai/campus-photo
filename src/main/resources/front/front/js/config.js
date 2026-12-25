
var projectName = '校园摄影服务平台';
/**
 * 轮播图配置
 */
var swiper = {
	// 设定轮播容器宽度，支持像素和百分比
	width: '100%',
	height: '400px',
	// hover（悬停显示）
	// always（始终显示）
	// none（始终不显示）
	arrow: 'none',
	// default（左右切换）
	// updown（上下切换）
	// fade（渐隐渐显切换）
	anim: 'default',
	// 自动切换的时间间隔
	// 默认3000
	interval: 2000,
	// 指示器位置
	// inside（容器内部）
	// outside（容器外部）
	// none（不显示）
	indicator: 'outside'
}

/**
 * 个人中心菜单
 */
var centerMenu = [{
	name: '个人中心',
	url: '../' + localStorage.getItem('userTable') + '/center.html'
}, 
{
        name: '我的收藏',
        url: '../storeup/list.html'
}
]


var indexNav = [

{
	name: '摄影作品',
	url: './pages/sheyingzuopin/list.html'
}, 
{
	name: '摄影师信息',
	url: './pages/sheyingshixinxi/list.html'
}, 

]

var adminurl =  window.location.origin + "/springboot21r62/admin/dist/index.html";

var cartFlag = false

var chatFlag = false




var menu = [{"backMenu":[{"child":[{"appFrontIcon":"cuIcon-circle","buttons":["新增","查看","修改","删除"],"menu":"用户","menuJump":"列表","tableName":"yonghu"}],"menu":"用户管理"},{"child":[{"appFrontIcon":"cuIcon-brand","buttons":["新增","查看","修改","删除"],"menu":"摄影师","menuJump":"列表","tableName":"sheyingshi"}],"menu":"摄影师管理"},{"child":[{"appFrontIcon":"cuIcon-goodsnew","buttons":["查看","修改","删除","查看评论"],"menu":"摄影作品","menuJump":"列表","tableName":"sheyingzuopin"}],"menu":"摄影作品管理"},{"child":[{"appFrontIcon":"cuIcon-news","buttons":["查看","修改","删除","查看评论"],"menu":"摄影师信息","menuJump":"列表","tableName":"sheyingshixinxi"}],"menu":"摄影师信息管理"},{"child":[{"appFrontIcon":"cuIcon-addressbook","buttons":["查看","修改","删除"],"menu":"摄影预约","menuJump":"列表","tableName":"sheyingyuyue"}],"menu":"摄影预约管理"},{"child":[{"appFrontIcon":"cuIcon-favor","buttons":["查看","修改","删除"],"menu":"我的收藏管理","tableName":"storeup"}],"menu":"我的收藏管理"},{"child":[{"appFrontIcon":"cuIcon-attentionfavor","buttons":["新增","查看","修改","删除"],"menu":"轮播图管理","tableName":"config"}],"menu":"系统管理"}],"frontMenu":[{"child":[{"appFrontIcon":"cuIcon-goodsnew","buttons":["查看"],"menu":"摄影作品列表","menuJump":"列表","tableName":"sheyingzuopin"}],"menu":"摄影作品模块"},{"child":[{"appFrontIcon":"cuIcon-cardboard","buttons":["查看","查看评论","预约"],"menu":"摄影师信息列表","menuJump":"列表","tableName":"sheyingshixinxi"}],"menu":"摄影师信息模块"}],"hasBackLogin":"是","hasBackRegister":"否","hasFrontLogin":"否","hasFrontRegister":"否","roleName":"管理员","tableName":"users"},{"backMenu":[{"child":[{"appFrontIcon":"cuIcon-goodsnew","buttons":["查看"],"menu":"摄影作品","menuJump":"列表","tableName":"sheyingzuopin"}],"menu":"摄影作品管理"},{"child":[{"appFrontIcon":"cuIcon-news","buttons":["查看","查看评论","预约"],"menu":"摄影师信息","menuJump":"列表","tableName":"sheyingshixinxi"}],"menu":"摄影师信息管理"},{"child":[{"appFrontIcon":"cuIcon-addressbook","buttons":["查看","修改","删除"],"menu":"摄影预约","menuJump":"列表","tableName":"sheyingyuyue"}],"menu":"摄影预约管理"},{"child":[{"appFrontIcon":"cuIcon-favor","buttons":["查看","修改","删除"],"menu":"我的收藏管理","tableName":"storeup"}],"menu":"我的收藏管理"}],"frontMenu":[{"child":[{"appFrontIcon":"cuIcon-goodsnew","buttons":["查看"],"menu":"摄影作品列表","menuJump":"列表","tableName":"sheyingzuopin"}],"menu":"摄影作品模块"},{"child":[{"appFrontIcon":"cuIcon-cardboard","buttons":["查看","查看评论","预约"],"menu":"摄影师信息列表","menuJump":"列表","tableName":"sheyingshixinxi"}],"menu":"摄影师信息模块"}],"hasBackLogin":"是","hasBackRegister":"是","hasFrontLogin":"是","hasFrontRegister":"是","roleName":"用户","tableName":"yonghu"},{"backMenu":[{"child":[{"appFrontIcon":"cuIcon-goodsnew","buttons":["新增","查看","修改","删除","查看评论"],"menu":"摄影作品","menuJump":"列表","tableName":"sheyingzuopin"}],"menu":"摄影作品管理"},{"child":[{"appFrontIcon":"cuIcon-news","buttons":["新增","查看","修改","删除","查看评论"],"menu":"摄影师信息","menuJump":"列表","tableName":"sheyingshixinxi"}],"menu":"摄影师信息管理"},{"child":[{"appFrontIcon":"cuIcon-addressbook","buttons":["查看","审核"],"menu":"摄影预约","menuJump":"列表","tableName":"sheyingyuyue"}],"menu":"摄影预约管理"},{"child":[{"appFrontIcon":"cuIcon-favor","buttons":["查看","修改","删除"],"menu":"我的收藏管理","tableName":"storeup"}],"menu":"我的收藏管理"}],"frontMenu":[{"child":[{"appFrontIcon":"cuIcon-goodsnew","buttons":["查看"],"menu":"摄影作品列表","menuJump":"列表","tableName":"sheyingzuopin"}],"menu":"摄影作品模块"},{"child":[{"appFrontIcon":"cuIcon-cardboard","buttons":["查看","查看评论","预约"],"menu":"摄影师信息列表","menuJump":"列表","tableName":"sheyingshixinxi"}],"menu":"摄影师信息模块"}],"hasBackLogin":"是","hasBackRegister":"是","hasFrontLogin":"是","hasFrontRegister":"是","roleName":"摄影师","tableName":"sheyingshi"}]


var isAuth = function (tableName,key) {
    let role = localStorage.getItem("userTable");
    let menus = menu;
    for(let i=0;i<menus.length;i++){
        if(menus[i].tableName==role){
            for(let j=0;j<menus[i].backMenu.length;j++){
                for(let k=0;k<menus[i].backMenu[j].child.length;k++){
                    if(tableName==menus[i].backMenu[j].child[k].tableName){
                        let buttons = menus[i].backMenu[j].child[k].buttons.join(',');
                        return buttons.indexOf(key) !== -1 || false
                    }
                }
            }
        }
    }
    return false;
}

var isFrontAuth = function (tableName,key) {
    let role = localStorage.getItem("userTable");
    let menus = menu;
    for(let i=0;i<menus.length;i++){
        if(menus[i].tableName==role){
            for(let j=0;j<menus[i].frontMenu.length;j++){
                for(let k=0;k<menus[i].frontMenu[j].child.length;k++){
                    if(tableName==menus[i].frontMenu[j].child[k].tableName){
                        let buttons = menus[i].frontMenu[j].child[k].buttons.join(',');
                        return buttons.indexOf(key) !== -1 || false
                    }
                }
            }
        }
    }
    return false;
}

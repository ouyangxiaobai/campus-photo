# 校园摄影服务平台 · 作品检索与推荐

[99源码网 · 校园摄影服务平台第五稿](https://ym.maptoface.com/archives/59377)

在同一组作品里找出某位摄影师拍的湖畔系列，再看连续两次打开详情会怎样改变推荐顺序。公开版保留 Spring Boot 2.2.2、MyBatis-Plus、Layui 和 Vue 源码。六张作品封面使用新绘制的 SVG 示意图，人物姓名均为虚构，未包含原始照片、证件、账号或预约记录。

![六件模拟作品](docs/all.png)

## 本机运行

测试环境使用 Maven 3、JDK 8 运行时、MySQL 5.7。请使用隔离的本机实例。前台作品页面随 Java 应用打包，无需先构建管理端。

1. 在仓库根目录打开 MySQL 客户端，以本机管理账号创建专用空库。密码占位符需要替换为本机随机值。结构和样本只导入一次。

~~~sql
CREATE DATABASE photo_demo CHARACTER SET utf8;
USE photo_demo;
SOURCE schema.sql
SOURCE demo.sql
CREATE USER 'photo_demo'@'localhost' IDENTIFIED BY 'REPLACE_WITH_LOCAL_PASSWORD';
GRANT SELECT ON photo_demo.* TO 'photo_demo'@'localhost';
GRANT UPDATE(clicknum,clicktime) ON photo_demo.sheyingzuopin TO 'photo_demo'@'localhost';
SELECT biaoti, sheyingshixingming, clicknum FROM sheyingzuopin ORDER BY clicknum DESC;
~~~

2. 执行 mvn clean package -DskipTests 。为启动进程设置 SPRING_DATASOURCE_PASSWORD 环境变量。若本地数据库不用 3306 端口，请用 SPRING_DATASOURCE_URL 覆盖 src/main/resources/application.yml 中的 JDBC 地址。
3. 执行 java -jar target/springboot21r62-0.0.1-SNAPSHOT.jar 。默认绑定 127.0.0.1:8080，打开[摄影作品列表](http://127.0.0.1:8080/springboot21r62/front/pages/sheyingzuopin/list.html)。无需登录。请保留 /springboot21r62 路径，前台请求使用当前站点和这个前缀。
4. 可选管理端源码位于 src/main/resources/admin/admin。使用兼容该项目 Vue CLI 的 Node 环境，在该目录安装 package.json 依赖并运行 npm run build，再回到根目录执行 Maven 打包。管理端构建及业务写入未验证。演示库没有预设管理账号。

## 对照六组搜索

清空两个框即可看到全部六件作品。下表每行都是一次独立搜索，请清掉上一行不需要的输入。

|标题|摄影师姓名|预期结果|
|---|---|---|
|空|空|全部 6 件|
|湖畔|空|湖畔晨光、湖畔晚霞、雨后湖畔|
|空|林青|湖畔晨光、湖畔晚霞、图书馆长廊|
|湖畔|林青|湖畔晨光、湖畔晚霞|
|湖畔|周禾|雨后湖畔|
|日落|林青|0 件|

**按标题。** 雨后湖畔也出现了，说明关键词能匹配标题末尾。前台 pages/sheyingzuopin/list.html 把百分号加在非空关键词两侧。

![标题包含湖畔](docs/lake.png)

**按姓名。** 林青有三件作品。图书馆长廊替换了雨后湖畔，结果数量仍为三。只比较条数无法发现名单变化。

![摄影师林青的作品](docs/lin.png)

**同时填写。** SheyingzuopinController.list 通过 MPUtil 生成查询条件，标题和姓名都必须匹配。

![林青的两件湖畔作品](docs/both.png)

把姓名换成周禾，只剩雨后湖畔。这个对照组可用来检查切换作者后旧结果是否仍留在页面上。

![周禾的湖畔作品](docs/zhou.png)

搜索林青的日落作品，结果为空。球场日落属于周禾。原页面空结果只有分页区域，没有单独的提示文字。

![无匹配作品](docs/empty.png)

## 点击次数如何改变推荐顺序

先看[推荐接口](http://127.0.0.1:8080/springboot21r62/sheyingzuopin/autoSort?page=1&limit=8)。在全新样本中，湖畔晚霞 9 次，湖畔晨光 8 次。首页请求最多八件，autoSort 按 clicknum 降序排列。

第一次打开[湖畔晨光详情](http://127.0.0.1:8080/springboot21r62/front/pages/sheyingzuopin/detail.html?id=1)，计数变为 9。两项同分时不要依赖返回顺序。

![首次打开详情，点击次数 9](docs/first.png)

再次打开同一详情，计数为 10，推荐接口第一条变成湖畔晨光。每次加载详情都会改变样本。需要重复实验时在独立演示库的管理会话执行以下语句。

~~~sql
UPDATE sheyingzuopin SET clicknum=8, clicktime=NULL WHERE id=1;
~~~

![第二次加载，点击次数 10](docs/second.png)

## 数据、排查与限制

- schema.sql 含 11 张表，demo.sql 只填充 config 和 sheyingzuopin。摄影师资料、预约、评论和收藏分别可从 sheyingshixinxi、sheyingyuyue、discusssheyingzuopin、storeup 追踪。
- 若列表正常而详情报错，请检查两列的 UPDATE 权限。公开版详情更新只传主键、次数和时间，仍采用先读后写。没有验证并发计数和独立访客去重。
- 已测试六次列表检索、两次详情加载以及推荐接口。没有验证身份审核、预约、上传、管理端登录或评论写入。已停用外部人脸服务和固定口令重置，移除原上传目录、地图脚本、旧构建产物及部分装饰素材。其他页面可能缺图。请勿接入真实身份数据或直接部署到公网。

## 许可

自有代码使用 MIT 许可，见 LICENSE。保留原作者及第三方声明。Vue、Layui、Element UI、TinyMCE、jQuery 等组件依照各自许可证使用。

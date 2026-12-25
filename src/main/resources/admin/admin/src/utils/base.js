const base = {
    get() {
        return {
            url : window.location.origin + "/springboot21r62/",
            name: "springboot21r62",
            // 退出到首页链接
            indexUrl: window.location.origin + '/springboot21r62/front/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "校园摄影服务平台"
        } 
    }
}
export default base

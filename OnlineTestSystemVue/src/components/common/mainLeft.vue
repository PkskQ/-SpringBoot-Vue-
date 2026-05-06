<!--左边下拉导航栏 - 若依风格-->
<template>
  <div id="ruoyi-sidebar">
    <div class="sidebar-logo" v-if="!flag">
      <img class="sidebar-logo-img" src="/static/img/Testsystem-icon.svg" alt="答题系统" onerror="this.style.display='none'; this.nextElementSibling.style.display='flex';" />
      <div class="sidebar-icon-fallback" style="display:none;">
        <i class="el-icon-document"></i>
      </div>
      <h1 class="sidebar-title">答题系统</h1>
    </div>
    <div class="sidebar-logo-collapsed" v-else>
      <img class="sidebar-logo-img-small" src="/static/img/Testsystem-icon.svg" alt="答题系统" onerror="this.style.display='none'; this.nextElementSibling.style.display='flex';" />
      <div class="sidebar-icon-fallback-small" style="display:none;">
        <i class="el-icon-document"></i>
      </div>
    </div>
    
    <el-menu
      :default-active="this.$route.path"
      class="ruoyi-menu" 
      @open="handleOpen" 
      @close="handleClose" 
      :collapse="flag"
      background-color="#304156"
      text-color="#bfcbd9"
      active-text-color="#409eff"
      menu-trigger="click" 
      router
      unique-opened>
      
      <el-submenu v-for="(item,index) in menu" :index='item.index' :key="index" class="ruoyi-submenu">
        <template slot="title">
          <i :class="item.icon" class="submenu-icon"></i>
          <span slot="title" class="submenu-title">{{item.title}}</span>
        </template>
        
        <template v-for="(list,index1) in item.content">
          <el-menu-item 
            :key="index1"
            v-if="list.item1 != null || list.item2 != null || list.item3 != null"
            @click="handleTitle(item.index)" 
            :index="list.path" 
            class="ruoyi-menu-item">
            <i :class="list.icon" class="menu-item-icon"></i>
            <span class="menu-item-text">{{list.item1 || list.item2 || list.item3}}</span>
          </el-menu-item>
        </template>
        
      </el-submenu>
    </el-menu>
  </div>
</template>

<script>
import {mapState} from 'vuex'
export default {
  name: "mainLeft",
  data() {
    return {
      
    }
  },
  computed: mapState(["flag","menu"]),
  created() {
    this.addData()
  },
  methods: {
    handleOpen(key, keyPath) {
      // console.log(key, keyPath);
    },
    handleClose(key, keyPath) {
      // console.log(key, keyPath);
    },
    //点击标题传递参数给navigator组件
    handleTitle(index) {
      this.bus.$emit('sendIndex',index)
    },
    addData() {
      let role = this.$cookies.get("role")
      if(role == 0) {
        this.menu.push({
          index: '5',
          title: '教师管理',
          icon: 'el-icon-a-05',
          content:[{item1:'教师管理',path:'/teacherManage',icon:"el-icon-a-041"},{item2: '添加教师',path: '/addTeacher',icon:"el-icon-a-07"}],
        })
      }
    }
  },
}
</script>

<style scoped>
/* 若依风格侧边栏样式 */
#ruoyi-sidebar {
  height: 100%;
  background-color: #304156;
  transition: width 0.3s;
  box-shadow: 2px 0 6px rgba(0, 21, 41, 0.35);
}

/* Logo区域 */
.sidebar-logo {
  display: flex;
  align-items: center;
  padding: 20px 24px;
  background: linear-gradient(135deg, #2b2f3a 0%, #1e232e 100%);
  border-bottom: 1px solid #434343;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
  transition: all 0.3s ease;
}

.sidebar-logo:hover {
  background: linear-gradient(135deg, #2f3440 0%, #252a36 100%);
}

.sidebar-logo-collapsed {
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 20px 12px;
  background: linear-gradient(135deg, #2b2f3a 0%, #1e232e 100%);
  border-bottom: 1px solid #434343;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.15);
  transition: all 0.3s ease;
}

.sidebar-logo-collapsed:hover {
  background: linear-gradient(135deg, #2f3440 0%, #252a36 100%);
}

.sidebar-logo-img {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  transition: transform 0.3s ease;
  filter: drop-shadow(0 2px 4px rgba(0, 0, 0, 0.1));
}

.sidebar-logo-img:hover {
  transform: scale(1.05);
}

.sidebar-logo-img-small {
  width: 36px;
  height: 36px;
  border-radius: 8px;
  transition: transform 0.3s ease;
  filter: drop-shadow(0 2px 4px rgba(0, 0, 0, 0.1));
}

.sidebar-logo-img-small:hover {
  transform: scale(1.1);
}

.sidebar-icon-fallback {
  width: 40px;
  height: 40px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #409EFF;
  font-size: 28px;
  background: rgba(64, 158, 255, 0.1);
  transition: transform 0.3s ease;
}

.sidebar-icon-fallback:hover {
  transform: scale(1.05);
}

.sidebar-icon-fallback-small {
  width: 36px;
  height: 36px;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #409EFF;
  font-size: 24px;
  background: rgba(64, 158, 255, 0.1);
  transition: transform 0.3s ease;
}

.sidebar-icon-fallback-small:hover {
  transform: scale(1.1);
}

.sidebar-title {
  font-size: 18px;
  font-weight: 700;
  background: linear-gradient(45deg, #409EFF, #67C23A);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  margin: 0 0 0 12px;
  text-shadow: 0 1px 2px rgba(0, 0, 0, 0.3);
  letter-spacing: 0.5px;
  transition: all 0.3s ease;
}

.sidebar-logo:hover .sidebar-title {
  background: linear-gradient(45deg, #529EFF, #7DD65A);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  transform: translateX(2px);
}

/* 菜单样式 */
.ruoyi-menu {
  border-right: none !important;
  width: 100% !important;
}

.ruoyi-menu:not(.el-menu--collapse) {
  width: 240px;
}

.ruoyi-menu.el-menu--collapse {
  width: 64px;
}

/* 子菜单样式 */
.ruoyi-submenu .el-submenu__title {
  height: 50px !important;
  line-height: 50px !important;
  padding: 0 20px !important;
  background-color: #304156 !important;
  border-bottom: 1px solid rgba(255, 255, 255, 0.05) !important;
}

.ruoyi-submenu .el-submenu__title:hover {
  background-color: #263445 !important;
  color: #409eff !important;
}

.ruoyi-submenu.is-active .el-submenu__title {
  background-color: #409eff !important;
  color: #fff !important;
}

.ruoyi-submenu.is-opened .el-submenu__title {
  background-color: #263445 !important;
}

.submenu-icon {
  font-size: 18px !important;
  color: #bfcbd9 !important;
  margin-right: 8px;
  width: 24px;
  text-align: center;
}

.submenu-title {
  font-size: 14px;
  font-weight: 500;
}

/* 菜单项样式 */
.ruoyi-menu-item {
  height: 45px !important;
  line-height: 45px !important;
  padding: 0 20px 0 50px !important;
  background-color: #1f2d3d !important;
  border-bottom: 1px solid rgba(255, 255, 255, 0.02) !important;
}

.ruoyi-menu-item:hover {
  background-color: #001528 !important;
  color: #409eff !important;
}

.ruoyi-menu-item.is-active {
  background-color: #409eff !important;
  color: #fff !important;
  position: relative;
}

.ruoyi-menu-item.is-active::before {
  content: '';
  position: absolute;
  left: 0;
  top: 0;
  width: 3px;
  height: 100%;
  background-color: #409eff;
}

.menu-item-icon {
  font-size: 16px !important;
  color: #bfcbd9 !important;
  margin-right: 8px;
  width: 16px;
  text-align: center;
}

.ruoyi-menu-item:hover .menu-item-icon,
.ruoyi-menu-item.is-active .menu-item-icon {
  color: #409eff !important;
}

.ruoyi-menu-item.is-active .menu-item-icon {
  color: #fff !important;
}

.menu-item-text {
  font-size: 14px;
  font-weight: 400;
}

/* 收缩状态样式调整 */
.ruoyi-menu.el-menu--collapse .submenu-icon,
.ruoyi-menu.el-menu--collapse .menu-item-icon {
  margin-right: 0 !important;
}

/* Element UI 默认样式重写 */
.el-submenu__icon-arrow {
  color: #bfcbd9 !important;
}

.el-menu-item-group__title {
  display: none;
}

/* 滚动条样式 */
#ruoyi-sidebar::-webkit-scrollbar {
  width: 6px;
}

#ruoyi-sidebar::-webkit-scrollbar-thumb {
  background-color: rgba(255, 255, 255, 0.2);
  border-radius: 3px;
}

#ruoyi-sidebar::-webkit-scrollbar-track {
  background-color: transparent;
}
</style>

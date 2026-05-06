// 展示组件页面
<template>
  <div id="index">
    <header1 class="topbar"></header1>
    <section class="container">
      <div class="left_side" :class="{collapsed: flag}">
        <mainLeft></mainLeft>
      </div>
      <div class="main_wrapper" :class="{collapsed: flag}">
        <navigator class="nav"></navigator>
        <div class="content-container">
          <router-view></router-view>
        </div>
      </div>
    </section>
  </div>
</template>

<script>
import { mapState } from 'vuex'
import header from '@/components/common/header'
import mainLeft from '@/components/common/mainLeft'
import navigator from '@/components/common/navigator'
export default {
  components:{
    header1: header,
    mainLeft: mainLeft,
    navigator:navigator
  },
  data() {
    return {
      username: '许如梦'
    }
  },
  computed: mapState(['flag']),
  methods: {
    
  }
}
</script>

<style lang="less" scoped>
#index {
  width: 100%;
  height: 100vh;
  display: flex;
  flex-direction: column;
}

#index .topbar {
  width: 100%;
  position: fixed;
  top: 0;
  left: 0;
  z-index: 100;
}

#index .nav {
  background-color: #fff;
  border-radius: 4px;
  margin-bottom: 16px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.content-container {
  background-color: #fff;
  border-radius: 4px;
  padding: 24px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  min-height: calc(100vh - 180px);
}

.container {
  display: flex;
  flex: 1;
  margin-top: 60px; /* 调整为新的header高度 */
  background-color: #f0f2f5;
}

.left_side {
  width: 240px;
  height: calc(100vh - 60px);
  position: fixed;
  left: 0;
  top: 60px;
  z-index: 50;
  transition: width 0.3s;
}

.left_side.collapsed {
  width: 64px;
}

.main_wrapper {
  flex: 1;
  margin-left: 240px; /* 为左侧栏留出空间 */
  min-height: calc(100vh - 60px);
  background-color: #f0f2f5;
  padding: 16px;
  transition: margin-left 0.3s;
}

/* 当菜单收缩时的样式 */
.main_wrapper.collapsed {
  margin-left: 64px;
}
</style>


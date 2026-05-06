<template>
  <div id="ruoyi-nav">
    <div class="breadcrumb-container">
      <el-breadcrumb separator-class="el-icon-arrow-right" class="ruoyi-breadcrumb">
        <el-breadcrumb-item :to="{ path: '/index' }" class="breadcrumb-home">
          <i class="el-icon-house"></i> 首页
        </el-breadcrumb-item>
        <el-breadcrumb-item v-if="active.title" class="breadcrumb-title">
          {{active.title}}
        </el-breadcrumb-item>
        <el-breadcrumb-item v-if="active.item1 != null" class="breadcrumb-item">
          {{active.item1}}
        </el-breadcrumb-item>
        <el-breadcrumb-item v-if="active.item2 != null" class="breadcrumb-item">
          {{active.item2}}
        </el-breadcrumb-item>
        <el-breadcrumb-item v-if="active.item3 != null" class="breadcrumb-item">
          {{active.item3}}
        </el-breadcrumb-item>
      </el-breadcrumb>
    </div>
  </div>
</template>

<script>
import {mapState} from 'vuex'
export default {
  data() {
    return {
      active: [],
      index1: null,
    }
  },
  computed: mapState(["menu"]),
  methods: {
    getIndex() {
      this.bus.$on('sendIndex',(data)=>{
        this.index1 = data
        this.active = this.menu[data-1]
        // console.log(JSON.stringify(this.active)+'----')
      })
    }
  },
  created() {
    this.getIndex()
  },
  beforeDestroy() {
    // this.bus.$off('sendIndex') //销毁
  },
}
</script>

<style scoped>
#ruoyi-nav {
  background-color: #fff;
  padding: 0 24px;
  border-bottom: 1px solid #e6e6e6;
}

.breadcrumb-container {
  height: 56px;
  display: flex;
  align-items: center;
}

.ruoyi-breadcrumb {
  font-size: 14px;
}

.breadcrumb-home {
  color: #409eff !important;
  cursor: pointer;
}

.breadcrumb-home:hover {
  color: #66b1ff !important;
}

.breadcrumb-home i {
  margin-right: 4px;
  font-size: 16px;
}

.breadcrumb-title {
  color: #606266 !important;
  font-weight: 500;
}

.breadcrumb-item {
  color: #909399 !important;
}

/* Element UI 面包屑组件样式调整 */
.ruoyi-breadcrumb .el-breadcrumb__item {
  font-size: 14px;
}

.ruoyi-breadcrumb .el-breadcrumb__item:last-child .el-breadcrumb__inner {
  color: #303133 !important;
  font-weight: 500;
}

.ruoyi-breadcrumb .el-breadcrumb__separator {
  color: #c0c4cc !important;
  margin: 0 8px;
}

.ruoyi-breadcrumb .el-breadcrumb__inner {
  color: #606266;
  cursor: pointer;
  transition: color 0.3s;
}

.ruoyi-breadcrumb .el-breadcrumb__inner:hover {
  color: #409eff;
}
</style>

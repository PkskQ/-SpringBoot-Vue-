<template>
  <div id="app">
    <router-view/>
  </div>
</template>

<script>
export default {
  name: 'App',
  created() {
    var token = this.$cookies.get("rb_token");
    var role = this.$cookies.get("rb_role");
    if(token == null || token == "" || role == null || role == null) {
      this.$router.push({path: '/' }) //跳转到首页
    }
  }
}
</script>

<style>
/* 若依风格全局样式 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

ul {
  list-style: none;
}

a {
  text-decoration: none;
}

#app {
  font-family: "Helvetica Neue", Helvetica, "PingFang SC", "Hiragino Sans GB", "Microsoft YaHei", "微软雅黑", Arial, sans-serif;
  background-color: #f0f2f5;
  color: #303133;
  font-size: 14px;
  line-height: 1.5;
}

/* 若依配色变量 */
:root {
  --primary-color: #409eff;
  --success-color: #67c23a;
  --warning-color: #e6a23c;
  --danger-color: #f56c6c;
  --info-color: #909399;
  
  --text-primary: #303133;
  --text-regular: #606266;
  --text-secondary: #909399;
  --text-placeholder: #c0c4cc;
  
  --border-lighter: #f2f6fc;
  --border-light: #e4e7ed;
  --border-base: #dcdfe6;
  --border-dark: #d3d4d6;
  --border-darker: #cdd0d6;
  
  --background-color: #f0f2f5;
  --background-white: #ffffff;
  --background-light: #f5f7fa;
}

/* Element UI 组件样式统一调整 */
.el-button {
  border-radius: 4px;
  font-weight: 500;
}

.el-button--primary {
  background-color: var(--primary-color);
  border-color: var(--primary-color);
}

.el-button--primary:hover {
  background-color: #66b1ff;
  border-color: #66b1ff;
}

.el-card {
  border-radius: 8px;
  border: 1px solid var(--border-light);
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.el-table {
  border-radius: 4px;
  overflow: hidden;
}

.el-table th {
  background-color: #fafafa;
  color: var(--text-primary);
  font-weight: 500;
}

.el-input .el-input__inner {
  border-radius: 4px;
  border-color: var(--border-base);
}

.el-input .el-input__inner:focus {
  border-color: var(--primary-color);
  box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.2);
}

.el-select .el-input .el-input__inner:focus {
  border-color: var(--primary-color);
}

.el-dialog {
  border-radius: 8px;
}

.el-dialog__header {
  border-bottom: 1px solid var(--border-light);
  padding: 20px 24px 16px;
}

.el-dialog__body {
  padding: 24px;
}

/* 滚动条样式 */
::-webkit-scrollbar {
  width: 8px;
  height: 8px;
}

::-webkit-scrollbar-thumb {
  background-color: #c0c4cc;
  border-radius: 4px;
}

::-webkit-scrollbar-thumb:hover {
  background-color: #909399;
}

::-webkit-scrollbar-track {
  background-color: #f5f7fa;
}

/* 页面布局工具类 */
.ruoyi-container {
  padding: 16px;
}

.ruoyi-card {
  background-color: #fff;
  border-radius: 8px;
  padding: 24px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  margin-bottom: 16px;
}

.ruoyi-flex {
  display: flex;
  align-items: center;
}

.ruoyi-flex-between {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.ruoyi-text-primary {
  color: var(--primary-color);
}

.ruoyi-text-success {
  color: var(--success-color);
}

.ruoyi-text-warning {
  color: var(--warning-color);
}

.ruoyi-text-danger {
  color: var(--danger-color);
}

.ruoyi-mb-16 {
  margin-bottom: 16px;
}

.ruoyi-mt-16 {
  margin-top: 16px;
}
</style>

<!-- 学生端测试列表 -->
<template>
  <div class="start-test">
    <div class="start-test-container">
      <!-- 页面标题 -->
      <div class="page-header">
        <h2>测试列表</h2>
        <div class="search-box">
          <el-input
            v-model="key"
            placeholder="搜索测试名称"
            clearable
            style="width: 300px"
            @keyup.enter.native="search"
          >
            <el-button slot="append" icon="el-icon-search" @click="search"></el-button>
          </el-input>
          <el-button type="primary" @click="resetSearch">重置</el-button>
        </div>
      </div>

      <!-- 测试列表 -->
      <div class="test-list">
        <div 
          v-for="item in pagination.records" 
          :key="item.testCode"
          class="test-card"
          @click="toTestMsg(item)"
        >
          <div class="test-card-header">
            <h3 class="test-title">{{ item.source }}</h3>
            <div class="test-code">编号: {{ item.testCode }}</div>
          </div>
          <div class="test-card-body">
            <div class="test-info">
              <span class="info-item">
                <i class="el-icon-time"></i>
                <span class="info-label">测试日期:</span>
                <span class="info-value">{{ formatDate(item.testDate) }}</span>
              </span>
              <span class="info-item">
                <i class="el-icon-clock"></i>
                <span class="info-label">测试时长:</span>
                <span class="info-value">{{ item.totalTime }}分钟</span>
              </span>
              <span class="info-item">
                <i class="el-icon-s-marketing"></i>
                <span class="info-label">总分:</span>
                <span class="info-value">{{ item.totalScore }}分</span>
              </span>
            </div>
            <div class="test-meta">
              <span class="meta-item">{{ item.grade }}</span>
              <span class="meta-item">{{ item.major }}</span>
              <span class="meta-item">{{ item.institute }}</span>
            </div>
          </div>
          <div class="test-card-footer">
            <el-button type="primary" size="small" @click.stop="toTestMsg(item)">
              {{ item.testDate > formatDateNow() ? '未开始' : '开始测试' }}
            </el-button>
          </div>
        </div>
      </div>

      <!-- 分页控件 -->
      <div class="pagination-container">
        <el-pagination
          background
          layout="total, sizes, prev, pager, next, jumper"
          :total="pagination.total"
          :page-sizes="[10, 20, 50, 100]"
          :page-size="pagination.size"
          :current-page="pagination.current"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      key: '',
      loading: false,
      pagination: {
        current: 1,
        size: 10,
        total: 0,
        records: []
      }
    };
  },
  created() {
    this.getTestInfo();
    this.loading = true
  },
  // watch: {
  
  // },
  methods: {
    //获取当前所有测试信息
    getTestInfo() {
      this.$axios(`/api/tests/${this.pagination.current}/${this.pagination.size}`).then(res => {
        this.pagination = res.data.data
        this.loading = false
        console.log(this.pagination)
      }).catch(error => {
        console.log(error)
      })
    },
    //改变当前记录条数
    handleSizeChange(val) {
      this.pagination.size = val
      this.getTestInfo()
    },
    //改变当前页码，重新发送请求
    handleCurrentChange(val) {
      this.pagination.current = val
      this.getTestInfo()
    },
    //搜索测试
    search() {
      if (!this.key || this.key.trim() === '') {
        this.getTestInfo();
        return;
      }
      this.$axios('/api/tests').then(res => {
        if(res.data.code == 200) {
          let allTest = res.data.data
          let newPage = allTest.filter(item => {
            return item.source.includes(this.key.trim())
          })
          this.pagination.records = newPage
          this.pagination.total = newPage.length
        }
      })
    },
    //重置搜索
    resetSearch() {
      this.key = '';
      this.getTestInfo();
    },
    //跳转到测试详情页
    toTestMsg(test) {
      if (test.testDate > this.formatDateNow()) {
        this.$message({
          message: "测试时间未到",
          type: "error",
        });
        return;
      }
      this.$router.push({
        path: "/testMsg",
        query: { testCode: test.testCode },
      });
    },
    //格式化日期
    formatDate(date) {
      if (!date) return ''
      const d = new Date(date)
      return d.toLocaleDateString('zh-CN')
    },
    //获取当前日期
    formatDateNow() {
      const now = new Date()
      return now.toISOString().split('T')[0]
    }
  },
};
</script>

<style scoped>
.start-test {
  padding: 20px;
  background: #f5f7fa;
  min-height: 100vh;
}

.start-test-container {
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
  padding-bottom: 10px;
  border-bottom: 1px solid #e4e7ed;
}

.page-header h2 {
  margin: 0;
  color: #303133;
  font-size: 18px;
  font-weight: 600;
}

.search-box {
  display: flex;
  gap: 10px;
  align-items: center;
}

.test-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 20px;
  margin-bottom: 20px;
}

.test-card {
  background: #f9f9f9;
  border: 1px solid #e4e7ed;
  border-radius: 8px;
  padding: 20px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.test-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  border-color: #409eff;
}

.test-card-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 15px;
}

.test-title {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  color: #303133;
  flex: 1;
}

.test-code {
  font-size: 14px;
  color: #909399;
  background: #f0f9eb;
  padding: 4px 8px;
  border-radius: 4px;
}

.test-card-body {
  margin-bottom: 15px;
}

.test-info {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 10px;
}

.info-item {
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
}

.info-item i {
  color: #409eff;
  font-size: 14px;
}

.info-label {
  color: #606266;
  min-width: 80px;
}

.info-value {
  color: #303133;
  font-weight: 500;
}

.test-meta {
  display: flex;
  gap: 10px;
  flex-wrap: wrap;
}

.meta-item {
  font-size: 12px;
  color: #909399;
  background: #ecf5ff;
  padding: 2px 8px;
  border-radius: 10px;
}

.test-card-footer {
  display: flex;
  justify-content: flex-end;
}

.pagination-container {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .start-test {
    padding: 10px;
  }
  
  .start-test-container {
    padding: 15px;
  }
  
  .page-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 15px;
  }
  
  .search-box {
    width: 100%;
    flex-direction: column;
    align-items: stretch;
  }
  
  .search-box .el-input {
    width: 100% !important;
  }
  
  .test-list {
    grid-template-columns: 1fr;
  }
  
  .test-card {
    padding: 15px;
  }
}
</style>

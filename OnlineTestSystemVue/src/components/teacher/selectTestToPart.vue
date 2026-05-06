<!-- 测试分数段分析 -->
<template>
  <div class="select-test-to-part">
    <div class="select-test-to-part-container">
      <!-- 页面标题 -->
      <div class="page-header">
        <h2>测试分数段分析</h2>
        <el-button type="primary" @click="goBack">返回</el-button>
      </div>

      <!-- 测试列表 -->
      <div class="test-list">
        <el-table
          v-loading="loading"
          :data="pagination.records"
          style="width: 100%"
          border
        >
          <el-table-column prop="testCode" label="答题编号" width="120" align="center" />
          <el-table-column prop="source" label="答题名称" width="200" align="center" />
          <el-table-column prop="testDate" label="答题日期" width="150" align="center" />
          <el-table-column prop="grade" label="年级" width="100" align="center" />
          <el-table-column prop="major" label="专业" width="150" align="center" />
          <el-table-column prop="institute" label="学院" width="150" align="center" />
          <el-table-column label="操作" width="150" align="center">
            <template slot-scope="scope">
              <el-button @click="toPart(scope.row.testCode,scope.row.source)" type="primary" icon="el-icon-a-042">查看分段</el-button>
            </template>
          </el-table-column>
        </el-table>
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
    this.getTestInfo()
  },
  methods: {
    getTestInfo() {
      this.$axios(`/api/tests/${this.pagination.current}/${this.pagination.size}`).then(res => {
        this.pagination = res.data.data
      }).catch(error => {
      })
    },
    handleSizeChange(val) {
      this.pagination.size = val
      this.getTestInfo()
    },
    handleCurrentChange(val) {
      this.pagination.current = val
      this.getTestInfo()
    },
    toPart(testCode,source) {
      this.$router.push({path: '/scorePart', query:{testCode: testCode, source: source}})
    },
    goBack() {
      this.$router.push('/dashboard')
    }
  },
};
</script>

<style scoped>
.select-test-to-part {
  padding: 20px;
  background: #f5f7fa;
  min-height: 100vh;
}

.select-test-to-part-container {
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

.test-list {
  margin-bottom: 20px;
}

.pagination-container {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .select-test-to-part {
    padding: 10px;
  }
  
  .select-test-to-part-container {
    padding: 15px;
  }
  
  .page-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 10px;
  }
}
</style>

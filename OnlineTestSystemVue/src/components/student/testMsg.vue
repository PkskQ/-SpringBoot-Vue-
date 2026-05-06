<!-- 测试详情页面 -->
<template>
  <div class="test-msg">
    <div class="test-msg-container">
      <!-- 页面标题 -->
      <div class="page-header">
        <h2>测试详情</h2>
        <el-button type="primary" @click="goBack">返回</el-button>
      </div>

      <!-- 测试信息 -->
      <div class="test-info-card">
        <div class="test-info-header">
          <h3>{{ testData.source }}</h3>
          <div class="test-meta">
            <span class="meta-item">{{ testData.grade }}</span>
            <span class="meta-item">{{ testData.major }}</span>
            <span class="meta-item">{{ testData.institute }}</span>
          </div>
        </div>
        <div class="test-info-body">
          <div class="info-row">
            <span class="info-label">测试类型:</span>
            <span class="info-value">{{ testData.type }}</span>
          </div>
          <div class="info-row">
            <span class="info-label">测试日期:</span>
            <span class="info-value">{{ testData.testDate }}</span>
          </div>
          <div class="info-row">
            <span class="info-label">测试时长:</span>
            <span class="info-value">{{ testData.totalTime }}分钟</span>
          </div>
          <div class="info-row">
            <span class="info-label">总分:</span>
            <span class="info-value">{{ score[0] + score[1] + score[2] }}分</span>
          </div>
          <div class="info-row">
            <span class="info-label">测试描述:</span>
            <span class="info-value">{{ testData.description || '无' }}</span>
          </div>
          <div class="info-row">
            <span class="info-label">测试提示:</span>
            <span class="info-value">{{ testData.tips || '无' }}</span>
          </div>
        </div>
      </div>

      <!-- 题目详情 -->
      <div class="test-topic-card">
        <div class="topic-header">
          <h3>题目详情</h3>
        </div>
        <el-tabs v-model="activeName" @tab-click="handleTabClick">
          <el-tab-pane label="选择题" name="0">
            <div class="topic-list">
              <div 
                v-for="(item, index) in topic['1']" 
                :key="item.questionId"
                class="topic-item"
              >
                <div class="topic-title">
                  <span class="topic-index">{{ index + 1 }}.</span>
                  <span class="topic-content">{{ item.question }}</span>
                  <span class="topic-score">({{ item.score }}分)</span>
                </div>
                <div class="topic-options">
                  <div 
                    v-for="(option, optIndex) in item.options.split('@')" 
                    :key="optIndex"
                    class="option-item"
                  >
                    <span class="option-label">{{ String.fromCharCode(65 + optIndex) }}.</span>
                    <span class="option-content">{{ option }}</span>
                  </div>
                </div>
              </div>
            </div>
          </el-tab-pane>

          <el-tab-pane label="填空题" name="1">
            <div class="topic-list">
              <div 
                v-for="(item, index) in topic['2']" 
                :key="item.questionId"
                class="topic-item"
              >
                <div class="topic-title">
                  <span class="topic-index">{{ index + 1 }}.</span>
                  <span class="topic-content">{{ item.question }}</span>
                  <span class="topic-score">({{ item.score }}分)</span>
                </div>
              </div>
            </div>
          </el-tab-pane>

          <el-tab-pane label="判断题" name="2">
            <div class="topic-list">
              <div 
                v-for="(item, index) in topic['3']" 
                :key="item.questionId"
                class="topic-item"
              >
                <div class="topic-title">
                  <span class="topic-index">{{ index + 1 }}.</span>
                  <span class="topic-content">{{ item.question }}</span>
                  <span class="topic-score">({{ item.score }}分)</span>
                </div>
              </div>
            </div>
          </el-tab-pane>
        </el-tabs>
      </div>

      <!-- 操作按钮 -->
      <div class="action-buttons">
        <el-button type="primary" size="large" @click="toAnswer(testData.testCode)">
          {{ $store.state.isPractice == true ? '开始练习' : '开始测试' }}
        </el-button>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      activeName: '0',
      topicCount: [],
      score: [],
      testData: {
        // source: null,
        // totalScore: null,
      },
      topic: {

      }
    };
  },
  created() {
    this.init();
  },
  methods: {
    init() {
      let testCode = this.$route.query.testCode
      this.$axios(`/api/test/${testCode}`).then(res => {
        res.data.data.testDate = res.data.data.testDate.substr(0,10)
        this.testData = { ...res.data.data}
        let paperId = this.testData.paperId
        this.$axios(`/api/paper/${paperId}`).then(res => {
          this.topic = {...res.data}
          let keys = Object.keys(this.topic)
          keys.forEach(e => {
            let data = this.topic[e]
            this.topicCount.push(data.length)
            let currentScore = 0
            for(let i = 0; i< data.length; i++) {
              currentScore += data[i].score
            }
            this.score.push(currentScore)
          })
        })
      })
    },
    toAnswer(id) {
      this.$router.push({path:"/answer",query:{testCode: id}})
    },
    goBack() {
      this.$router.push('/student')
    },
    handleTabClick(tab, event) {
      console.log(tab, event);
    }
  },
};
</script>

<style scoped>
.test-msg {
  padding: 20px;
  background: #f5f7fa;
  min-height: 100vh;
}

.test-msg-container {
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

.test-info-card {
  background: #f9f9f9;
  border: 1px solid #e4e7ed;
  border-radius: 8px;
  padding: 20px;
  margin-bottom: 20px;
}

.test-info-header {
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #e4e7ed;
}

.test-info-header h3 {
  margin: 0 0 10px 0;
  font-size: 16px;
  font-weight: 600;
  color: #303133;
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

.test-info-body {
  display: flex;
  flex-direction: column;
  gap: 10px;
}

.info-row {
  display: flex;
  align-items: flex-start;
  gap: 15px;
}

.info-label {
  color: #606266;
  min-width: 100px;
  font-weight: 500;
}

.info-value {
  color: #303133;
  flex: 1;
  line-height: 1.5;
}

.test-topic-card {
  background: #f9f9f9;
  border: 1px solid #e4e7ed;
  border-radius: 8px;
  padding: 20px;
  margin-bottom: 20px;
}

.topic-header {
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 1px solid #e4e7ed;
}

.topic-header h3 {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.topic-list {
  padding: 10px 0;
}

.topic-item {
  margin-bottom: 20px;
  padding-bottom: 15px;
  border-bottom: 1px solid #f0f0f0;
}

.topic-item:last-child {
  border-bottom: none;
  margin-bottom: 0;
  padding-bottom: 0;
}

.topic-title {
  display: flex;
  align-items: flex-start;
  gap: 10px;
  margin-bottom: 10px;
}

.topic-index {
  font-weight: 600;
  color: #303133;
  min-width: 30px;
}

.topic-content {
  flex: 1;
  color: #303133;
  line-height: 1.5;
}

.topic-score {
  color: #409eff;
  font-weight: 500;
}

.topic-options {
  margin-left: 40px;
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.option-item {
  display: flex;
  align-items: center;
  gap: 10px;
}

.option-label {
  font-weight: 500;
  color: #606266;
  min-width: 20px;
}

.option-content {
  color: #303133;
  line-height: 1.5;
}

.action-buttons {
  display: flex;
  justify-content: center;
  margin-top: 30px;
}

.action-buttons .el-button {
  min-width: 200px;
  font-size: 16px;
  padding: 12px 24px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .test-msg {
    padding: 10px;
  }
  
  .test-msg-container {
    padding: 15px;
  }
  
  .page-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 10px;
  }
  
  .test-info-card,
  .test-topic-card {
    padding: 15px;
  }
  
  .info-row {
    flex-direction: column;
    align-items: flex-start;
    gap: 5px;
  }
  
  .info-label {
    min-width: auto;
  }
  
  .topic-options {
    margin-left: 20px;
  }
}
</style>

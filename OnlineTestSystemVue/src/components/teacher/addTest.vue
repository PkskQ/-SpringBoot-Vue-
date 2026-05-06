<!-- 添加答题页面 -->
<template>
  <div class="add-test">
    <div class="add-test-container">
      <!-- 页面标题 -->
      <div class="page-header">
        <h2>添加答题</h2>
        <el-button type="primary" @click="goBack">返回</el-button>
      </div>

      <!-- 答题信息表单 -->
      <el-form :model="form" label-width="120px" class="test-form">
        <el-row :gutter="20">
          <el-col :span="11">
            <el-form-item label="测试名称">
              <el-input v-model="form.source" placeholder="请输入测试名称"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="11">
            <el-form-item label="测试类型">
              <el-input v-model="form.type"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="11">
            <el-form-item label="年级">
              <el-input v-model="form.grade" placeholder="请输入年级"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="11">
            <el-form-item label="专业">
              <el-input v-model="form.major" placeholder="请输入专业"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="11">
            <el-form-item label="学院">
              <el-input v-model="form.institute" placeholder="请输入学院"></el-input>
            </el-form-item>
          </el-col>
          <el-col :span="11">
            <el-form-item label="班级">
              <el-input v-model="form.class" placeholder="请输入班级"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="11">
            <el-form-item label="测试日期">
                <el-date-picker
                    placeholder="选择日期"
                    v-model="form.testDate"
                    style="width: 100%"
                    value-format="yyyy-MM-dd"
                ></el-date-picker>
            </el-form-item>
          </el-col>
          <el-col :span="11">
            <el-form-item label="测试时长">
              <el-input v-model="form.totalTime" placeholder="单位：分钟"></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="22">
            <el-form-item label="测试描述">
              <el-input
                v-model="form.description"
                type="textarea"
                rows="3"
                placeholder="请输入测试描述"
              ></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="22">
            <el-form-item label="测试提示">
              <el-input
                v-model="form.tips"
                type="textarea"
                rows="3"
                placeholder="请输入测试提示"
              ></el-input>
            </el-form-item>
          </el-col>
        </el-row>

        <!-- 操作按钮 -->
        <el-row :gutter="20">
          <el-col :span="22" style="text-align: center;">
            <el-button type="primary" @click="addTest">添加测试</el-button>
            <el-button @click="resetForm">重置</el-button>
          </el-col>
        </el-row>
      </el-form>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      form: {
        //表单数据初始化
        source: null,
        description: null,
        institute: null,
        major: null,
        grade: null,
        class: null,
        testDate: null,
        totalTime: null,
        totalScore: null,
        type: null,
        tips: null,
        paperId: null,
      },
    };
  },
  methods: {
    goBack() {
      this.$router.push("/selectTest");
    },
    addTest() {
      if (this.form.source == null || this.form.source == "") {
        this.$message({
          message: "测试名称不能为空",
          type: "error",
        });
        return;
      }
      if (this.form.testDate == null || this.form.testDate == "") {
        this.$message({
          message: "测试日期不能为空",
          type: "error",
        });
        return;
      }
      if (this.form.totalTime == null || this.form.totalTime == "") {
        this.$message({
          message: "答题时长不能为空",
          type: "error",
        });
        return;
      }
      if (this.form.type == null || this.form.type == "") {
        this.$message({
          message: "答题类型不能为空",
          type: "error",
        });
        return;
      }

      this.$axios(`/api/testManagePaperId`).then((res) => {
        this.form.paperId = res.data.data.paperId + 1; //实现paperId自增1
        this.$axios({
            url: "/api/test",
            method: "post",
            data: {
                ...this.form,
            },
        }).then((res) => {
            if (res.data.code == 200) {
                this.$message({
                    message: "数据添加成功",
                    type: "success",
                });
                this.$router.push({ path: "/selectTest" });
            }
        });
      });
    },
    resetForm() {
      this.form = {
        source: null,
        description: null,
        institute: null,
        major: null,
        grade: null,
        class: null,
        testDate: null,
        totalTime: null,
        totalScore: null,
        type: null,
        tips: null,
        paperId: null,
      };
    },
  },
};
</script>

<style scoped>
.add-test {
  padding: 20px;
  background: #f5f7fa;
  min-height: 100vh;
}

.add-test-container {
  background: white;
  border-radius: 8px;
  padding: 30px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  max-width: 800px;
  margin: 0 auto;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
  padding-bottom: 20px;
  border-bottom: 1px solid #e4e7ed;
}

.page-header h2 {
  margin: 0;
  color: #303133;
  font-size: 20px;
  font-weight: 600;
}

.test-form {
  padding: 10px 0;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .add-test {
    padding: 10px;
  }
  
  .add-test-container {
    padding: 20px;
  }
  
  .page-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 15px;
  }
  
  .el-row {
    flex-direction: column;
  }
  
  .el-col {
    width: 100% !important;
    margin-bottom: 15px;
  }
}
</style>

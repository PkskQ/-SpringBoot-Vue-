<!-- 答题管理页面 -->
<template>
  <div class="select-test">
    <div class="select-test-container">
      <!-- 页面标题 -->
      <div class="page-header">
        <h2>答题管理</h2>
        <div class="header-actions">
          <el-button type="primary" icon="el-icon-circle-plus-outline" @click="goToAddTest">
            添加答题
          </el-button>
          <el-button type="text" @click="refreshRecentTests">刷新</el-button>
        </div>
      </div>

      <!-- 搜索条件 -->
      <div class="search-container">
        <el-form :inline="true" :model="condition" class="search-form">
          <el-form-item label="测试名称">
            <el-input
              v-model="condition.source"
              placeholder="请输入测试名称"
              clearable
              style="width: 200px"
              @keyup.enter.native="getTestInfo"
            />
          </el-form-item>
          <el-form-item label="年级">
            <el-input
              v-model="condition.grade"
              placeholder="请输入年级"
              clearable
              style="width: 150px"
              @keyup.enter.native="getTestInfo"
            />
          </el-form-item>
          <el-form-item label="班级">
            <el-input
              v-model="condition.class"
              placeholder="请输入班级"
              clearable
              style="width: 150px"
              @keyup.enter.native="getTestInfo"
            />
          </el-form-item>
          <el-form-item>
            <el-button type="primary" icon="el-icon-search" @click="getTestInfo">
              搜索
            </el-button>
          </el-form-item>
        </el-form>
      </div>

      <!-- 测试列表 -->
      <div class="test-list">
        <el-table
          v-loading="loading"
          :data="pagination.records"
          style="width: 100%"
          border
          @selection-change="handleSelectionChange"
        >
          <el-table-column type="selection" width="55" />
          <el-table-column prop="testCode" label="答题编号" width="120" align="center" />
          <el-table-column prop="source" label="答题名称" width="200" align="center" />
          <el-table-column prop="testDate" label="答题日期" width="150" align="center" />
          <el-table-column prop="grade" label="年级" width="100" align="center" />
          <el-table-column prop="major" label="专业" width="150" align="center" />
          <el-table-column prop="institute" label="学院" width="150" align="center" />
          <el-table-column prop="totalTime" label="答题时长" width="100" align="center" />
          <el-table-column prop="totalScore" label="总分" width="80" align="center" />
          <el-table-column label="操作" width="180" align="center">
            <template slot-scope="scope">
              <el-button
                size="mini"
                type="text"
                icon="el-icon-view"
                @click="getTestDetail(scope.row.testCode, scope.row.paperId)"
              >试题详情</el-button>
              <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                @click="edit(scope.row.testCode)"
              >编辑</el-button>
              <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                @click="deleteRecord(scope.row)"
              >删除</el-button>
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

      <!-- 编辑答题对话框 -->
      <el-dialog
        title="编辑答题信息"
        :visible.sync="dialogVisible"
        width="800px"
        destroy-on-close
      >
        <el-form :model="form" label-width="100px" class="dialog-form">
          <el-row :gutter="20">
            <el-col :span="11">
              <el-form-item label="测试名称">
                <el-input v-model="form.source"></el-input>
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
                <el-input v-model="form.grade"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="11">
              <el-form-item label="专业">
                <el-input v-model="form.major"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="11">
              <el-form-item label="学院">
                <el-input v-model="form.institute"></el-input>
              </el-form-item>
            </el-col>
            <el-col :span="11">
              <el-form-item label="班级">
                <el-input v-model="form.class"></el-input>
              </el-form-item>
            </el-col>
          </el-row>
          <el-row :gutter="20">
            <el-col :span="11">
              <el-form-item label="测试日期">
                <el-date-picker
                  type="date"
                  placeholder="选择日期"
                  v-model="form.testDate"
                  value-format="yyyy-MM-dd"
                  style="width: 100%"
                ></el-date-picker>
              </el-form-item>
            </el-col>
            <el-col :span="11">
              <el-form-item label="答题时长">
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
                ></el-input>
              </el-form-item>
            </el-col>
          </el-row>
        </el-form>
        <span slot="footer" class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="submitForm">确定</el-button>
        </span>
      </el-dialog>

      <!-- 答题详情对话框 -->
      <el-dialog
        title="答题详情"
        :visible.sync="showTestDetail"
        width="900px"
      >
        <div class="test-detail">
          <div class="detail-header">
            <template slot="title">
              <div class="title">
                <span>{{ testData.source }}</span
                ><i class="header-icon el-icon-info"></i>
                <span class="time"
                  >{{ score[0] + score[1] + score[2] }}分 /
                  {{ testData.totalTime }}分钟</span
                >
              </div>
            </template>
          </div>

          <el-tabs v-model="activeName" @tab-click="handleTabClick">
            <el-tab-pane label="选择题" name="0">
              <el-table
                :data="topic['1']"
                v-loading="loading"
                style="width: 100%"
                border
                @selection-change="handleSelectionChange"
              >
                <el-table-column type="index" width="50" />
                <el-table-column prop="question" label="题目" min-width="400" />
                <el-table-column prop="score" label="分值" width="80" align="center" />
                <el-table-column label="操作" width="100" align="center">
                  <template slot-scope="scope">
                    <el-button
                      size="mini"
                      type="text"
                      icon="el-icon-delete"
                      @click="deleteQuestion(1, scope.row.questionId)"
                    >删除</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-tab-pane>

            <el-tab-pane label="填空题" name="1">
              <el-table
                :data="topic['2']"
                v-loading="loading"
                style="width: 100%"
                border
                @selection-change="handleSelectionChange"
              >
                <el-table-column type="index" width="50" />
                <el-table-column prop="question" label="题目" min-width="400" />
                <el-table-column prop="score" label="分值" width="80" align="center" />
                <el-table-column label="操作" width="100" align="center">
                  <template slot-scope="scope">
                    <el-button
                      size="mini"
                      type="text"
                      icon="el-icon-delete"
                      @click="deleteQuestion(2, scope.row.questionId)"
                    >删除</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-tab-pane>

            <el-tab-pane label="判断题" name="2">
              <el-table
                :data="topic['3']"
                v-loading="loading"
                style="width: 100%"
                border
                @selection-change="handleSelectionChange"
              >
                <el-table-column type="index" width="50" />
                <el-table-column prop="question" label="题目" min-width="400" />
                <el-table-column prop="score" label="分值" width="80" align="center" />
                <el-table-column label="操作" width="100" align="center">
                  <template slot-scope="scope">
                    <el-button
                      size="mini"
                      type="text"
                      icon="el-icon-delete"
                      @click="deleteQuestion(3, scope.row.questionId)"
                    >删除</el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-tab-pane>
          </el-tabs>

          <div class="detail-actions">
            <el-button type="primary" @click="addQuestion">添加题目</el-button>
            <el-button @click="showTestDetail = false">关闭</el-button>
          </div>
        </div>
      </el-dialog>
    </div>
  </div>
</template>

<script>
export default {
  data() {
    return {
      dialogVisible: false,
      showTestDetail: false, //是否展示测试详情
      activeName: '0',  //默认打开序号
      topicCount: [],//每种类型题目的总数
      score: [],  //每种类型分数的总数
      testData: { //测试信息
        // source: null,
        // totalScore: null,
      },
      topic: {  //测试信息

      },
      testDetailCode: "",   // 当前查看试题详情中，测试编码code
      testDetailPaperId: "",    // 当前查看的试题详情中，试卷id
      loading: false,
      pagination: {
        current: 1,
        size: 10,
        total: 0,
        records: []
      },
      condition: {
        source: "",
        grade: "",
        class: "",
      },
      ids: [], // 选中的测试编号
      single: true,
      multiple: true,
      form: {
        source: '',
        type: '',
        grade: '',
        major: '',
        class: '',
        institute: '',
        testDate: '',
        totalTime: '',
        description: '',
        tips: '',
        paperId: '',
      },
    };
  },
  created() {
    this.getTestInfo();
  },
  methods: {
    /** 查询测试列表 */
    getList() {
      this.loading = true;
      this.getTestInfo();
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.pagination.current = 1;
      this.getTestInfo();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.testCode);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 批量删除操作 */
    handleDelete() {
      const testCodes = this.ids;
      this.$confirm('是否确认删除测试编号为"' + testCodes + '"的数据项？', '警告', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        // 批量删除逻辑
        this.$message.success("删除成功");
        this.getList();
      });
    },
    deleteQuestion(type, questionId) {
      // type: 1选择 2填空 3判断
      var paperId = this.testDetailPaperId;
      this.$confirm("确认从测试中移除该试题？")
        .then((_) => {
          this.$axios(`/api/paper/delete/${paperId}/${type}/${questionId}`).then(res => {
            this.getTestDetail(this.testDetailCode, paperId);
          })  
        })
        .catch((_) => {});
    },
    getTestDetail(testCode, paperId) {
      this.testDetailCode = testCode;
      this.testDetailPaperId = paperId;
      this.topicCount = [];
      this.score = [];
      this.testData = {},
      this.topic = {},

      this.showTestDetail = true;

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
    edit(testCode) {
      //编辑测试
      this.dialogVisible = true;
      this.$axios(`/api/test/${testCode}`).then((res) => {
        //根据测试id请求后台
        if (res.data.code == 200) {
          this.form = res.data.data;
        }
      });
    },
    goToAddTest() {
      this.$router.push("/addTest");
    },
    addQuestion() {
      this.showTestDetail = false;
      this.$nextTick(() => {
        this.$router.push({
          path: "/addAnswerChildren",
          query: { 
            paperId: this.testDetailPaperId, 
            testCode: this.testDetailCode,
            subject: this.testData.source
          }
        });
      });
    },
    submitForm() {
      if (this.form.source == null || this.form.source == "") {
        this.$message({
          message: "答题名称不能为空",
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
          message: "测试类型不能为空",
          type: "error",
        });
        return;
      }

      this.dialogVisible = false;
      
      this.$axios({
        url: "/api/test",
        method: "put",
        data: {
          ...this.form,
        },
      }).then((res) => {
        if (res.data.code == 200) {
          this.$message({
            message: "更新成功",
            type: "success",
          });
        }
        this.getTestInfo();
      }).catch((error) => {
        this.$message({
          message: "更新失败，请重试",
          type: "error",
        });
        console.error("更新失败:", error);
      });
    },
    deleteRecord(row) {
      this.$confirm(`确定删除测试"${row.source}"吗？删除后无法恢复!`, "警告", {
        confirmButtonText: "确定删除",
        cancelButtonText: "取消",
        type: "warning",
      })
        .then(() => {
          this.$axios({
            url: `/api/test/${row.testCode}`,
            method: "delete",
          }).then((res) => {
            if (res.data.code === 200) {
              this.$message.success("删除成功");
            this.getTestInfo();
            } else {
              this.$message.error(res.data.message || "删除失败");
            }
          }).catch(error => {
            this.$message.error("网络错误，请稍后重试");
          });
        })
        .catch(() => {
          this.$message.info("已取消删除");
        });
    },
    getTestInfo() {
      //分页查询所有测试信息
      this.loading = true;
      this.$axios(
        `/api/tests/${this.pagination.current}/${this.pagination.size}`
      )
        .then((res) => {
          this.pagination = res.data.data;
          this.loading = false;
        })
        .catch((error) => {
          this.loading = false;
        });
    },
    //改变当前记录条数
    handleSizeChange(val) {
      this.pagination.size = val;
      this.getTestInfo();
    },
    //改变当前页码，重新发送请求
    handleCurrentChange(val) {
      this.pagination.current = val;
      this.getTestInfo();
    },
    handleTabClick(tab, event) {
      console.log(tab, event);
    },
  },
};
</script>

<style scoped>
.select-test {
  padding: 20px;
  background: #f5f7fa;
  min-height: 100vh;
}

.select-test-container {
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

.header-actions {
  display: flex;
  gap: 10px;
}

.search-container {
  margin-bottom: 20px;
}

.search-form {
  display: flex;
  align-items: center;
  gap: 10px;
}

.test-list {
  margin-bottom: 20px;
}

.pagination-container {
  display: flex;
  justify-content: flex-end;
  margin-top: 20px;
}

.dialog-form {
  padding: 10px 0;
}

.test-detail {
  padding: 10px 0;
}

.detail-header {
  margin-bottom: 20px;
  padding-bottom: 10px;
  border-bottom: 1px solid #e4e7ed;
}

.title {
  display: flex;
  align-items: center;
  gap: 10px;
}

.title span:first-child {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
}

.header-icon {
  color: #409eff;
  font-size: 18px;
}

.time {
  font-size: 14px;
  color: #909399;
  margin-left: auto;
}

.detail-actions {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
  gap: 10px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .select-test {
    padding: 10px;
  }
  
  .select-test-container {
    padding: 15px;
  }
  
  .page-header {
    flex-direction: column;
    align-items: flex-start;
    gap: 10px;
  }
  
  .header-actions {
    width: 100%;
    justify-content: space-between;
  }
  
  .search-form {
    flex-direction: column;
    align-items: stretch;
  }
  
  .search-form .el-form-item {
    margin-bottom: 10px;
  }
  
  .search-form .el-input {
    width: 100% !important;
  }
}
</style>

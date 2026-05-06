<!-- 顶部信息栏 -->
<template>
    <header id="topbar">
        <el-dialog
            :append-to-body="true"
            style="z-index: 2028px"
            title="修改密码"
            :visible.sync="dialogVisible"
            width="30%"
        >
            <el-form
                status-icon
                ref="ruleForm2"
                label-width="100px"
                class="demo-ruleForm"
            >
                <el-form-item label="旧密码" prop="pass">
                    <el-input
                        type="password"
                        v-model="oldPsw"
                        autocomplete="off"
                    ></el-input>
                </el-form-item>
                <el-form-item label="新密码" prop="pass">
                    <el-input
                        type="password"
                        v-model="newPsw"
                        autocomplete="off"
                    ></el-input>
                </el-form-item>
                <el-form-item label="确认新密码" prop="checkPass">
                    <el-input
                        type="password"
                        v-model="confirmNewPsw"
                        autocomplete="off"
                    ></el-input>
                </el-form-item>
            </el-form>
            <span slot="footer" class="dialog-footer">
                <el-button @click="dialogVisible = false">取 消</el-button>
                <el-button type="primary" @click="resetPsw">确 定</el-button>
            </span>
        </el-dialog>

        <div class="ruoyi-header">
            <div class="header-left">
                <div class="logo-section">
                    <i class="el-icon-monitor" style="font-size: 28px; color: #409eff; margin-right: 8px;"></i>
                    <span class="system-title">线上答题系统</span>
                </div>
                <div class="menu-toggle" @click="toggle()">
                    <i class="el-icon-s-fold" style="font-size: 20px; color: #606266; cursor: pointer;"></i>
                </div>
            </div>
            <div class="header-right">
                <div class="header-actions">
                    <el-dropdown trigger="click" @command="handleCommand">
                        <div class="user-info">
                            <div class="user-avatar-icon">
                                <i class="el-icon-user-solid"></i>
                            </div>
                            <span class="user-name">{{ user.userName }}</span>
                            <i class="el-icon-arrow-down" style="margin-left: 5px; font-size: 12px;"></i>
                        </div>
                        <el-dropdown-menu slot="dropdown">
                            <el-dropdown-item command="profile" icon="el-icon-user">个人中心</el-dropdown-item>
                            <el-dropdown-item command="password" icon="el-icon-key" v-if="role == 0">修改密码</el-dropdown-item>
                            <el-dropdown-item command="logout" icon="el-icon-switch-button" divided>退出登录</el-dropdown-item>
                        </el-dropdown-menu>
                    </el-dropdown>
                </div>
            </div>
        </div>
    </header>
</template>

<script>
import { mapState, mapMutations } from "vuex";
export default {
    data() {
        return {
            login_flag: false,
            user: {
                //用户信息
                userName: null,
                userId: null,
            },
            dialogVisible: false,
            oldPsw: "",
            newPsw: "",
            confirmNewPsw: "",
            role: 0,
        };
    },
    created() {
        this.getUserInfo();

        this.role = this.$cookies.get("role");
    },
    computed: mapState(["flag", "menu"]),
    methods: {
        // 处理下拉菜单命令
        handleCommand(command) {
            switch (command) {
                case 'profile':
                    // 个人中心逻辑
                    this.$message.info('个人中心功能待开发');
                    break;
                case 'password':
                    this.dialogVisible = true;
                    break;
                case 'logout':
                    this.exit();
                    break;
            }
        },
        // 管理员重置密码
        resetPsw() {
            if (this.oldPsw == "") {
                this.$message("请输入旧密码");
                return;
            }
            if (this.newPsw == "") {
                this.$message("请输入新密码");
                return;
            }
            if (this.confirmNewPsw != this.newPsw) {
                this.$message("两次新密码不一致");
                return;
            }
            this.$axios(
                `/api/admin/resetPsw/${this.user.userId}/${this.oldPsw}/${this.newPsw}`
            ).then((res) => {
                let status = res.data.code;
                if (status == 200) {
                    if (res.data.data != true) {
                        this.$message(res.data.data);
                    } else {
                        // 修改成功
                        this.$message("修改成功");
                        this.dialogVisible = false;
                        this.oldPsw = "";
                        this.newPsw = "";
                        this.confirmNewPsw = "";
                    }
                }
            });
        },
        //显示、隐藏退出按钮
        showSetting() {
            this.login_flag = !this.login_flag;
        },
        //左侧栏放大缩小
        ...mapMutations(["toggle"]),
        getUserInfo() {
            //获取用户信息
            let userName = this.$cookies.get("cname");
            let userId = this.$cookies.get("cid");
            this.user.userName = userName;
            this.user.userId = userId;
        },
        index() {
            this.$router.push({ path: "/index" });
        },
        exit() {
            let role = this.$cookies.get("role");
            this.$router.push({ path: "/" }); //跳转到登录页面
            this.$cookies.remove("cname"); //清除cookie
            this.$cookies.remove("cid");
            this.$cookies.remove("role");
            this.$cookies.remove("rb_token"); //清除cookie
            this.$cookies.remove("rb_role");
            if (role == 0) {
                this.menu.pop();
            }
        },
    },
};
</script>

<style scoped>
.fade-enter-active,
.fade-leave-active {
    transition: opacity 0.5s;
}
.fade-enter, .fade-leave-to {
    opacity: 0;
}

#topbar {
    position: fixed;
    top: 0;
    left: 0;
    right: 0;
    z-index: 1000;
    background-color: #fff;
    border-bottom: 1px solid #e6e6e6;
    box-shadow: 0 1px 4px rgba(0, 21, 41, 0.08);
}

.ruoyi-header {
    display: flex;
    align-items: center;
    justify-content: space-between;
    height: 60px;
    padding: 0 16px;
    background-color: #fff;
}

.header-left {
    display: flex;
    align-items: center;
    gap: 16px;
}

.logo-section {
    display: flex;
    align-items: center;
    cursor: pointer;
}

.system-title {
    font-size: 20px;
    font-weight: 600;
    color: #303133;
    margin-left: 8px;
}

.menu-toggle {
    display: flex;
    align-items: center;
    padding: 8px;
    border-radius: 4px;
    transition: background-color 0.3s;
}

.menu-toggle:hover {
    background-color: #f5f7fa;
}

.header-right {
    display: flex;
    align-items: center;
}

.header-actions {
    display: flex;
    align-items: center;
}

.user-info {
    display: flex;
    align-items: center;
    padding: 8px 12px;
    border-radius: 4px;
    cursor: pointer;
    transition: background-color 0.3s;
}

.user-info:hover {
    background-color: #f5f7fa;
}

.user-avatar {
    width: 32px;
    height: 32px;
    border-radius: 50%;
    margin-right: 8px;
    border: 2px solid #e4e7ed;
}

.user-name {
    font-size: 14px;
    color: #303133;
    font-weight: 500;
}

/* Element UI 下拉菜单样式调整 */
.el-dropdown-menu {
    border-radius: 8px;
    border: 1px solid #e4e7ed;
    box-shadow: 0 6px 16px rgba(0, 0, 0, 0.08);
}

.el-dropdown-menu__item {
    padding: 12px 16px;
    font-size: 14px;
    color: #606266;
}

.el-dropdown-menu__item:hover {
    background-color: #f5f7fa;
    color: #409eff;
}

.el-dropdown-menu__item.is-divided {
    border-top: 1px solid #e4e7ed;
}

/* 对话框样式优化 */
.demo-ruleForm {
    padding: 16px 0;
}

.el-form-item {
    margin-bottom: 20px;
}

.el-input .el-input__inner {
    border-radius: 4px;
    border: 1px solid #dcdfe6;
    height: 40px;
}

.el-input .el-input__inner:focus {
    border-color: #409eff;
    box-shadow: 0 0 0 2px rgba(64, 158, 255, 0.2);
}

.dialog-footer {
    text-align: center;
    padding-top: 16px;
}

.dialog-footer .el-button {
    margin: 0 8px;
    border-radius: 4px;
}
</style>

<!-- 现代化用户登录界面 - 星空主题 -->
<template>
    <div id="login" class="login-container">
        <!-- 星空背景 -->
        <div class="starry-background">
            <div class="stars"></div>
            <div class="shooting-stars">
                <div class="shooting-star" v-for="n in 5" :key="n"></div>
            </div>
        </div>

        <!-- 主要内容区域 -->
        <div class="main-content">
            <!-- 系统Logo和标题 -->
            <div class="brand-section">
                <div class="brand-logo">
                    <img src="/static/img/login-system-icon.svg" alt="答题系统" class="logo-icon" />
                </div>
                <h1 class="brand-title">线上答题系统</h1>
                <p class="brand-subtitle">智能化学习测评平台</p>
            </div>

            <!-- 毛玻璃登录卡片 -->
            <div class="login-card">
                <div class="card-header">
                    <h2 class="login-title">账号登录</h2>
                    <p class="login-subtitle">欢迎使用线上答题系统</p>
                </div>

                <div class="card-body">
                    <el-form
                        :model="formLabelAlign"
                        class="login-form"
                        @submit.native.prevent="login"
                    >
                        <!-- 用户名输入框 -->
                        <div class="form-group">
                            <div class="input-wrapper">
                                <i class="input-icon el-icon-user"></i>
                                <el-input
                                    v-model.number="formLabelAlign.username"
                                    placeholder="请输入用户名"
                                    class="modern-input"
                                    clearable
                                    @keyup.enter.native="login"
                                />
                            </div>
                        </div>

                        <!-- 密码输入框 -->
                        <div class="form-group">
                            <div class="input-wrapper">
                                <i class="input-icon el-icon-lock"></i>
                                <el-input
                                    v-model="formLabelAlign.password"
                                    placeholder="请输入密码"
                                    type="password"
                                    class="modern-input"
                                    show-password
                                    clearable
                                    @keyup.enter.native="login"
                                />
                            </div>
                        </div>

                        <!-- 登录按钮 -->
                        <div class="form-group">
                            <button 
                                type="button" 
                                @click="login" 
                                class="login-button"
                                :class="{ loading: isLoading }"
                                :disabled="isLoading">
                                <span v-if="!isLoading" class="button-content">
                                    <i class="el-icon-right"></i>
                                    <span>登录</span>
                                </span>
                                <span v-else class="button-loading">
                                    <i class="el-icon-loading"></i>
                                    <span>登录中...</span>
                                </span>
                            </button>
                        </div>

                        <!-- 功能链接 -->
                        <div class="form-links">
                            <a href="javascript:;" class="forgot-password">
                                <i class="el-icon-question"></i>
                                忘记密码?
                            </a>
                        </div>
                    </el-form>
                </div>

                <!-- 装饰元素 -->
                <div class="card-decoration">
                    <div class="decoration-dot" v-for="n in 3" :key="n"></div>
                </div>
            </div>

            <!-- 页脚信息 -->
            <div class="footer-section">
                <p class="copyright">© 2026 线上答题系统 - 智能化学习测评平台</p>
            </div>
        </div>

        <!-- 浮动装饰粒子 -->
        <div class="floating-particles">
            <div class="particle" v-for="n in 20" :key="n" :style="getParticleStyle(n)"></div>
        </div>
    </div>
</template>

<script>
import { mapState } from "vuex";
export default {
    name: "login",
    data() {
        return {
            role: 2,
            labelPosition: "left",
            formLabelAlign: {
                username: "",
                password: "",
            },
            isLoading: false,
        };
    },
    methods: {
        //用户登录请求后台处理
        login() {
            if (
                this.formLabelAlign.username == undefined ||
                this.formLabelAlign.username == ""
            ) {
                this.$message({
                    message: "请输入用户名",
                    type: "warning"
                });
                return;
            }
            if (
                !/^\d+$/.test(this.formLabelAlign.username) ||
                this.formLabelAlign.username.toString().length > 10
            ) {
                this.$message({
                    message: "用户名有误",
                    type: "warning"
                });
                return;
            }
            if (this.formLabelAlign.password == "") {
                this.$message({
                    message: "请输入密码",
                    type: "warning"
                });
                return;
            }

            this.isLoading = true;
            
            this.$axios({
                url: `/api/login`,
                method: "post",
                data: {
                    ...this.formLabelAlign,
                },
            }).then((res) => {
                this.isLoading = false;
                let resData = res.data.data;
                if (resData != null) {
                    this.$message({
                        message: "登录成功",
                        type: "success"
                    });
                    
                    // 延迟跳转，让用户看到成功提示
                    setTimeout(() => {
                        switch (resData.role) {
                            case "0": //管理员
                                this.$cookies.set("cname", resData.adminName);
                                this.$cookies.set("cid", resData.adminId);
                                this.$cookies.set("role", 0);
                                this.$router.push({ path: "/index" }); //跳转到首页
                                break;
                            case "1": //教师
                                this.$cookies.set("cname", resData.teacherName);
                                this.$cookies.set("cid", resData.teacherId);
                                this.$cookies.set("role", 1);
                                this.$router.push({ path: "/index" }); //跳转到教师用户
                                break;
                            case "2": //学生
                                this.$cookies.set("cname", resData.studentName);
                                this.$cookies.set("cid", resData.studentId);
                                this.$router.push({ path: "/student" });
                                break;
                        }
                    }, 500);
                }
                if (resData == null) {
                    //错误提示
                    this.$message({
                        showClose: true,
                        type: "error",
                        message: "用户名或者密码错误",
                    });
                }
            }).catch((error) => {
                this.isLoading = false;
                this.$message({
                    type: "error",
                    message: "网络错误，请重试"
                });
            });
        },
        clickTag(key) {
            this.role = key;
        },
        // 生成粒子样式
        getParticleStyle(index) {
            const size = Math.random() * 6 + 2;
            const duration = Math.random() * 20 + 10;
            const delay = Math.random() * 10;
            const left = Math.random() * 100;
            const opacity = Math.random() * 0.8 + 0.2;
            
            return {
                '--size': `${size}px`,
                '--duration': `${duration}s`,
                '--delay': `${delay}s`,
                left: `${left}%`,
                opacity: opacity,
                animationDelay: `${delay}s`,
                animationDuration: `${duration}s`
            };
        },
    },
    computed: mapState(["userInfo"]),
    mounted() {},
};
</script>

<style lang="less" scoped>
/* 现代化登录页面 - 星空主题与毛玻璃拟态设计 */

* {
    box-sizing: border-box;
    margin: 0;
    padding: 0;
}

/* 主容器 */
.login-container {
    width: 100%;
    height: 100vh;
    position: relative;
    overflow: hidden;
    font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, 'Helvetica Neue', Arial, sans-serif;
}

/* 星空背景 */
.starry-background {
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background: linear-gradient(135deg, 
        #0c0c0c 0%,
        #1a1a2e 25%, 
        #16213e 50%, 
        #0f3460 75%, 
        #533483 100%);
    background-size: 400% 400%;
    animation: gradientShift 15s ease infinite;
}

@keyframes gradientShift {
    0%, 100% { background-position: 0% 50%; }
    50% { background-position: 100% 50%; }
}

/* 星星效果 */
.stars {
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background: 
        radial-gradient(2px 2px at 20px 30px, #eee, transparent),
        radial-gradient(2px 2px at 40px 70px, rgba(255,255,255,0.8), transparent),
        radial-gradient(1px 1px at 90px 40px, #fff, transparent),
        radial-gradient(1px 1px at 130px 80px, rgba(255,255,255,0.6), transparent),
        radial-gradient(2px 2px at 160px 30px, #ddd, transparent);
    background-repeat: repeat;
    background-size: 200px 100px;
    animation: sparkle 20s linear infinite;
}

@keyframes sparkle {
    from { transform: translateX(0); }
    to { transform: translateX(-200px); }
}

/* 流星效果 */
.shooting-stars {
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
}

.shooting-star {
    position: absolute;
    height: 2px;
    background: linear-gradient(45deg, #fff, transparent);
    animation: shootingStar 3s linear infinite;
}

.shooting-star:nth-child(1) {
    top: 20%;
    left: 10%;
    width: 100px;
    animation-delay: 0s;
}

.shooting-star:nth-child(2) {
    top: 40%;
    left: 30%;
    width: 80px;
    animation-delay: 1s;
}

.shooting-star:nth-child(3) {
    top: 60%;
    left: 50%;
    width: 120px;
    animation-delay: 2s;
}

.shooting-star:nth-child(4) {
    top: 80%;
    left: 70%;
    width: 90px;
    animation-delay: 1.5s;
}

.shooting-star:nth-child(5) {
    top: 10%;
    left: 80%;
    width: 110px;
    animation-delay: 0.5s;
}

@keyframes shootingStar {
    0% {
        transform: translateX(-100px) translateY(0px);
        opacity: 0;
    }
    10% {
        opacity: 1;
    }
    90% {
        opacity: 1;
    }
    100% {
        transform: translateX(300px) translateY(200px);
        opacity: 0;
    }
}

/* 主要内容区域 */
.main-content {
    position: relative;
    z-index: 10;
    display: flex;
    flex-direction: column;
    justify-content: center;
    align-items: center;
    min-height: 100vh;
    padding: 20px;
}

/* 品牌区域 */
.brand-section {
    text-align: center;
    margin-bottom: 40px;
    animation: slideInDown 1s ease-out;
}

@keyframes slideInDown {
    from {
        opacity: 0;
        transform: translateY(-50px);
    }
    to {
        opacity: 1;
        transform: translateY(0);
    }
}

.brand-logo {
    margin-bottom: 20px;
}

.logo-icon {
    width: 80px;
    height: 80px;
    filter: 
        drop-shadow(0 10px 20px rgba(0, 0, 0, 0.3))
        drop-shadow(0 0 20px rgba(102, 126, 234, 0.5))
        drop-shadow(0 0 40px rgba(118, 75, 162, 0.3));
    animation: logoFloat 6s ease-in-out infinite, logoGlow 4s ease-in-out infinite alternate;
    transition: all 0.3s ease;
}

.logo-icon:hover {
    transform: scale(1.05) translateY(-5px);
    filter: 
        drop-shadow(0 15px 30px rgba(0, 0, 0, 0.4))
        drop-shadow(0 0 30px rgba(102, 126, 234, 0.8))
        drop-shadow(0 0 60px rgba(118, 75, 162, 0.5));
}

@keyframes logoFloat {
    0%, 100% { transform: translateY(0px); }
    50% { transform: translateY(-10px); }
}

@keyframes logoGlow {
    0% { 
        filter: 
            drop-shadow(0 10px 20px rgba(0, 0, 0, 0.3))
            drop-shadow(0 0 20px rgba(102, 126, 234, 0.5))
            drop-shadow(0 0 40px rgba(118, 75, 162, 0.3));
    }
    100% { 
        filter: 
            drop-shadow(0 10px 20px rgba(0, 0, 0, 0.3))
            drop-shadow(0 0 30px rgba(102, 126, 234, 0.8))
            drop-shadow(0 0 60px rgba(118, 75, 162, 0.6));
    }
}

.brand-title {
    font-size: 3.2rem;
    font-weight: 800;
    margin: 0 0 12px 0;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 25%, #f093fb 50%, #f5576c 75%, #667eea 100%);
    background-size: 300% 300%;
    -webkit-background-clip: text;
    -webkit-text-fill-color: transparent;
    background-clip: text;
    text-shadow: 0 5px 15px rgba(102, 126, 234, 0.3);
    letter-spacing: 2px;
    animation: gradientText 8s ease infinite;
}

@keyframes gradientText {
    0%, 100% { background-position: 0% 50%; }
    50% { background-position: 100% 50%; }
}

.brand-subtitle {
    font-size: 1.15rem;
    color: rgba(255, 255, 255, 0.85);
    font-weight: 400;
    letter-spacing: 3px;
    text-transform: uppercase;
    position: relative;
    display: inline-block;
}

.brand-subtitle::after {
    content: '';
    position: absolute;
    bottom: -8px;
    left: 50%;
    transform: translateX(-50%);
    width: 60px;
    height: 2px;
    background: linear-gradient(90deg, transparent, rgba(255, 255, 255, 0.6), transparent);
}

/* 毛玻璃登录卡片 */
.login-card {
    position: relative;
    width: 100%;
    max-width: 420px;
    background: rgba(255, 255, 255, 0.1);
    backdrop-filter: blur(20px);
    border-radius: 24px;
    border: 1px solid rgba(255, 255, 255, 0.2);
    box-shadow: 
        0 25px 45px rgba(0, 0, 0, 0.2),
        inset 0 1px 0 rgba(255, 255, 255, 0.4),
        inset 0 -1px 0 rgba(255, 255, 255, 0.1);
    padding: 40px 35px;
    animation: slideInUp 1s ease-out 0.3s both;
    overflow: hidden;
}

@keyframes slideInUp {
    from {
        opacity: 0;
        transform: translateY(50px);
    }
    to {
        opacity: 1;
        transform: translateY(0);
    }
}

.login-card::before {
    content: '';
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    background: linear-gradient(135deg, 
        rgba(255, 255, 255, 0.1) 0%, 
        rgba(255, 255, 255, 0.05) 50%, 
        rgba(255, 255, 255, 0.1) 100%);
    border-radius: 24px;
    z-index: -1;
}

/* 卡片头部 */
.card-header {
    text-align: center;
    margin-bottom: 35px;
}

.login-title {
    font-size: 2rem;
    font-weight: 700;
    color: #fff;
    margin: 0 0 8px 0;
    text-shadow: 0 2px 10px rgba(0, 0, 0, 0.3);
}

.login-subtitle {
    font-size: 0.95rem;
    color: rgba(255, 255, 255, 0.8);
    margin: 0;
    font-weight: 300;
}

/* 表单样式 */
.login-form {
    width: 100%;
}

.form-group {
    margin-bottom: 25px;
}

.input-wrapper {
    position: relative;
    display: flex;
    align-items: center;
}

.input-icon {
    position: absolute;
    left: 18px;
    color: rgba(255, 255, 255, 0.8);
    font-size: 18px;
    z-index: 3;
    transition: all 0.3s ease;
}

/* Element UI 输入框重写 */
::v-deep .modern-input .el-input__inner {
    background: rgba(255, 255, 255, 0.1);
    border: 2px solid rgba(255, 255, 255, 0.2);
    border-radius: 16px;
    padding: 16px 20px 16px 50px;
    color: #fff;
    font-size: 16px;
    font-weight: 500;
    backdrop-filter: blur(10px);
    transition: all 0.3s ease;
    box-shadow: inset 0 2px 10px rgba(0, 0, 0, 0.1);
}

::v-deep .modern-input .el-input__inner::placeholder {
    color: rgba(255, 255, 255, 0.6);
    font-weight: 400;
}

::v-deep .modern-input .el-input__inner:focus {
    border-color: rgba(255, 255, 255, 0.5);
    background: rgba(255, 255, 255, 0.15);
    box-shadow: 
        inset 0 2px 10px rgba(0, 0, 0, 0.1),
        0 0 0 4px rgba(255, 255, 255, 0.1);
}

::v-deep .modern-input .el-input__inner:hover {
    border-color: rgba(255, 255, 255, 0.3);
    background: rgba(255, 255, 255, 0.12);
}

::v-deep .modern-input .el-input__suffix {
    right: 18px;
}

::v-deep .modern-input .el-input__suffix .el-input__icon {
    color: rgba(255, 255, 255, 0.8);
    transition: all 0.3s ease;
}

::v-deep .modern-input .el-input__suffix .el-input__icon:hover {
    color: rgba(255, 255, 255, 1);
}

/* 登录按钮 - 现代化渐变 */
.login-button {
    width: 100%;
    background: linear-gradient(135deg, #667eea 0%, #764ba2 50%, #f093fb 100%);
    background-size: 200% 200%;
    border: none;
    border-radius: 16px;
    padding: 16px 30px;
    color: #fff;
    font-size: 16px;
    font-weight: 600;
    cursor: pointer;
    transition: all 0.3s ease;
    box-shadow: 
        0 10px 25px rgba(102, 126, 234, 0.4),
        0 4px 10px rgba(118, 75, 162, 0.3),
        inset 0 1px 0 rgba(255, 255, 255, 0.3);
    position: relative;
    overflow: hidden;
    animation: buttonGradient 3s ease infinite;
}

@keyframes buttonGradient {
    0%, 100% { background-position: 0% 50%; }
    50% { background-position: 100% 50%; }
}

.login-button::before {
    content: '';
    position: absolute;
    top: 0;
    left: -100%;
    width: 100%;
    height: 100%;
    background: linear-gradient(90deg, transparent, rgba(255, 255, 255, 0.2), transparent);
    transition: left 0.5s ease;
}

.login-button:hover::before {
    left: 100%;
}

.login-button:hover {
    transform: translateY(-2px);
    box-shadow: 
        0 15px 30px rgba(102, 126, 234, 0.4),
        inset 0 1px 0 rgba(255, 255, 255, 0.3);
}

.login-button:active {
    transform: translateY(0);
}

.login-button:disabled {
    opacity: 0.8;
    cursor: not-allowed;
    transform: none;
}

.button-content,
.button-loading {
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 8px;
}

.button-loading i {
    animation: spin 1s linear infinite;
}

@keyframes spin {
    from { transform: rotate(0deg); }
    to { transform: rotate(360deg); }
}

/* 功能链接 */
.form-links {
    text-align: center;
    margin-top: 20px;
}

.forgot-password {
    color: rgba(255, 255, 255, 0.8);
    text-decoration: none;
    font-size: 14px;
    font-weight: 500;
    display: inline-flex;
    align-items: center;
    gap: 5px;
    transition: all 0.3s ease;
}

.forgot-password:hover {
    color: #fff;
    text-shadow: 0 0 10px rgba(255, 255, 255, 0.5);
}

/* 装饰元素 */
.card-decoration {
    position: absolute;
    top: 20px;
    right: 20px;
    display: flex;
    gap: 8px;
}

.decoration-dot {
    width: 8px;
    height: 8px;
    border-radius: 50%;
    background: rgba(255, 255, 255, 0.3);
    animation: pulse 2s ease-in-out infinite;
}

.decoration-dot:nth-child(1) { animation-delay: 0s; }
.decoration-dot:nth-child(2) { animation-delay: 0.3s; }
.decoration-dot:nth-child(3) { animation-delay: 0.6s; }

@keyframes pulse {
    0%, 100% {
        opacity: 0.3;
        transform: scale(1);
    }
    50% {
        opacity: 1;
        transform: scale(1.2);
    }
}

/* 页脚 */
.footer-section {
    margin-top: 40px;
    text-align: center;
    animation: fadeIn 1s ease-out 0.6s both;
}

@keyframes fadeIn {
    from { opacity: 0; }
    to { opacity: 1; }
}

.copyright {
    color: rgba(255, 255, 255, 0.7);
    font-size: 13px;
    font-weight: 400;
    margin: 0;
    letter-spacing: 1px;
    padding: 10px 20px;
    background: rgba(255, 255, 255, 0.08);
    border-radius: 20px;
    backdrop-filter: blur(10px);
    border: 1px solid rgba(255, 255, 255, 0.1);
    display: inline-block;
}

/* 浮动装饰粒子 */
.floating-particles {
    position: absolute;
    top: 0;
    left: 0;
    width: 100%;
    height: 100%;
    pointer-events: none;
    z-index: 5;
}

.particle {
    position: absolute;
    width: var(--size, 4px);
    height: var(--size, 4px);
    background: rgba(255, 255, 255, 0.6);
    border-radius: 50%;
    animation: particleFloat var(--duration, 15s) linear infinite;
}

@keyframes particleFloat {
    0% {
        transform: translateY(100vh) rotate(0deg);
        opacity: 0;
    }
    10% {
        opacity: 1;
    }
    90% {
        opacity: 1;
    }
    100% {
        transform: translateY(-100px) rotate(360deg);
        opacity: 0;
    }
}

/* 响应式设计 */
@media (max-width: 768px) {
    .main-content {
        padding: 15px;
    }
    
    .brand-title {
        font-size: 2.2rem;
    }
    
    .brand-subtitle {
        font-size: 1rem;
    }
    
    .login-card {
        max-width: 100%;
        padding: 30px 25px;
    }
    
    .login-title {
        font-size: 1.6rem;
    }
    
    .logo-icon {
        width: 60px;
        height: 60px;
    }
}

@media (max-width: 480px) {
    .brand-title {
        font-size: 1.8rem;
    }
    
    .brand-subtitle {
        font-size: 0.9rem;
    }
    
    .login-card {
        padding: 25px 20px;
        border-radius: 20px;
    }
    
    .login-title {
        font-size: 1.4rem;
    }
    
    ::v-deep .modern-input .el-input__inner {
        padding: 14px 18px 14px 45px;
        font-size: 15px;
    }
    
    .input-icon {
        left: 15px;
        font-size: 16px;
    }
    
    .login-button {
        padding: 14px 25px;
        font-size: 15px;
    }
}

/* 消息提示样式优化 */
::v-deep .el-message {
    backdrop-filter: blur(10px);
    background: rgba(255, 255, 255, 0.9) !important;
    border-radius: 12px !important;
    box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2) !important;
}

::v-deep .el-message.el-message--success {
    background: rgba(103, 194, 58, 0.9) !important;
    color: #fff !important;
}

::v-deep .el-message.el-message--warning {
    background: rgba(230, 162, 60, 0.9) !important;
    color: #fff !important;
}

::v-deep .el-message.el-message--error {
    background: rgba(245, 108, 108, 0.9) !important;
    color: #fff !important;
}
</style>

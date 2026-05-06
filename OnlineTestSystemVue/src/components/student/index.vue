<!--学生答题首页-->
<template>
    <div id="student">
        <!-- 现代化导航栏 -->
        <nav class="modern-navbar">
            <div class="nav-container">
                <!-- Logo 区域 -->
                <div class="nav-brand">
                    <div class="brand-icon">
                        <img src="/static/img/Testsystem-icon.svg" alt="答题系统" onerror="this.style.display='none'; this.nextElementSibling.style.display='flex';" />
                        <div class="icon-fallback" style="display:none;">
                            <i class="el-icon-document"></i>
                        </div>
                    </div>
                    <h1 class="brand-title">线上答题系统</h1>
                </div>

                <!-- 导航菜单 -->
                <ul class="nav-menu">
                    <li class="nav-item">
                        <a href="javascript:;" @click="answer()" class="nav-link">
                            <i class="nav-icon el-icon-monitor"></i>
                            <span class="nav-text">答题中心</span>
                        </a>
                    </li>
                    <li class="nav-item">
                        <a href="javascript:;" @click="practice()" class="nav-link">
                            <i class="nav-icon el-icon-edit-outline"></i>
                            <span class="nav-text">试卷练习</span>
                        </a>
                    </li>
                    <li class="nav-item">
                        <router-link to="/scoreTable" class="nav-link">
                            <i class="nav-icon el-icon-trophy-1"></i>
                            <span class="nav-text">我的分数</span>
                        </router-link>
                    </li>
                    <li class="nav-item">
                        <router-link to="/message" class="nav-link">
                            <i class="nav-icon el-icon-chat-line-round"></i>
                            <span class="nav-text">交流区</span>
                        </router-link>
                    </li>
                </ul>

                <!-- 用户区域 -->
                <div class="nav-user" @mouseenter="flag = true" @mouseleave="flag = false">
                    <div class="user-profile">
                        <el-avatar
                            class="user-avatar"
                            :size="42"
                            :src="require('@/assets/img/avatar.jpg')"
                        ></el-avatar>
                        <div class="user-info">
                            <span class="user-name">{{ user.userName }}</span>
                            <span class="user-role">学生</span>
                        </div>
                        <i class="el-icon-arrow-down user-dropdown-icon" :class="{ active: flag }"></i>
                    </div>
                    
                    <!-- 下拉菜单 -->
                    <transition name="dropdown">
                        <div class="user-dropdown" v-show="flag">
                            <div class="dropdown-item" @click="manage()">
                                <i class="el-icon-key"></i>
                                <span>修改密码</span>
                            </div>
                            <div class="dropdown-divider"></div>
                            <div class="dropdown-item logout" @click="exit()">
                                <i class="el-icon-switch-button"></i>
                                <span>退出登录</span>
                            </div>
                        </div>
                    </transition>
                </div>

                <!-- 移动端菜单按钮 -->
                <div class="mobile-menu-btn" @click="toggleMobileMenu">
                    <span class="menu-line" :class="{ active: mobileMenuOpen }"></span>
                    <span class="menu-line" :class="{ active: mobileMenuOpen }"></span>
                    <span class="menu-line" :class="{ active: mobileMenuOpen }"></span>
                </div>
            </div>

            <!-- 移动端菜单 -->
            <transition name="mobile-menu">
                <div class="mobile-nav" v-show="mobileMenuOpen">
                    <ul class="mobile-menu-list">
                        <li class="mobile-menu-item">
                            <a href="javascript:;" @click="answer(); toggleMobileMenu()" class="mobile-nav-link">
                                <i class="nav-icon el-icon-monitor"></i>
                                <span>答题中心</span>
                            </a>
                        </li>
                        <li class="mobile-menu-item">
                            <a href="javascript:;" @click="practice(); toggleMobileMenu()" class="mobile-nav-link">
                                <i class="nav-icon el-icon-edit-outline"></i>
                                <span>试卷练习</span>
                            </a>
                        </li>
                        <li class="mobile-menu-item">
                            <router-link to="/scoreTable" @click.native="toggleMobileMenu" class="mobile-nav-link">
                                <i class="nav-icon el-icon-trophy-1"></i>
                                <span>我的分数</span>
                            </router-link>
                        </li>
                        <li class="mobile-menu-item">
                            <router-link to="/message" @click.native="toggleMobileMenu" class="mobile-nav-link">
                                <i class="nav-icon el-icon-chat-line-round"></i>
                                <span>交流区</span>
                            </router-link>
                        </li>
                    </ul>
                </div>
            </transition>
        </nav>
        <!--路由区域-->
        <div class="main">
            <router-view></router-view>
        </div>
        <v-footer></v-footer>
    </div>
</template>

<script>
import myFooter from "@/components/student/myFooter";
import { mapState } from "vuex";
export default {
    components: {
        "v-footer": myFooter,
    },
    data() {
        return {
            flag: false,
            user: {},
            mobileMenuOpen: false,
        };
    },
    created() {
        this.userInfo();
    },
    methods: {
        exit() {
            //退出登录
            this.$router.push({ path: "/" }); //跳转到登录页面
            this.$cookies.remove("cname"); //清除cookie
            this.$cookies.remove("cid");
            this.$cookies.remove("rb_token"); //清除cookie
            this.$cookies.remove("rb_role");
        },
        manage() {
            //跳转到修改密码页面
            this.$router.push({ path: "/manager" });
        },
        userInfo() {
            let studentName = this.$cookies.get("cname");
            let studentId = this.$cookies.get("cid");
            console.log(`studentId${studentId}`);
            console.log(`studentName ${studentName}`);
            this.user.userName = studentName;
            this.user.studentId = studentId;
        },
        practice() {
            //跳转练习模式
            let isPractice = true;
            this.$store.commit("practice", isPractice);
            this.$router.push({ path: "/startTest" });
        },
        answer() {
            //跳转答题模式
            let isPractice = false;
            this.$store.commit("practice", isPractice);
            this.$router.push({ path: "/startTest" });
        },
        toggleMobileMenu() {
            //切换移动端菜单显示状态
            this.mobileMenuOpen = !this.mobileMenuOpen;
        },
    },
    computed: mapState(["isPractice"]),
};
</script>

<style scoped>
/* 现代化导航栏样式 - Material Design 3.0 风格 */

:root {
  --primary-color: #409EFF;
  --primary-dark: #337ECC;
  --primary-light: #66B3FF;
  --secondary-color: #67C23A;
  --success-color: #67C23A;
  --warning-color: #E6A23C;
  --danger-color: #F56C6C;
  --text-primary: #303133;
  --text-regular: #606266;
  --text-secondary: #909399;
  --text-placeholder: #C0C4CC;
  --border-light: #DCDFE6;
  --border-lighter: #E4E7ED;
  --border-extra-light: #F2F6FC;
  --background-color: #FFFFFF;
  --shadow-light: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
  --shadow-base: 0 2px 4px rgba(0, 0, 0, 0.12), 0 0 6px rgba(0, 0, 0, 0.04);
  --shadow-dark: 0 4px 8px rgba(0, 0, 0, 0.12), 0 2px 4px rgba(0, 0, 0, 0.08);
}

#student {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', 'Roboto', 'Oxygen', 'Ubuntu', 'Cantarell', sans-serif;
}

/* 导航栏主容器 */
.modern-navbar {
  position: sticky;
  top: 0;
  z-index: 1000;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(20px);
  box-shadow: 0 2px 20px rgba(0, 0, 0, 0.1);
  border-bottom: 1px solid rgba(0, 0, 0, 0.08);
}

.nav-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 2rem;
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 70px;
}

/* Logo 区域 */
.nav-brand {
  display: flex;
  align-items: center;
  gap: 12px;
  cursor: pointer;
  transition: transform 0.3s ease;
}

.nav-brand:hover {
  transform: translateY(-2px);
}

.brand-icon {
  width: 42px;
  height: 42px;
  border-radius: 12px;
  background: rgba(64, 158, 255, 0.1);
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.3s ease;
  backdrop-filter: blur(10px);
}

.brand-icon:hover {
  background: rgba(64, 158, 255, 0.15);
  transform: scale(1.05);
}

.brand-icon img {
  width: 32px;
  height: 32px;
  filter: drop-shadow(0 2px 4px rgba(0, 0, 0, 0.1));
}

.icon-fallback {
  width: 32px;
  height: 32px;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #409EFF;
  font-size: 24px;
}

.brand-title {
  font-size: 1.5rem;
  font-weight: 700;
  margin: 0;
  background: linear-gradient(45deg, #409EFF, #67C23A);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
  letter-spacing: -0.5px;
}

/* 导航菜单 */
.nav-menu {
  display: flex;
  list-style: none;
  margin: 0;
  padding: 0;
  gap: 8px;
}

.nav-item {
  position: relative;
}

.nav-link {
  display: flex;
  align-items: center;
  gap: 8px;
  padding: 12px 20px;
  border-radius: 12px;
  color: var(--text-regular);
  text-decoration: none;
  font-weight: 500;
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
  position: relative;
  overflow: hidden;
}

.nav-link::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: linear-gradient(135deg, rgba(64, 158, 255, 0.1), rgba(103, 194, 58, 0.1));
  border-radius: 12px;
  opacity: 0;
  transition: opacity 0.3s ease;
}

.nav-link:hover::before,
.nav-link.router-link-active::before {
  opacity: 1;
}

.nav-link:hover {
  color: var(--primary-color);
  transform: translateY(-2px);
  box-shadow: 0 8px 25px rgba(64, 158, 255, 0.2);
}

.nav-link.router-link-active {
  color: var(--primary-color);
  background: rgba(64, 158, 255, 0.1);
  box-shadow: 0 4px 15px rgba(64, 158, 255, 0.2);
}

.nav-icon {
  font-size: 18px;
  transition: transform 0.3s ease;
}

.nav-link:hover .nav-icon {
  transform: scale(1.1);
}

.nav-text {
  font-size: 15px;
  font-weight: 500;
}

/* 用户区域 */
.nav-user {
  position: relative;
}

.user-profile {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 8px 16px;
  border-radius: 50px;
  cursor: pointer;
  transition: all 0.3s ease;
  background: rgba(0, 0, 0, 0.05);
  border: 1px solid rgba(0, 0, 0, 0.1);
}

.user-profile:hover {
  background: rgba(64, 158, 255, 0.1);
  transform: translateY(-2px);
  box-shadow: 0 8px 25px rgba(64, 158, 255, 0.15);
}

.user-avatar {
  border: 2px solid rgba(64, 158, 255, 0.3);
  transition: all 0.3s ease;
}

.user-profile:hover .user-avatar {
  border-color: rgba(64, 158, 255, 0.6);
  transform: scale(1.05);
}

.user-info {
  display: flex;
  flex-direction: column;
  gap: 2px;
}

.user-name {
  font-size: 14px;
  font-weight: 600;
  color: var(--text-primary);
  line-height: 1.2;
}

.user-role {
  font-size: 12px;
  color: var(--text-secondary);
  line-height: 1.2;
}

.user-dropdown-icon {
  font-size: 14px;
  color: var(--text-regular);
  transition: all 0.3s ease;
}

.user-dropdown-icon.active {
  transform: rotate(180deg);
  color: var(--primary-color);
}

/* 用户下拉菜单 */
.user-dropdown {
  position: absolute;
  top: calc(100% + 8px);
  right: 0;
  min-width: 200px;
  background: white;
  border-radius: 16px;
  box-shadow: 0 20px 40px rgba(0, 0, 0, 0.15);
  border: 1px solid var(--border-extra-light);
  overflow: hidden;
  backdrop-filter: blur(20px);
}

.dropdown-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 16px 20px;
  cursor: pointer;
  transition: all 0.2s ease;
  color: var(--text-primary);
  font-size: 14px;
  font-weight: 500;
}

.dropdown-item:hover {
  background: linear-gradient(90deg, var(--primary-color), var(--primary-light));
  color: white;
  transform: translateX(4px);
}

.dropdown-item.logout:hover {
  background: linear-gradient(90deg, var(--danger-color), #ff8a95);
}

.dropdown-item i {
  font-size: 16px;
  opacity: 0.8;
}

.dropdown-divider {
  height: 1px;
  background: var(--border-lighter);
  margin: 8px 0;
}

/* 下拉菜单动画 */
.dropdown-enter-active,
.dropdown-leave-active {
  transition: all 0.3s cubic-bezier(0.4, 0, 0.2, 1);
}

.dropdown-enter,
.dropdown-leave-to {
  opacity: 0;
  transform: translateY(-10px) scale(0.95);
}

/* 移动端菜单按钮 */
.mobile-menu-btn {
  display: none;
  flex-direction: column;
  gap: 4px;
  cursor: pointer;
  padding: 8px;
  border-radius: 8px;
  transition: background 0.3s ease;
}

.mobile-menu-btn:hover {
  background: rgba(64, 158, 255, 0.1);
}

.menu-line {
  width: 24px;
  height: 3px;
  background: var(--text-primary);
  border-radius: 2px;
  transition: all 0.3s ease;
}

.menu-line.active:nth-child(1) {
  transform: rotate(45deg) translate(5px, 5px);
}

.menu-line.active:nth-child(2) {
  opacity: 0;
}

.menu-line.active:nth-child(3) {
  transform: rotate(-45deg) translate(7px, -6px);
}

/* 移动端导航菜单 */
.mobile-nav {
  background: rgba(255, 255, 255, 0.98);
  backdrop-filter: blur(20px);
  border-top: 1px solid rgba(0, 0, 0, 0.1);
  box-shadow: 0 -2px 20px rgba(0, 0, 0, 0.1);
}

.mobile-menu-list {
  list-style: none;
  margin: 0;
  padding: 20px;
}

.mobile-menu-item {
  margin-bottom: 8px;
}

.mobile-nav-link {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 16px 20px;
  border-radius: 12px;
  color: var(--text-primary);
  text-decoration: none;
  font-weight: 500;
  transition: all 0.3s ease;
}

.mobile-nav-link:hover,
.mobile-nav-link.router-link-active {
  background: linear-gradient(135deg, var(--primary-color), var(--primary-light));
  color: white;
  transform: translateX(8px);
}

.mobile-nav-link i {
  font-size: 20px;
  width: 24px;
  text-align: center;
}

/* 移动端菜单动画 */
.mobile-menu-enter-active,
.mobile-menu-leave-active {
  transition: all 0.4s cubic-bezier(0.4, 0, 0.2, 1);
}

.mobile-menu-enter,
.mobile-menu-leave-to {
  opacity: 0;
  transform: translateY(-20px);
}

/* 主内容区域 */
.main {
  min-height: calc(100vh - 70px);
  background: linear-gradient(135deg, #f8fafc 0%, #e2e8f0 100%);
  padding-top: 0;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .nav-container {
    padding: 0 1rem;
  }
  
  .brand-title {
    font-size: 1.2rem;
  }
  
  .nav-menu {
    display: none;
  }
  
  .nav-user .user-info {
    display: none;
  }
  
  .mobile-menu-btn {
    display: flex;
  }
  
  .user-profile {
    padding: 8px;
    border-radius: 50%;
  }
}

@media (max-width: 480px) {
  .nav-container {
    height: 60px;
    padding: 0 1rem;
  }
  
  .brand-title {
    display: none;
  }
  
  .main {
    min-height: calc(100vh - 60px);
  }
}

/* 滚动条美化 */
::-webkit-scrollbar {
  width: 6px;
}

::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 3px;
}

::-webkit-scrollbar-thumb {
  background: linear-gradient(135deg, var(--primary-color), var(--primary-light));
  border-radius: 3px;
}

::-webkit-scrollbar-thumb:hover {
  background: linear-gradient(135deg, var(--primary-dark), var(--primary-color));
}

/* 其他全局重置 */
* {
  box-sizing: border-box;
}

li {
  list-style: none;
}

a {
  text-decoration: none;
}
</style>

<template>
  <div class="home-container">
    <el-container>
      <el-header>
        <div class="header-left">
          <h1>非遗管理系统</h1>
        </div>
        <div class="header-right">
          <el-dropdown>
            <span class="user-info">
              {{ user?.nickname || '用户' }}
              <el-icon class="el-icon--right"><arrow-down /></el-icon>
            </span>
            <template #dropdown>
              <el-dropdown-menu>
                <el-dropdown-item @click="handleLogout">退出登录</el-dropdown-item>
              </el-dropdown-menu>
            </template>
          </el-dropdown>
        </div>
      </el-header>
      <el-container>
        <el-aside width="200px">
          <el-menu
            :default-active="activeMenu"
            class="el-menu-vertical-demo"
            @select="handleMenuSelect"
          >
            <el-menu-item index="1">
              <el-icon><home /></el-icon>
              <span>首页</span>
            </el-menu-item>
            <el-menu-item index="2">
              <el-icon><collection /></el-icon>
              <span>非遗项目管理</span>
            </el-menu-item>
            <el-menu-item index="3">
              <el-icon><user /></el-icon>
              <span>用户管理</span>
            </el-menu-item>
          </el-menu>
        </el-aside>
        <el-main>
          <div class="main-content">
            <el-card>
              <template #header>
                <div class="card-header">
                  <span>非遗项目列表</span>
                  <el-button type="primary" size="small">添加项目</el-button>
                </div>
              </template>
              <el-table :data="ichItems" style="width: 100%">
                <el-table-column prop="id" label="ID" width="80" />
                <el-table-column prop="name" label="项目名称" />
                <el-table-column prop="level" label="级别" width="120" />
                <el-table-column prop="inheritor" label="传承人" />
                <el-table-column prop="viewCount" label="浏览量" width="100" />
                <el-table-column label="操作" width="180">
                  <template #default="scope">
                    <el-button type="primary" size="small" @click="handleEdit(scope.row)">
                      编辑
                    </el-button>
                    <el-button type="danger" size="small" @click="handleDelete(scope.row.id)">
                      删除
                    </el-button>
                  </template>
                </el-table-column>
              </el-table>
            </el-card>
          </div>
        </el-main>
      </el-container>
    </el-container>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import axios from 'axios'
import { ArrowDown, Home, Collection, User } from '@element-plus/icons-vue'

const router = useRouter()
const activeMenu = ref('1')
const user = ref(JSON.parse(localStorage.getItem('user')))
const ichItems = ref([])

const handleMenuSelect = (key) => {
  activeMenu.value = key
}

const handleLogout = () => {
  localStorage.removeItem('token')
  localStorage.removeItem('user')
  ElMessage.success('退出登录成功')
  router.push('/login')
}

const handleEdit = (row) => {
  console.log('编辑项目:', row)
  ElMessage.info('编辑功能开发中')
}

const handleDelete = (id) => {
  console.log('删除项目:', id)
  ElMessage.info('删除功能开发中')
}

const fetchIchItems = async () => {
  try {
    const token = localStorage.getItem('token')
    const response = await axios.get('/api/ich-items', {
      headers: {
        'Authorization': `Bearer ${token}`
      }
    })
    
    if (response.data.success) {
      ichItems.value = response.data.data
    } else {
      ElMessage.error('获取项目列表失败')
    }
  } catch (error) {
    console.error('获取项目列表失败:', error)
    ElMessage.error('获取项目列表失败')
  }
}

onMounted(() => {
  // 检查是否已登录
  if (!localStorage.getItem('token')) {
    router.push('/login')
    return
  }
  
  fetchIchItems()
})
</script>

<style scoped>
.home-container {
  height: 100vh;
  display: flex;
  flex-direction: column;
}

.el-header {
  background-color: #303133;
  color: #fff;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
}

.header-left h1 {
  font-size: 20px;
  margin: 0;
}

.user-info {
  color: #fff;
  cursor: pointer;
  display: flex;
  align-items: center;
}

.el-aside {
  background-color: #f0f2f5;
}

.el-menu-vertical-demo {
  height: 100%;
}

.main-content {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
</style>
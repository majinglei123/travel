<template>
  <div>
    <el-alert title="支持个性化推荐、景点查询、订单管理与管理端维护" type="success" show-icon />

    <el-card class="mt" header="登录体验账号">
      <el-form :inline="true" :model="form">
        <el-form-item label="用户名"><el-input v-model="form.username" /></el-form-item>
        <el-form-item label="密码"><el-input v-model="form.password" show-password /></el-form-item>
        <el-form-item>
          <el-button type="primary" @click="login">登录</el-button>
          <el-button @click="register">注册并登录</el-button>
        </el-form-item>
      </el-form>
      <div v-if="userStore.userId">当前用户：{{ userStore.username }} (ID: {{ userStore.userId }})</div>
    </el-card>
  </div>
</template>

<script setup>
import { reactive } from 'vue'
import { ElMessage } from 'element-plus'
import http from '../api/http'
import { useUserStore } from '../stores/user'

const userStore = useUserStore()
const form = reactive({ username: 'demo_user', password: '123456' })

const login = async () => {
  const { data } = await http.post('/auth/login', form)
  userStore.setUser(data.data)
  ElMessage.success('登录成功')
}

const register = async () => {
  try { await http.post('/auth/register', form) } catch (e) {}
  await login()
}
</script>

<style scoped>
.mt { margin-top: 16px; }
</style>

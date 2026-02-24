<template>
  <div>
    <el-page-header content="管理端：景点维护" />
    <el-form :inline="true" :model="form" class="mt">
      <el-form-item label="名称"><el-input v-model="form.name" /></el-form-item>
      <el-form-item label="城市"><el-input v-model="form.city" /></el-form-item>
      <el-form-item label="分类"><el-input v-model="form.category" /></el-form-item>
      <el-form-item><el-button type="primary" @click="add">新增景点</el-button></el-form-item>
    </el-form>

    <el-table :data="list" border>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="名称" />
      <el-table-column prop="city" label="城市" />
      <el-table-column prop="category" label="分类" />
      <el-table-column prop="score" label="评分" />
    </el-table>
  </div>
</template>

<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import http from '../api/http'

const list = ref([])
const form = reactive({ name: '', city: '', category: '' })

const load = async () => {
  const { data } = await http.get('/attractions')
  list.value = data.data
}

const add = async () => {
  await http.post('/attractions', {
    name: form.name,
    city: form.city,
    category: form.category,
    description: '后台新增景点',
    score: 4.5,
    kidFriendly: false,
    seniorFriendly: true
  })
  ElMessage.success('新增成功')
  form.name = ''
  form.city = ''
  form.category = ''
  await load()
}

onMounted(load)
</script>

<style scoped>
.mt { margin-top: 16px; }
</style>

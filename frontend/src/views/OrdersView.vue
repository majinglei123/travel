<template>
  <div>
    <el-page-header content="订单管理" />
    <el-empty v-if="!userStore.userId" description="请先在首页登录" class="mt" />
    <el-table v-else :data="orders" class="mt" border>
      <el-table-column prop="id" label="订单号" width="100" />
      <el-table-column prop="attractionId" label="景点ID" />
      <el-table-column prop="people" label="人数" />
      <el-table-column prop="amount" label="金额" />
      <el-table-column prop="status" label="状态" />
      <el-table-column prop="createdAt" label="创建时间" />
    </el-table>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import http from '../api/http'
import { useUserStore } from '../stores/user'

const userStore = useUserStore()
const orders = ref([])

onMounted(async () => {
  if (!userStore.userId) return
  const { data } = await http.get('/orders', { params: { userId: userStore.userId } })
  orders.value = data.data
})
</script>

<style scoped>
.mt { margin-top: 16px; }
</style>

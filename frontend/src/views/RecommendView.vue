<template>
  <div>
    <el-page-header content="个性化推荐" />
    <el-empty v-if="!userStore.userId" description="请先在首页登录" class="mt" />
    <el-row v-else :gutter="12" class="mt">
      <el-col v-for="item in list" :key="item.id" :span="8" class="mb">
        <AttractionCard :item="item" @book="book" />
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue'
import AttractionCard from '../components/AttractionCard.vue'
import http from '../api/http'
import { ElMessage } from 'element-plus'
import { useUserStore } from '../stores/user'

const userStore = useUserStore()
const list = ref([])

const load = async () => {
  if (!userStore.userId) return
  const { data } = await http.get(`/recommendations/${userStore.userId}`)
  list.value = data.data
}

const book = async (item) => {
  await http.post('/orders', { userId: userStore.userId, attractionId: item.id, people: 2 })
  ElMessage.success('订单已创建')
}

onMounted(load)
</script>

<style scoped>
.mt { margin-top: 16px; }
.mb { margin-bottom: 12px; }
</style>

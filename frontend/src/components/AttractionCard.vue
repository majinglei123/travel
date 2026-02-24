<template>
  <el-card shadow="hover">
    <h3>{{ item.name }}</h3>
    <p>{{ item.description }}</p>
    <el-tag>{{ item.category }}</el-tag>
    <el-tag type="success" class="ml">评分 {{ item.score }}</el-tag>
    <div class="mt">
      <el-button type="primary" size="small" @click="$emit('book', item)">立即预订</el-button>
    </div>
  </el-card>
</template>

<script setup>
defineProps({ item: Object })
defineEmits(['book'])
</script>

<style scoped>
.ml { margin-left: 8px; }
.mt { margin-top: 12px; }
</style>

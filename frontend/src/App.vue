<template>
  <el-container>
    <el-header class="header">
      <div class="logo">Web旅游推荐平台</div>
      <el-menu mode="horizontal" :router="true" default-active="/">
        <el-menu-item index="/">首页</el-menu-item>
        <el-menu-item index="/recommend">推荐</el-menu-item>
        <el-menu-item index="/orders">订单</el-menu-item>
        <el-menu-item index="/admin">管理端</el-menu-item>
      </el-menu>
    </el-header>
    <el-main>
      <router-view />
    </el-main>
  </el-container>
</template>

<style scoped>
.header { display:flex; align-items:center; gap:20px; }
.logo { font-weight:700; font-size:18px; width:220px; }
</style>

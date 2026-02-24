# 基于 Web 的旅游推荐平台（前后端示例）

## 项目结构
- `backend`：Spring Boot 2.7 + JPA + H2（可替换 MySQL）
- `frontend`：Vue 3 + Vite + Element Plus

## 后端启动
```bash
cd backend
mvn spring-boot:run
```

## 前端启动
```bash
cd frontend
npm install
npm run dev
```

## 本次修复与增强
- 统一接口响应结构 `ApiResponse<T>`，前端后端交互更稳定。
- 登录/注册返回脱敏用户信息，不再返回密码字段。
- 新增全局异常处理和 CORS 配置，改进错误可读性与跨域联调体验。
- 新增评分提交接口 `/api/ratings`，补齐推荐数据闭环。
- 前端新增首页登录流程，推荐/订单页面依赖真实登录态。

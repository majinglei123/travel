import { defineStore } from 'pinia'

export const useUserStore = defineStore('user', {
  state: () => ({
    userId: null,
    username: ''
  }),
  actions: {
    setUser(user) {
      this.userId = user.id
      this.username = user.username
    }
  }
})

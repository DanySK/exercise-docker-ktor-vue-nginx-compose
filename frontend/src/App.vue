<template>
  <main style="font-family: system-ui, sans-serif; padding: 2rem;">
    <h1>Vue + Ktor</h1>
    <p>Status proxy: <code>{{ health }}</code></p>
    <p>API: <code>{{ hello }}</code></p>
    <button @click="load">Ricarica</button>
  </main>
</template>

<script setup>
import { ref, onMounted } from 'vue'
const health = ref('...')
const hello = ref('...')
const load = async () => {
  try {
    const h = await fetch('/health'); health.value = h.ok ? 'OK' : `HTTP ${h.status}`
    const r = await fetch('/api/hello'); hello.value = await r.text()
  } catch (e) { health.value = 'ERR'; hello.value = String(e) }
}
onMounted(load)
</script>

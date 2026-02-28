const axios = require('axios');

// 模拟前端的axios请求
async function testFrontendProxy() {
  try {
    // 前端使用代理，所以请求路径是 /api/auth/login
    const response = await axios.post('http://localhost:3000/api/auth/login', {
      username: 'admin',
      password: '123456'
    });

    console.log('Response status:', response.status);
    console.log('Response data:', response.data);
  } catch (error) {
    console.error('Error:', error.message);
    if (error.response) {
      console.error('Response status:', error.response.status);
      console.error('Response data:', error.response.data);
    }
  }
}

testFrontendProxy();
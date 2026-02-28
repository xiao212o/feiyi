const axios = require('axios');

async function testProxy() {
  try {
    const response = await axios.post('http://localhost:3001/api/auth/login', {
      username: 'admin',
      password: '123456'
    }, {
      headers: {
        'Content-Type': 'application/json'
      }
    });
    console.log('代理测试成功:', response.data);
  } catch (error) {
    console.error('代理测试失败:', error.response ? error.response.data : error.message);
  }
}

testProxy();
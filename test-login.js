const axios = require('axios');

async function testLogin() {
  try {
    const response = await axios.post('http://localhost:8090/auth/login', {
      username: 'admin',
      password: '123456'
    }, {
      headers: {
        'Content-Type': 'application/json'
      }
    });
    console.log('登录成功:', response.data);
  } catch (error) {
    console.error('登录失败:', error.response ? error.response.data : error.message);
  }
}

testLogin();
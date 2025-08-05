// UserList.jsx
import React, { useEffect, useState } from 'react';
import axios from 'axios';

function UserList() {
  const [users, setUsers] = useState([]);

  useEffect(() => {
    // Spring Boot에서 제공하는 API 호출
    axios.get('http://localhost:8000/service-user/users')
      .then(response => {
        setUsers(response.data);
      })
      .catch(error => {
        console.error('사용자 데이터를 불러오는 중 오류 발생:', error);
      });
  }, []);

  return (
    <div>
      <h2>사용자 목록</h2>
      <ul>
        {users.map(user => (
          <li key={user.id}>
            <strong>{user.name}</strong> - {user.email}
          </li>
        ))}
      </ul>
    </div>
  );
}

export default UserList;

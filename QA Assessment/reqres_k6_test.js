import http from 'k6/http';
import { check } from 'k6';

export const options = {
  vus: 50,
  duration: '2m',
};

export default function () {
  const res = http.get('https://reqres.in/api/users?page=1');

  check(res, {
    'status is 200': (r) => r.status === 200,
  });
}
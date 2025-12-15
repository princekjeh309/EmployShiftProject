// app.js handles login and dashboard pages

document.addEventListener('DOMContentLoaded', () => {
  if (document.getElementById('loginForm')) initLogin();
  if (document.getElementById('logoutBtn')) initDashboard();
});

/* ================= LOGIN ================= */

function initLogin() {
  const form = document.getElementById('loginForm');
  const error = document.getElementById('error');

  form.addEventListener('submit', async (e) => {
    e.preventDefault();
    error.textContent = '';

    const email = document.getElementById('email').value;
    const password = document.getElementById('password').value;

    try {
      const res = await apiFetch('/login', {
        method: 'POST',
        body: JSON.stringify({ email, password })
      });

      localStorage.setItem('token', res.token);
      localStorage.setItem('role', res.role);
      localStorage.setItem('email', res.email);
      if (res.employeeId) {
        localStorage.setItem('employeeId', res.employeeId);
      }

      window.location.href = '/dashboard.html';
    } catch (err) {
      error.textContent = err.body?.message || 'Login failed';
    }
  });
}

/* ================= DASHBOARD ================= */

function initDashboard() {
  const userinfo = document.getElementById('userinfo');
  const logoutBtn = document.getElementById('logoutBtn');

  const role = localStorage.getItem('role');
  const email = localStorage.getItem('email');

  userinfo.textContent = `Logged in as: ${email} (${role})`;

  logoutBtn.addEventListener('click', () => {
    localStorage.clear();
    window.location.href = '/';
  });

  if (role === 'ADMIN') {
    document.getElementById('adminSection').style.display = 'block';
    loadEmployees();
    document.getElementById('shiftForm')
      .addEventListener('submit', createShift);
  }

  loadShifts();
}

/* ================= EMPLOYEES ================= */

async function loadEmployees() {
  try {
    const emps = await apiFetch('/employees');
    const sel = document.getElementById('employeeSelect');

    sel.innerHTML = '<option value="">Select Employee</option>';

    emps.forEach(e => {
      const opt = document.createElement('option');
      opt.value = e.id;
      opt.textContent = `${e.name} (${e.employeeCode})`; // ✅ FIXED
      sel.appendChild(opt);
    });
  } catch (err) {
    console.error(err);
  }
}

/* ================= CREATE SHIFT ================= */

async function createShift(e) {
  e.preventDefault();

  const emp = document.getElementById('employeeSelect').value;
  const date = document.getElementById('date').value;
  const start = document.getElementById('startTime').value;
  const end = document.getElementById('endTime').value;
  const msg = document.getElementById('createMsg');

  msg.textContent = '';

  try {
    await apiFetch('/api/shifts', {   // ✅ FIXED PATH
      method: 'POST',
      body: JSON.stringify({
        employeeId: Number(emp),
        date,
        startTime: start,
        endTime: end
      })
    });

    msg.textContent = 'Shift created';
    loadShifts();
  } catch (err) {
    msg.textContent = err.body?.message || 'Error creating shift';
  }
}

/* ================= LOAD SHIFTS ================= */

async function loadShifts() {
  const tbody = document.querySelector('#shiftsTable tbody');
  tbody.innerHTML = '';

  try {
    const rows = await apiFetch('/api/shifts'); // ✅ FIXED PATH

    if (!rows || rows.length === 0) {
      document.getElementById('tableMsg').textContent = 'No shifts found';
      return;
    }

    document.getElementById('tableMsg').textContent = '';

    rows.forEach(r => {
      const tr = document.createElement('tr');
      tr.innerHTML = `
        <td>${r.id}</td>
        <td>${r.date}</td>
        <td>${r.startTime}</td>
        <td>${r.endTime}</td>
        <td>${r.employeeId}</td>
        <td></td>
      `;

      const actionTd = tr.querySelector('td:last-child');
      const role = localStorage.getItem('role');
      const empId = Number(localStorage.getItem('employeeId'));

      if (role === 'ADMIN' || (role === 'USER' && empId === r.employeeId)) {
        const btn = document.createElement('button');
        btn.textContent = 'Delete';

        btn.addEventListener('click', async () => {
          try {
            await apiFetch(`/api/shifts/${r.id}`, { // ✅ FIXED DELETE
              method: 'DELETE'
            });
            loadShifts();
          } catch (err) {
            alert(err.body?.message || 'Delete failed');
          }
        });

        actionTd.appendChild(btn);
      }

      tbody.appendChild(tr);
    });
  } catch (err) {
    document.getElementById('tableMsg').textContent =
      err.body?.message || 'Error loading shifts';
  }
}

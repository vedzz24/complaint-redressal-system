// Simple navigation (sidebar tabs)
function show(id) {
  document.querySelectorAll('.view').forEach(v => v.classList.add('hidden'));
  document.getElementById(id).classList.remove('hidden');
  document.querySelectorAll('.side-item').forEach(i => i.classList.remove('active'));
  document.querySelector(`[data-target="${id}"]`).classList.add('active');
}

// API helpers
function createComplaint() {
  fetch('/complaints', {
    method:'POST',
    headers:{'Content-Type':'application/json'},
    body: JSON.stringify({
      name: document.getElementById('name').value,
      issue: document.getElementById('issue').value
    })
  })
  .then(r=>r.json())
  .then(d=>{
    alert("Ticket: " + d.ticketId);
    loadAll();
  });
}

function getComplaint() {
  let id = document.getElementById('ticketId').value;
  fetch('/complaints/' + id)
    .then(r=>r.json())
    .then(d=>{
      document.getElementById('result').innerHTML =
        `<div class="card">${d.issue} — <b>${d.status}</b></div>`;
    });
}

function updateStatus() {
  let id = document.getElementById('updTicket').value;
  let status = document.getElementById('status').value;
  fetch('/complaints/' + id + '?status=' + status, { method:'PUT' })
    .then(()=>{ alert("Updated"); loadAll(); });
}

function loadAll() {
  fetch('/complaints')
    .then(r=>r.json())
    .then(list=>{
      let rows = "";
      list.forEach(c=>{
        let cls = c.status==="Pending" ? "b-pending" :
                  c.status==="Resolved" ? "b-resolved" : "b-progress";
        rows += `
          <tr>
            <td>${c.ticketId}</td>
            <td>${c.name}</td>
            <td>${c.issue}</td>
            <td><span class="badge ${cls}">${c.status}</span></td>
          </tr>`;
      });
      document.getElementById('tbody').innerHTML = rows;
    });
}
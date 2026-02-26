const API_URL = "http://localhost:8080/tasks";
let tasks = [];
let editId = null;

const form = document.getElementById("form");
const titleInput = document.getElementById("title");
const dashboard = document.getElementById("dashboard");

async function load() {
  const res = await fetch(API_URL);
  tasks = await res.json();
  render();
}

function render() {
  ["TODO","IN_PROGRESS","DONE"].forEach(s => document.getElementById(s).innerHTML = "");

  tasks.forEach(t => {
    const el = document.createElement("div");
    el.className = "task";
    el.draggable = true;

    el.ondragstart = e => e.dataTransfer.setData("id", t.id);

    el.innerHTML = `
      <span onclick="openModal('${t.id}','${t.title.replace(/'/g,"\\'")}')">${t.title}</span>
      <button onclick="del('${t.id}')">X</button>
    `;

    if (document.getElementById(t.status)) {
      document.getElementById(t.status).appendChild(el);
    }
  });

  const c = s => tasks.filter(t => t.status === s).length;
  dashboard.textContent = `To Do: ${c("TODO")} | In Progress: ${c("IN_PROGRESS")} | Done: ${c("DONE")}`;
}

document.querySelectorAll(".list").forEach(list => {
  list.ondragover = e => e.preventDefault();
  list.ondrop = async e => {
    const id = e.dataTransfer.getData("id");
    const status = list.id;

    const task = tasks.find(t => t.id == id); // ✅ get full task
    if (!task) return;

    task.status = status;

    await fetch(`${API_URL}/${id}`, {
      method: "PUT",
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(task)     // ✅ send full object
    });

    load();
  };
});

form.onsubmit = async e => {
  e.preventDefault();

  const newTask = {
    title: titleInput.value,
    description: "",
    status: "TODO",
    assignee: "",
    priority: "LOW",
    dueDate: "2026-03-01"
  };

  await fetch(API_URL, {
    method: "POST",
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(newTask)    // ✅ full object
  });

  titleInput.value = "";
  load();
};

async function del(id) {
  await fetch(`${API_URL}/${id}`, { method: "DELETE" });
  load();
}

function openModal(id, title) {
  editId = id;
  document.getElementById("editTitle").value = title;
  document.getElementById("modal").classList.remove("hidden");
}

function closeModal() {
  document.getElementById("modal").classList.add("hidden");
}

document.getElementById("saveBtn").onclick = async () => {
  const title = document.getElementById("editTitle").value;

  const task = tasks.find(t => t.id == editId);  // ✅ get full task
  if (!task) return;

  task.title = title;

  await fetch(`${API_URL}/${editId}`, {
    method: "PUT",
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(task)       // ✅ full object
  });

  closeModal();
  load();
};

load();
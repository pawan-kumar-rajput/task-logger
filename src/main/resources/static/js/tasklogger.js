function showAddTaskModal() {
    const addTaskModalEl = document.querySelector('.addTaskModal');
    const addTaskModal = new bootstrap.Modal(addTaskModalEl);
    addTaskModal.show();
    addTaskModalEl.addEventListener('hidden.bs.modal', () => {
        taskForm.reset();
    });
}


function handleTaskSave() {
    const taskForm = document.querySelector("#taskForm");
    const formData = new FormData(taskForm);
        fetch("/task", {
            method: "POST",
            body: formData
        })
            .then(response => response.json())
            .then(res => {
                if (res.status == 'success') {
                    const modalEl = document.querySelector('#taskModal');
                    const modal = bootstrap.Modal.getInstance(modalEl);
                    modal.hide();
                    handleTaskSearch();
                    showAlert(res.message, 'success');
                }
            })
            .catch(err => {
                console.error(err);
            })
}

function showAlert(msg, type) {
    const alertContainer = document.querySelector('.alertContainer');
    alertContainer.innerHTML = `
        <div class="alert alert-${type} alert-dismissible fade show" role="alert" style="margin-bottom:10px;text-align:center">
            ${msg}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    `;
    setTimeout(() => {
        alertContainer.innerHTML = '';
    }, 2000);
}

function handleTaskSearch() {
    const keyword = document.querySelector('.task-keyword').value;
    const tableContainer = document.querySelector('.task-table-container');

    fetch('/task/search', {
        body: JSON.stringify({ keyword }),
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        }
    })
        .then(response => response.text())
        .then(html => {
            tableContainer.innerHTML = html;
        })
        .catch(err => {
            console.error(err);
        })
}

function handleDeleteTask(e) {
    const taskId = e.target.getAttribute('data-id');
    fetch(`/task/delete/${taskId}`, {
        method: 'DELETE',
    })
        .then(response => response.json())
        .then(res => {
            if (res.status == 'success') {
                showAlert(res.message, 'success');
                handleTaskSearch();
            }
            else{
                showAlert(res.message, 'danger');
            }
        })
        .catch(err => {
            console.error(err);
        })
}

function showAddTaskModal() {
    fetch('/tasks/modal/add')
        .then(response => response.text())
        .then(html => {
            const oldModal = document.getElementById('taskModal');
            if (oldModal) oldModal.remove();
            const modalContainer = document.createElement('div');
            modalContainer.innerHTML = html;
            document.body.append(modalContainer);
            const modalEl = document.getElementById('taskModal');
            const modal = new bootstrap.Modal(modalEl);
            modal.show();
        });
}

function showEditTaskModal(id) {
    fetch(`/tasks/modal/edit/${id}`)
        .then(response => response.text())
        .then(html => {
            const oldModal = document.getElementById('taskModal');
            if (oldModal) oldModal.remove();
            const modalContainer = document.createElement('div');
            modalContainer.innerHTML = html;
            document.body.append(modalContainer);
            const modalEl = document.getElementById('taskModal');
            const modal = new bootstrap.Modal(modalEl);
            modal.show();
        });
}


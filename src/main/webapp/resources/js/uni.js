

function openModal() {
    document.getElementById('modales').style.display = 'block';
    modal.style.display = 'block';
    const content = modal.querySelector('.modal-content');
    if (content)
        content.scrollTop = 0;
}

function abrirModalSiCompletado(data) {
    if (data.status === 'success') {
        openModal(); // Tu función ya existente para mostrar el modal
    }
}

// Cerrar modal
function closeModal() {
    document.getElementById('modales').style.display = 'none';
    const form = document.getElementById('modalForm');
    if (form) {
        form.reset();
    }
}

function togglePassword() {
    const input = document.getElementById("modalForm:contraseña");
    const icon = document.getElementById("iconoOjo");
    if (input) {
        if (input.type === "password") {
            input.type = "text";
            icon.classList.remove("fa-eye");
            icon.classList.add("fa-eye-slash");
        } else {
            input.type = "password";
            icon.classList.remove("fa-eye-slash");
            icon.classList.add("fa-eye");
        }
    }
}

let tablaUniversidade;

$(document).ready(function () {
    tablaUniversidade = $('.jsf-data-table').DataTable({
        dom: 'Bfrtip',
        language: {
            url: "https://cdn.datatables.net/plug-ins/1.11.3/i18n/es_es.json"
        },
        pageLength: 50,
        buttons: ['copy', 'csv', 'excel', 'pdf', 'print']
    });
});

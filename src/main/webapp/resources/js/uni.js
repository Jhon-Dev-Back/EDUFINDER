

function openModal() {
    document.getElementById('modal').style.display = 'block';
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
    document.getElementById('modal').style.display = 'none';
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

// ✅ Esta función se llama al hacer clic en el botón "Buscar"
function buscarUniversidades() {
    const valor = document.getElementById("search-input").value;
    tablaUniversidade.search(valor).draw(); // Aplica el filtro en la tabla

    document.getElementById("search-input").addEventListener("keyup", function () {
        const valor = this.value;
        tablaUniversidade.search(valor).draw();
    });
}
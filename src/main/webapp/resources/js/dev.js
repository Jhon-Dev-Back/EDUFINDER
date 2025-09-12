/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/JavaScript.js to edit this template
 */



// ✅ Esta función se llama al hacer clic en el botón "Buscar"
function buscarProfesionales() {
    const valor = document.getElementById("search-input").value;
    tablaProfesionales.search(valor).draw(); // Aplica el filtro en la tabla

    document.getElementById("search-input").addEventListener("keyup", function () {
        const valor = this.value;
        tablaProfesionales.search(valor).draw();
    });
}

$(document).ready(function () {
                        $('.jsf-data-tables').DataTable({
                            dom: 'Bfrtip',
                            language: {
                                url: "https://cdn.datatables.net/plug-ins/1.11.3/i18n/es_es.json"
                            },
                            pageLength: 50,
                            buttons: [
                                {
                                    extend: 'copy',
                                    text: 'Copiar',
                                    className: 'btn btn-copy'
                                },
                                {
                                    extend: 'csv',
                                    text: 'CSV',
                                    className: 'btn btn-info'
                                },
                                {
                                    extend: 'excel',
                                    text: 'Excel',
                                    className: 'btn btn-success'
                                },
                                {
                                    extend: 'pdf',
                                    text: 'PDF',
                                    className: 'btn btn-danger'
                                },
                                {
                                    extend: 'print',
                                    text: 'Imprimir',
                                    className: 'btn btn-imp'
                                }
                            ]
                        });
                    });
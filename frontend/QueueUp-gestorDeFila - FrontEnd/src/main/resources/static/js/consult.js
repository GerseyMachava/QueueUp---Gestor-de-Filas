import { api } from "./api.js";
let poolingInterval = null;

function init() {
    loadConsult()
}

async function loadConsult() {
    try {

        const slug = new URLSearchParams(window.location.search).get('slug');
        const publicCode = new URLSearchParams(window.location.search).get('publicCode');
        const ticketData = await api.get(`/public/${slug}/queue/consult/${publicCode}`);
        renderTicket(ticketData);
    } catch (error) {
        console.error('Error loading the ticket info.', error);
    }

}
async function handleConsult(event) {
    // 1. preventDefault (se veio de form submit)
    // 2. Lê inputs: #slug e #publicCode
    // 3. Valida (não vazios)
    // 4. Chama loadConsult(slug, code)
}
function renderTicket(data) {
    const element = document.getElementById("consult-content");
    if (!element) return;

    element.innerHTML = `
        <p><strong>Ticket:</strong> ${data.ticketNumber}</p>
        <p><strong>Cliente:</strong> ${data.customerNameMasked}</p>
        <p><strong>Status:</strong> ${data.status}</p>
        <p><strong>Categoria:</strong> ${data.categoryName}</p>
        <p><strong>Posição:</strong> ${data.position}</p>
        <p><strong>Tempo estimado:</strong> ${data.estimatedWaitMinutes ?? '-'} min</p>
    `;
} document.addEventListener("DOMContentLoaded", init)
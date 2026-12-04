import { api } from './api.js'
//Lê slug da URL (?slug=bobs-burgers) ou hardcoded, chama loadCurrent(), inicia polling
let pollingInterval;
function init() {
    loadCurrent();
    startPolling()
}

//api.get('/public/{slug}/queue/current') (sem token — endpoint público), chama render()
async function loadCurrent() {
    try {
        const slug = new URLSearchParams(window.location.search).get('slug');
        if (!slug) {
            showError("Slug não informado. Use ?slug=seu-business");
            return;
        }
        const ticketData = await api.get(`/public/${slug}/queue/current`);
        render(ticketData);
    } catch (error) {
        console.error('Error loading current ticket:', error);
        showError("Estabelecimento não encontrado ou erro de conexão.");
    }
}
//Renderiza current (destaque) e next (lista)
function render(data) {
    renderCurrentCalledTicket(data);
    renderNext(data);

}
//Mostra o último chamado grande
function renderCurrentCalledTicket(ticketData) {
    const currentTicket = ticketData.current;
    const element = document.getElementById("current-ticket");
    if (!element) return;

    if (!currentTicket) {
        element.textContent = "Aguardando chamadas...";
        return;
    }

    element.textContent = `${currentTicket.ticketNumber} - ${currentTicket.customerNameMasked} - ${currentTicket.categoryName}`;
}

//Lista os próximos 5
function renderNext(ticketData) {
    const waitingTicketsList = ticketData.next;
    const liElement = document.getElementById("waiting-tickets-list")

    if (!liElement) return;
    liElement.innerHTML = "";


    if (!waitingTicketsList || waitingTicketsList.length === 0) {
        liElement.innerHTML = "<li>Nenhum ticket na lista de espera</li>";

        return
    } 
    waitingTicketsList.forEach(ticket => {
        const li = document.createElement("li");
        li.textContent = ticket.ticketNumber + " - " + ticket.customerNameMasked + " - " + ticket.status;
        liElement.appendChild(li);
    })
}
function startPolling() {
    pollingInterval = setInterval(loadCurrent, 5000);
}

function showError(message) {
    const element = document.getElementById("current-ticket");
    if (element) element.textContent = message;
    const listElement = document.getElementById("waiting-tickets-list");
    if (listElement) listElement.innerHTML = "";
}

document.addEventListener("DOMContentLoaded", init);
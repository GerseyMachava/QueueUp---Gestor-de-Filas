package queueup.api.dtos.responses;

public record NextTicketDto (
    String ticketNumber,
    String customerNameMasked,
    String status,
    int positionInQueue
) {

}

package queueup.api.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;
import queueup.api.dtos.responses.PublicDashboardResponse;
import queueup.api.dtos.responses.PublicTicketStatusDto;
import queueup.api.services.TicketService;
import queueup.api.shared.apiResponse.ApiResponse;

@RequestMapping("/api/public")
@RestController
@AllArgsConstructor
public class PublicAccessController {

    private final TicketService service;

    @GetMapping("/{businessSlug}/queue/consult/{publicCode}")
    public ResponseEntity<ApiResponse<PublicTicketStatusDto>> getStatus(
            @PathVariable String businessSlug,
            @PathVariable String publicCode) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Ticket status",
                        service.getPublicStatus(businessSlug, publicCode),
                        HttpStatus.OK));
    }

    @GetMapping("/{slug}/queue/current")
    public ResponseEntity<ApiResponse<PublicDashboardResponse>> getCurrentCalledTicket(
            @PathVariable String slug) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Current called ticket",
                        service.getPublicDashboardTicket(slug),
                        HttpStatus.OK));
    }

}

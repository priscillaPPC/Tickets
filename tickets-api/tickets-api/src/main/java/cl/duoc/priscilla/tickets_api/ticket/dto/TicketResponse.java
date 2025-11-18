package cl.duoc.priscilla.tickets_api.ticket.dto;

import cl.duoc.priscilla.tickets_api.ticket.model. TicketPriority;
import cl.duoc.priscilla.tickets_api.ticket.model.TicketStatus;
import lombok.Builder;
import lombok.Data;
import java.time. LocalDateTime;

@Data
@Builder
public class TicketResponse {
    private Long id;
    private String title;
    private String description;
    private TicketStatus status;
    private TicketPriority priority;
    private String category;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
}
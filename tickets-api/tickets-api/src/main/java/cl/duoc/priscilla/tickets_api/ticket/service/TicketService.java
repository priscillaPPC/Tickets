package cl.duoc.priscilla.tickets_api.ticket.service;



import cl.duoc.priscilla.tickets_api.ticket.dto.*;

import cl.duoc.priscilla.tickets_api.ticket.model.Ticket;

import cl.duoc.priscilla.tickets_api.ticket.repository.TicketRepository;

import lombok. RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.time. LocalDateTime;

import java.util.List;

import java.util.NoSuchElementException;



@Service

@RequiredArgsConstructor

public class TicketService {



    private final TicketRepository ticketRepository;



// --- C (Crear) ---

    public TicketResponse createTicket (TicketCreateRequest request) {

// 1. Convertir el DTO de entrada (Request) a la Entidad (Ticket) usando el Builder.

        Ticket ticket = Ticket.builder()

                .title(request.getTitle())

                .description(request.getDescription())

                .status(request.getStatus())

                .priority(request.getPriority())

                .category(request.getCategory())

                .createdBy(request.getCreatedBy())

                .createdAt(LocalDateTime.now())

                .deleted(false)

                .build();



// 2. Guardar la entidad en la base de datos y mapear la respuesta.

        return mapToResponse (ticketRepository.save(ticket));

    }



// --- R (Leer - por ID) ---

    public TicketResponse getTicketById(Long id) {

// Buscar el ticket por ID. Si no se encuentra, lanzar una excepción.

        Ticket ticket = ticketRepository.findById(id)

                .orElseThrow(() -> new NoSuchElementException("Ticket not found with id: " + id));



        return mapToResponse (ticket);

    }



// --- R (Leer - todos) ---

    public List<TicketResponse> getAllTickets() {

// Buscar todos, filtrar por 'deleted=false' (borrado lógico) y mapear.

        return ticketRepository.findAll().stream()

                .filter(t -> !t.isDeleted())

                .map(this::mapToResponse)

                .toList();

    }



// --- U (Actualizar) ---

    public TicketResponse updateTicket (Long id, TicketUpdateRequest request) {

// 1. Buscar el ticket existente por ID.

        Ticket ticket = ticketRepository.findById(id)

                .orElseThrow(() -> new NoSuchElementException("Ticket not found with id: " + id));



// 2. Actualizar los campos con los datos del DTO de Request.

        ticket.setTitle(request.getTitle());

        ticket.setDescription (request.getDescription());

        ticket.setStatus(request.getStatus());

        ticket.setPriority (request.getPriority());

        ticket.setCategory (request.getCategory());

        ticket.setUpdatedAt (LocalDateTime.now());



// 3. Guardar la entidad actualizada y mapear la respuesta.

        return mapToResponse (ticketRepository.save(ticket));

    }



// --- D (Eliminar - Borrado Lógico) ---

    public void deleteTicket(Long id) {

// 1. Buscar el ticket existente por ID.

        Ticket ticket = ticketRepository.findById(id)

                .orElseThrow(() -> new NoSuchElementException("Ticket not found with id: " + id));



// 2. No se elimina realmente, solo se marca como 'deleted=true'.

        ticket.setDeleted(true);

        ticket.setUpdatedAt (LocalDateTime.now());

        ticketRepository.save(ticket);

    }



// --- Mapeador (Mapper) ---

    private TicketResponse mapToResponse (Ticket ticket) {
        // Convierte la entidad Ticket al DTO TicketResponse para devolverla.
        return TicketResponse.builder()
                .id(ticket.getId())
                .title(ticket.getTitle())
                .description(ticket.getDescription())
                .status(ticket.getStatus())
                .priority(ticket.getPriority())
                .category(ticket.getCategory())
                .createdAt(ticket.getCreatedAt())
                .updatedAt(ticket.getUpdatedAt())
                .createdBy(ticket.getCreatedBy())
                .build();
    }
}
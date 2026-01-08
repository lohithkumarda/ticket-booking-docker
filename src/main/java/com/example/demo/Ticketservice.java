package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Ticketservice
{
@Autowired
private TicketDao ticketdao;
public Ticket Createticket(Ticket ticketobj) {
	return ticketdao.save(ticketobj);
}
public Iterable<Ticket> getAllTicket()
{
	return ticketdao.findAll();
}
public Ticket getTicket(Integer ticketId) {
    return ticketdao.findById(ticketId)
            .orElse(new Ticket());
}
public void deleteTicket(Integer ticketId) {
    ticketdao.deleteById(ticketId);
}
//public Ticket updateTicket(Integer ticketId, Ticket updatedTicket) {
//    Ticket existingTicket = ticketdao.findById(ticketId)
//            .orElseThrow(() -> new RuntimeException("Ticket not found"));
//
//    existingTicket.setPassangerName(updatedTicket.getPassangerName());
//    existingTicket.setSourcestation(updatedTicket.getSourcestation());
//    existingTicket.setDestinationstation(updatedTicket.getDestinationstation());
//    existingTicket.setEmail(updatedTicket.getEmail());
//
//    return ticketdao.save(existingTicket);
//}
public Ticket updatedTicket(Integer ticketId, String newEmail) {
Ticket dbticket=getTicket(ticketId);
dbticket.setEmail(newEmail);

  return ticketdao.save(dbticket);
}
}



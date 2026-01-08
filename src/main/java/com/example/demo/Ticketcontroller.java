package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
@CrossOrigin(origins="http://localhost:5173")
@RestController
public class Ticketcontroller {
@Autowired
private Ticketservice ticketservice;
@PostMapping("/create")
public Ticket CreateTicket(@RequestBody Ticket Ticketobj)
{
	return ticketservice.Createticket(Ticketobj);
	
}
@GetMapping("/all")
public Iterable<Ticket> getAll()
{
	return ticketservice.getAllTicket();
}
@GetMapping(value="/{ticketId}")
public Ticket getTicket(@PathVariable("ticketId")Integer ticketId)
{
	return ticketservice.getTicket(ticketId);
}
@DeleteMapping(value="/{ticketId}")
public void deleteTicket(@PathVariable Integer ticketId) {
    ticketservice.deleteTicket(ticketId);
   
}
//@PutMapping("/{ticketId}")
//public Ticket updateTicket(@PathVariable Integer ticketId,
//        @RequestBody Ticket ticket) {
//
//    return ticketservice.updateTicket(ticketId, ticket);
//}
@PutMapping(value="/{ticketId}/{newEmail}")
public Ticket updateTicket(@PathVariable("ticketId") Integer ticketId,
        @PathVariable("newEmail") String newEmail) {

    return ticketservice.updatedTicket(ticketId, newEmail);
}
}

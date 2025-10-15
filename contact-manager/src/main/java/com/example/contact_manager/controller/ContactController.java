package com.example.contact_manager.controller;

import com.example.contact_manager.Repository.ContactRepository;
import com.example.contact_manager.model.Contact;
import com.example.contact_manager.model.response;
import com.example.contact_manager.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin()
@RequestMapping("/api/contacts")
public class ContactController {
    @Autowired
    private ContactRepository contactRepository;
    @Autowired
    private ContactService contactService;

    @GetMapping
    public List<Contact> getAllContacts() {
        return contactService.getAllContacts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Contact> getContactById(@PathVariable Long id) {
        return ResponseEntity.ok(contactService.getContactById(id));
    }

    @PostMapping
    public ResponseEntity<response> addContact( @RequestBody Contact contact) {
        if (contact .getName() == null || contact.getName().isEmpty() ) {
            throw new RuntimeException("Name is required!");
        }
        contactRepository.save(contact);
        response response = new response("200", "Contact added successfully!");
        return ResponseEntity.status(HttpStatus.CREATED).body(response);


    }

    @PutMapping("/{id}")
    public ResponseEntity<Contact> updateContact(@PathVariable Long id, @RequestBody Contact contact) {
        if(contactService.getContactById(id)!=null) {
         contactService.UpdateContact(id, contact);
            return ResponseEntity.ok(contact);
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(null);
        }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteContact(@PathVariable Long id) {
       if(contactService.getContactById(id)!=null) {
           contactService.DeleteContact(id);
           return ResponseEntity.ok("Contact deleted successfully!");
       }
       return ResponseEntity
               .status(HttpStatus.NOT_FOUND)
               .body(null);
    }
}

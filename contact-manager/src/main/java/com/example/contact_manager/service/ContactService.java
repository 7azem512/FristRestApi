package com.example.contact_manager.service;

import com.example.contact_manager.Repository.ContactRepository;
import com.example.contact_manager.model.Contact;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactService {
    @Autowired
    private ContactRepository contactRepository;

    public List<Contact> getAllContacts() {
        return contactRepository.findAll();
    }
    public Contact getContactById(Long id) {
        return contactRepository.findById(id).orElse(null);
    }
    public Contact CreateContact(Contact contact) {
        return contactRepository.save(contact);
    }
    public Contact UpdateContact(Long id, Contact contact) {
        Contact existingContact = contactRepository.findById(id).orElse(null);
        if (existingContact != null) {
            existingContact.setName(contact.getName());
            existingContact.setEmail(contact.getEmail());
            existingContact.setPhone(contact.getPhone());
            return contactRepository.save(existingContact);
        }
        return null;
    }
    public void DeleteContact(Long id) {
        contactRepository.deleteById(id);
    }
}

package lessonLMS.service;

import lessonLMS.models.Contact;

import java.util.List;

public interface ContactService {
    String addContactPhone(Long phoneId, Contact contact);
    Contact getContactByName(Long id, String contactName);
    Contact getContactByPhoneNumber(Long id, String phoneNumber);
    List<Contact> sortContactByName(Long id);
    void deleteContactByNameFromPhone(Long id, String contactName);

}

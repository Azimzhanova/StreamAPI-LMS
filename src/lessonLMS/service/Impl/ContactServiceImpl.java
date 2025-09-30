package lessonLMS.service.Impl;

import lessonLMS.dao.ContactDao;
import lessonLMS.dao.impl.ContactDaoImpl;
import lessonLMS.models.Contact;
import lessonLMS.service.ContactService;

import java.util.List;

public class ContactServiceImpl implements ContactService {
    ContactDao contactDao = new ContactDaoImpl();

    @Override
    public String addContactPhone(Long phoneId, Contact contact) {
        return contactDao.addContactToPhone(phoneId, contact);
    }

    @Override
    public Contact getContactByName(Long id, String contactName) {
        return contactDao.getContactByName(id, contactName);
    }

    @Override
    public Contact getContactByPhoneNumber(Long id, String phoneNumber) {
        return contactDao.getContactByPhoneNumber(id, phoneNumber);
    }

    @Override
    public List<Contact> sortContactByName(Long id) {
        return contactDao.sortContactsByName(id);
    }

    @Override
    public void deleteContactByNameFromPhone(Long id, String contactName) {
        contactDao.deleteContactByNameFromPhone(id, contactName);
    }
}

package main.java.packege_addressBook;

import main.java.contact.Contact;

public class AddressBook {
    private Contact[] contacts = new Contact[100];
    public void addContact(String name, String post, String dataR, String phone, String mail) {
        Contact newContact = new Contact(name,post,dataR,phone,mail);
        for(int i = 0;i< contacts.length; i++){
            if (contacts[i] == null){
                contacts[i] = newContact;
                System.out.println("Новый контакт добавлен! ");
                return;
            }
            if(contacts[i].getName().equals(newContact.getName())){
                contacts[i] = newContact;
                System.out.println("Контакт обновлен");
                return;
            }
        }
    }
    public void delContact(int ID){
        Contact delToContact = new Contact(ID);
        boolean contactFound = false;
        for(int i =0;i<contacts.length;i++){
            if(contacts[i] != null && contacts[i].getID() == ID){
                contacts[i] = null;
                System.out.println("Контакт с ID: " + ID + " был удален!");
                contactFound = true;

            }

        }
        if(!contactFound){
            System.out.println("Пользователь с ID: " + ID + " не найден");

        }
    }
    public Contact[] getContacts(){
        return contacts;
    }
    public void allInfoContact(){
        int count = 0;
        System.out.println("=== Список контактов ===");
        for(Contact contact: contacts){
            if (contact != null) {
                System.out.println("ID: "+contact.getID()+ "|" + contact);
                count++;
            }

        }
        System.out.println("Общее кол-во контактов: " + count);
    }


}

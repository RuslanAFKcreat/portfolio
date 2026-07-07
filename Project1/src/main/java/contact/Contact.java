package main.java.contact;

import java.util.Objects;


public class Contact {

    private String name;
    private String post;
    private String dataR;
    private String phone;
    private String mail;
    private static int  size;
    private final int ID;
    public Contact(String name , String post, String dataR, String phone, String mail) {
        this.name = name;
        this.post = post;
        this.dataR = dataR;
        this.phone = phone;
        this.mail = mail;
        this.ID=++size;
    }
    public Contact(int id){
        ID = id;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public String getDataR() {
        return dataR;
    }

    public void setDataR(String dataR) {
        this.dataR = dataR;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }
    public int getID(){
        return ID;
    }
    public int getSize(){
        return size;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Contact contact = (Contact) o;
        return Objects.equals(name, contact.name) && Objects.equals(post, contact.post) && Objects.equals(dataR, contact.dataR) && Objects.equals(phone, contact.phone) && Objects.equals(mail, contact.mail);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, post, dataR, phone, mail);
    }

    @Override
    public String toString() {
        return "Контакт: " +
                "name='" + name + '\'' +
                ", post='" + post + '\'' +
                ", dataR='" + dataR + '\'' +
                ", phone='" + phone + '\'' +
                ", mail='" + mail + '\'';
    }
}

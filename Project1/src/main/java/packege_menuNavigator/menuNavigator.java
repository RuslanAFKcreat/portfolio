package main.java.packege_menuNavigator;
import main.java.packege_addressBook.AddressBook;

import java.util.Scanner;

public class menuNavigator {
    private AddressBook addressBook = new AddressBook();
    int num;
    Scanner scanner = new Scanner(System.in);
    public void StartMenu() {
        do {
            System.out.print("Адресная книга\n" +
                    "1 – новый контакт\n" +
                    "2 – удаление существующего контакта\n" +
                    "3 – вывод всех контактов\n" +
                    "4 – завершение работы\n" );
            System.out.print("Введите нужную опцию и нажмите Enter [1..4]:");
            num = scanner.nextInt();
            if(num == 1){
                addNewContact();
            }else if(num == 2){
                deleteContact();
                System.out.println("Контакт удален");
            }else if(num == 3){
                addressBook.allInfoContact();
            }else if(num == 4){
                System.out.println("Завершение работы!");
                break;
            }else{
                System.out.println("Введите корректное число! ");

            }

        } while (num!=4);
    }
    public void addNewContact(){
        Scanner scanner1 = new Scanner(System.in);
        System.out.println("Новый контакт: ");
        System.out.print("Введите Ф.И.О: ");
        String name = scanner1.nextLine();

        System.out.print("Введите вашу должновсть: ");
        String post = scanner1.nextLine();

        System.out.print("Введтите вашу дату рождения: ");
        String dataR = scanner1.nextLine();

        System.out.print("Введите номер телефона: ");
        String phone = scanner1.nextLine();

        System.out.print("Введите вашу почту: ");
        String email = scanner1.nextLine();
        addressBook.addContact(name, post, dataR, phone, email);

    }
    public void deleteContact(){
        int delnum;
        System.out.println("Удаление существующего контакта");
        System.out.println("Введите ID контакта: ");
        delnum = scanner.nextInt();
        scanner.nextLine();
        addressBook.delContact(delnum);
    }
}


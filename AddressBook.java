import java.io.*;
import java.util.*;

class Contact {
    String name;
    String phone;
    String email;

    Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String toString() {
        return name + " | " + phone + " | " + email;
    }
}

public class AddressBook {

    static final String FILE = "contacts.csv";

    // read all contacts from the csv file
    static ArrayList<Contact> readContacts() {
        ArrayList<Contact> list = new ArrayList<>();
        File f = new File(FILE);
        if (!f.exists()) {
            return list;
        }
        try {
            BufferedReader br = new BufferedReader(new FileReader(f));
            String line = br.readLine();
            while (line != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    list.add(new Contact(parts[0], parts[1], parts[2]));
                }
                line = br.readLine();
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }
        return list;
    }

    // add one contact at the end of the file
    static void writeContact(Contact c) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true));
            bw.write(c.name + "," + c.phone + "," + c.email);
            bw.newLine();
            bw.close();
        } catch (IOException e) {
            System.out.println("Could not write file: " + e.getMessage());
        }
    }

    static void addContact(Scanner sc) {
        System.out.print("Enter name: ");
        String name = sc.nextLine().replace(",", " ");
        System.out.print("Enter phone: ");
        String phone = sc.nextLine().replace(",", " ");
        System.out.print("Enter email: ");
        String email = sc.nextLine().replace(",", " ");

        if (name.trim().isEmpty()) {
            System.out.println("Name can't be empty!");
            return;
        }

        writeContact(new Contact(name, phone, email));
        System.out.println("Contact added.");
    }

    static void listContacts() {
        ArrayList<Contact> list = readContacts();
        if (list.size() == 0) {
            System.out.println("No contacts yet.");
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            System.out.println((i + 1) + ". " + list.get(i));
        }
    }

    static void searchContact(Scanner sc) {
        System.out.print("Enter name to search: ");
        String key = sc.nextLine().toLowerCase();

        boolean found = false;
        for (Contact c : readContacts()) {
            if (c.name.toLowerCase().contains(key)
                    || c.phone.contains(key)
                    || c.email.toLowerCase().contains(key)) {
                System.out.println(c);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No contact found.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        while (choice != 4) {
            System.out.println();
            System.out.println("===== Address Book =====");
            System.out.println("1. Add contact");
            System.out.println("2. List contacts");
            System.out.println("3. Search contact");
            System.out.println("4. Exit");
            System.out.print("Your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                choice = 0;
            }

            if (choice == 1) {
                addContact(sc);
            } else if (choice == 2) {
                listContacts();
            } else if (choice == 3) {
                searchContact(sc);
            } else if (choice == 4) {
                System.out.println("Bye!");
            } else {
                System.out.println("Invalid choice, try again.");
            }
        }
        sc.close();
    }
}

import java.util.*;

class Contact{
	String ContactId;
	String names;
	String phoneNumbers;
	String companies;
	double salaries;
	String birthdays;
	
	public Contact(String ContactId, String names, String phoneNumbers, String companies, double salaries, String birthdays){
		this.ContactId = ContactId;
		this.names = names;
		this.phoneNumbers = phoneNumbers;
		this.companies = companies;
		this.salaries = salaries;
		this.birthdays = birthdays;
		
		}
	}
class Ifriend {
    static Scanner input = new Scanner(System.in);
    
    static Contact[] contacts= new Contact[100];
    static int contactCount = 0;


    public static void main(String[] args) {
        while (true) {
            clearConsole();
            printHeader();
            displayMainMenu();

            System.out.print("Enter an Option to Continue > ");
            int num = readInt();
            System.out.println();

            switch (num) {
                case 1: addcontacts();    break;
                case 2: updatecontats();  break;
                case 3: deletecontacts(); break;
                case 4: searchcontacts(); break;
                case 5: listcontacts();   break;
                case 6:
                    System.out.println("Exiting Programme");
                    return;
                default:
                    System.out.println("Invalid option");
                    pause();
            }
        }
    }

  static void printHeader() {
        System.out.println("===========================================");
        System.out.println("||      IFRIEND CONTACT ORGANIZER        ||");
        System.out.println("===========================================");
    }

    static void displayMainMenu() {
        System.out.println();
        System.out.println("[01] ADD CONTACTS ");
        System.out.println();
        System.out.println("[02] UPDATE CONTACTS");
        System.out.println();
        System.out.println("[03] DELETE CONTACTS");
        System.out.println();
        System.out.println("[04] SEARCH CONTACTS");
        System.out.println();
        System.out.println("[05] LIST CONTACT");
        System.out.println();
        System.out.println("[06] EXIT");
        System.out.println();
        System.out.println("---------------------------------");
        System.out.println();
    }

    
    public static void addcontacts() {
        clearConsole();
        System.out.println("+--------------------------------------------------+");
        System.out.println("|              Add Contact to the list              |");
        System.out.println("+--------------------------------------------------+");

        boolean addAnother = true;
        while (addAnother) {
            if (contactCount >= 100) {
                System.out.println("Contact list is full!");
                pause();
                return;
            }

            
            String newID = generateContactID();
            System.out.println("\n " + newID);
            System.out.println("=======\n");

            
            System.out.print("Name              : ");
            String name = input.nextLine().trim();

            String phone = "";
            boolean validPhone = false;
            while (!validPhone) {
                System.out.print("Phone Number      : ");
                phone = input.nextLine().trim();
                if (isValidPhone(phone)) {
                    validPhone = true;
                } else {
                    System.out.println("        Invalid phone number...");
                    System.out.print("Do you want to add phone number again (Y/N): ");
                    String retry = input.nextLine().trim().toUpperCase();
                    if (!retry.equals("Y")) {
                        return; 
                    }
                    
                    System.out.print("\033[3A");
                    System.out.print("\033[0J");
                    System.out.println("Name              : " + name);
                    System.out.print("Phone Number      : ");
                    phone = input.nextLine().trim();
                    if (isValidPhone(phone)) validPhone = true;
                    else { System.out.println("        Invalid phone number..."); return; }
                }
            }

            
            System.out.print("Company Name      : ");
            String company = input.nextLine().trim();

            
            double salary = 0;
            while (true) {
                System.out.print("Salary            : ");
                try {
                    salary = Double.parseDouble(input.nextLine().trim());
                    if (salary > 0) break;
                    System.out.println("Salary must be a positive value.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid salary. Please enter a positive number.");
                }
            }

            
            String birthday = "";
            boolean validBday = false;
            while (!validBday) {
                System.out.print("B'Day(YYYY-MM-DD) : ");
                birthday = input.nextLine().trim();
                int bdayResult = isValidBirthday(birthday);
                if (bdayResult == 0) {
                    validBday = true;
                } else if (bdayResult == 1) {
                    System.out.println("        Invalid Birthday...");
                    System.out.print("Do you want to input birthday again (Y/N): ");
                    String retry = input.nextLine().trim().toUpperCase();
                    if (!retry.equals("Y")) return;
                } else {
                    System.out.println("        Invalid Birthday... (future date not allowed)");
                    System.out.print("Do you want to input birthday again (Y/N): ");
                    String retry = input.nextLine().trim().toUpperCase();
                    if (!retry.equals("Y")) return;
                }
            }

            
            

            System.out.println("\n        Contact has been added successfully...\n");

            System.out.print("Do you want to add another Contact (Y/N): ");
            String cont = input.nextLine().trim().toUpperCase();
            if (!cont.equals("Y")) {
                addAnother = false;
            } else {
                clearConsole();
                System.out.println("+--------------------------------------------------+");
                System.out.println("|              Add Contact to the list              |");
                System.out.println("+--------------------------------------------------+");
            }
        }
    }

   
    public static void updatecontats() {
        clearConsole();
        System.out.println("+--------------------------------------------------+");
        System.out.println("|                  UPDATE Contact                   |");
        System.out.println("+--------------------------------------------------+");

        boolean updateAnother = true;
        while (updateAnother) {
            System.out.print("\nSearch Contact by Name or Phone Number - ");
            String query = input.nextLine().trim();

            int idx = findContact(query);
            if (idx == -1) {
                System.out.println("        No contact found for " + query + "...");
                System.out.print("Do you want to try a new search (Y/N): ");
                String retry = input.nextLine().trim().toUpperCase();
                if (!retry.equals("Y")) return;
                continue;
            }

            printContactDetails(idx);

            System.out.println("\nWhat do you want to update...\n");
            System.out.println("        [01] Name");
            System.out.println("        [02] Phone Number");
            System.out.println("        [03] Company Name");
            System.out.println("        [04] Salary");
            System.out.print("\nEnter an option to continue -> ");
            int opt = readInt();

            switch (opt) {
                case 1:
                    System.out.println("\n Update Name");
                    System.out.println(" =============\n");
                    System.out.print("Input new name - ");
                    contacts[idx].names = input.nextLine().trim();
                    System.out.println("\n        Contact has been update succesfully...");
                    break;
                case 2:
                    System.out.println("\n Update Phone Number");
                    System.out.println(" ====================\n");
                    String newPhone = "";
                    boolean valid = false;
                    while (!valid) {
                        System.out.print("Input new phone number - ");
                        newPhone = input.nextLine().trim();
                        if (isValidPhone(newPhone)) { valid = true; }
                        else {
                            System.out.println("        Invalid phone number...");
                            System.out.print("Do you want to add phone number again (Y/N): ");
                            if (!input.nextLine().trim().toUpperCase().equals("Y")) return;
                        }
                    }
                    contacts[idx].phoneNumbers = newPhone;
                    System.out.println("\n        Contact has been update succesfully...");
                    break;
                case 3:
                    System.out.println("\n Update Company Name");
                    System.out.println(" ====================\n");
                    System.out.print("Input new company name - ");
                    contacts[idx].companies = input.nextLine().trim();
                    System.out.println("\n        Contact has been update succesfully...");
                    break;
                case 4:
                    System.out.println("\n Update Salary");
                    System.out.println(" ==============\n");
                    double newSalary = 0;
                    while (true) {
                        System.out.print("Input new salary - ");
                        try {
                            newSalary = Double.parseDouble(input.nextLine().trim());
                            if (newSalary > 0) break;
                            System.out.println("Salary must be a positive value.");
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid salary.");
                        }
                    }
                    contacts[idx].salaries = newSalary;
                    System.out.println("\n        Contact has been update succesfully...");
                    break;
                default:
                    System.out.println("Invalid option.");
            }

            System.out.print("\nDo you want to update another Contact (Y/N): ");
            String cont = input.nextLine().trim().toUpperCase();
            if (!cont.equals("Y")) {
                updateAnother = false;
            } else {
                clearConsole();
                System.out.println("+--------------------------------------------------+");
                System.out.println("|                  UPDATE Contact                   |");
                System.out.println("+--------------------------------------------------+");
            }
        }
    }

   
   
   
    public static void deletecontacts() {
        clearConsole();
        System.out.println("+--------------------------------------------------+");
        System.out.println("|                  DELETE Contact                   |");
        System.out.println("+--------------------------------------------------+");

        boolean deleteAnother = true;
        while (deleteAnother) {
            System.out.print("\nSearch Contact by Name or Phone Number - ");
            String query = input.nextLine().trim();

            
            if (query.matches("\\d+") && !isValidPhone(query)) {
                System.out.println("        Invalid phone number...");
                System.out.print("Do you want to try again (Y/N): ");
                if (!input.nextLine().trim().toUpperCase().equals("Y")) return;
                continue;
            }

            int idx = findContact(query);
            if (idx == -1) {
                System.out.println("        No contact found for " + query + "...");
                System.out.print("Do you want to delete another Contact (Y/N): ");
                String retry = input.nextLine().trim().toUpperCase();
                if (!retry.equals("Y")) return;
                continue;
            }

            printContactDetails(idx);

            System.out.print("\nDo you want to delete this Contact (Y/N): ");
            String confirm = input.nextLine().trim().toUpperCase();
            if (confirm.equals("Y")) {
                removeContact(idx);
                System.out.println("\n        Customer has been deleted successfuly...\n");
            } else {
                System.out.println("\n        Contact was NOT deleted.\n");
            }

            System.out.print("Do you want to delete another Contact (Y/N): ");
            String cont = input.nextLine().trim().toUpperCase();
            if (!cont.equals("Y")) {
                deleteAnother = false;
            } else {
                clearConsole();
                System.out.println("+--------------------------------------------------+");
                System.out.println("|                  DELETE Contact                   |");
                System.out.println("+--------------------------------------------------+");
            }
        }
    }

    
    
        public static void searchcontacts() {
        clearConsole();
        System.out.println("+--------------------------------------------------+");
        System.out.println("|                  SEARCH Contact                   |");
        System.out.println("+--------------------------------------------------+");

        boolean searchAnother = true;
        while (searchAnother) {
            System.out.print("\nSearch Contact by Name or Phone Number - ");
            String query = input.nextLine().trim();

            
            if (query.matches("\\d+") && !isValidPhone(query)) {
                System.out.println("        Invalid phone number...");
                System.out.print("Do you want to try a new search (Y/N): ");
                if (!input.nextLine().trim().toUpperCase().equals("Y")) return;
                continue;
            }

            int idx = findContact(query);
            if (idx == -1) {
                System.out.println("\n        No contact foud for " + query + "...\n");
                System.out.print("Do you want to try a new search (Y/N): ");
                String retry = input.nextLine().trim().toUpperCase();
                if (!retry.equals("Y")) return;
                continue;
            }

            printContactDetails(idx);

            System.out.print("\nDo you want to search another contact (Y/N): ");
            String cont = input.nextLine().trim().toUpperCase();
            if (!cont.equals("Y")) {
                searchAnother = false;
            } else {
                clearConsole();
                System.out.println("+--------------------------------------------------+");
                System.out.println("|                  SEARCH Contact                   |");
                System.out.println("+--------------------------------------------------+");
            }
        }
    }

    
    
    public static void listcontacts() {
        clearConsole();
        System.out.println("+------------------------------------------+");
        System.out.println("|               SORT Contact                |");
        System.out.println("+------------------------------------------+");
        System.out.println();
        System.out.println("        [01] Sorting by Name");
        System.out.println();
        System.out.println("        [02] Sorting by Salary");
        System.out.println();
        System.out.println("        [03] Sorting by Birthday");
        System.out.println();
        System.out.print("Enter an option to continue -> ");
        int opt = readInt();

        if (contactCount == 0) {
            System.out.println("\nNo contacts found.");
            pause();
            return;
        }

        
        int[] order = new int[contactCount];
        for (int i = 0; i < contactCount; i++) order[i] = i;

        String title = "";
        if (opt == 1) {
            title = "List Contact by Name";
            bubbleSortByName(order);
        } else if (opt == 2) {
            title = "List Contact by Salary";
            bubbleSortBySalary(order);
        } else if (opt == 3) {
            title = "List Contact by Birthday";
            bubbleSortByBirthday(order);
        } else {
            System.out.println("Invalid option.");
            pause();
            return;
        }

        clearConsole();
        System.out.println("+--------------------------------------------------+");
        System.out.println("|              " + padRight(title, 36) + "|");
        System.out.println("+--------------------------------------------------+");
        System.out.println();


        String line = "+-----------+----------+--------------+----------+----------+------------+";
        System.out.println(line);
        System.out.printf("| %-9s | %-8s | %-12s | %-8s | %-8s | %-10s |%n",
                "Contact ID", "Name", "Phone Number", "Company", "Salary", "Birthday");
        System.out.println(line);

        for (int i = 0; i < contactCount; i++) {
            int k = order[i];
            System.out.printf("| %-9s | %-8s | %-12s | %-8s | %-8.1f | %-10s |%n",
                    contacts[k].ContactId, contacts[k].names, contacts[k].phoneNumbers,
                    contacts[k].companies, contacts[k].salaries, contacts[k].birthdays);
        }
        System.out.println(line);

        System.out.print("\nDo you want to go Home Page (Y/N): ");
        input.nextLine().trim();
    }


    static void bubbleSortByName(int[] order) {
        int n = order.length;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (contacts[order[j]].names.compareToIgnoreCase(contacts[order[j + 1]].names) > 0) {
                    int tmp = order[j]; order[j] = order[j + 1]; order[j + 1] = tmp;
                }
    }

    static void bubbleSortBySalary(int[] order) {
        int n = order.length;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (contacts[order[j]].salaries > contacts[order[j + 1]].salaries) {
                    int tmp = order[j]; order[j] = order[j + 1]; order[j + 1] = tmp;
                }
    }

    static void bubbleSortByBirthday(int[] order) {
        int n = order.length;
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (contacts[order[j]].birthdays.compareTo(contacts[order[j + 1]].birthdays) > 0) {
                    int tmp = order[j]; order[j] = order[j + 1]; order[j + 1] = tmp;
                }
    }



    static String generateContactID() {
        int max = 0;
        for (int i = 0; i < contactCount; i++) {
            int num = Integer.parseInt(contacts[i].ContactId.substring(1));
            if (num > max) max = num;
        }
        int next = max + 1;
        return String.format("C%04d", next);
    }

    static int findContact(String query) {
        for (int i = 0; i < contactCount; i++) {
            if (contacts[i].names.equalsIgnoreCase(query) || contacts[i].phoneNumbers.equals(query)) {
                return i;
            }
        }
        return -1;
    }

    static void removeContact(int idx) {
        for (int i = idx; i < contactCount - 1; i++) {
           contacts[i]=contacts[i+1];
        }
        contacts[contactCount-1] = null;
        contactCount--;
    }

    static void printContactDetails(int idx) {
        System.out.println();
        System.out.printf("        Contact ID       : %s%n", contacts[idx].ContactId);
        System.out.printf("        Name             : %s%n", contacts[idx].names);
        System.out.printf("        Phone Number     : %s%n", contacts[idx].phoneNumbers);
        System.out.printf("        Company Name     : %s%n", contacts[idx].companies);
        System.out.printf("        Slary            : %.1f%n", contacts[idx].salaries);
        System.out.printf("        B'Day(YYYY-MM-DD): %s%n", contacts[idx].birthdays);
        System.out.println();
    }

    static boolean isValidPhone(String phone) {
        if (phone == null || phone.length() != 10) return false;
        if (phone.charAt(0) != '0') return false;
        for (char c : phone.toCharArray())
            if (!Character.isDigit(c)) return false;
        return true;
    }

   
    static int isValidBirthday(String bday) {
        if (bday == null || bday.length() != 10) return 1;
        if (bday.charAt(4) != '-' || bday.charAt(7) != '-') return 1;
        try {
            int year  = Integer.parseInt(bday.substring(0, 4));
            int month = Integer.parseInt(bday.substring(5, 7));
            int day   = Integer.parseInt(bday.substring(8, 10));

            if (month < 1 || month > 12) return 1;
            if (day < 1 || day > daysInMonth(month, year)) return 1;

            
            Calendar today = Calendar.getInstance();
            int ty = today.get(Calendar.YEAR);
            int tm = today.get(Calendar.MONTH) + 1;
            int td = today.get(Calendar.DAY_OF_MONTH);

            if (year > ty) return 2;
            if (year == ty && month > tm) return 2;
            if (year == ty && month == tm && day > td) return 2;

            return 0;
        } catch (NumberFormatException e) {
            return 1;
        }
    }

    static int daysInMonth(int month, int year) {
        if (month == 2) {
            boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
            return leap ? 29 : 28;
        }
        if (month == 4 || month == 6 || month == 9 || month == 11) return 30;
        return 31;
    }

    
    static int readInt() {
        while (true) {
            try {
                String line = input.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    static String padRight(String s, int n) {
        if (s.length() >= n) return s;
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < n) sb.append(' ');
        return sb.toString();
    }

    public static void pause() {
        System.out.println("Press Enter to Continue...");
        input.nextLine();
    }

    public final static void clearConsole() {
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            e.printStackTrace();
        }
    }
}

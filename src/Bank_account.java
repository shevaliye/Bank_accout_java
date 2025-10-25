import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class Bank_account {
    private final ArrayList<Account> accounts = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);
    private final ArrayList<Transaction> transactions = new ArrayList<>();
    public void menu(){
        while(true) {
            System.out.println("""
                    ===Банковский счёт===
                    0 - открыть счёт
                    1 - положить деньги
                    2 - снять деньги
                    3 - показать баланс
                    4 - вывести список транзакций
                    5 - искать по атрибутам
                    6 - перевод между аккаунтами
                    7 - Выход""");
            String input = scanner.nextLine().trim();
            switch (input) {
                case ("0"):
                    add_account();
                    break;
                case ("1"):
                    put_money();
                    break;
                case ("2"):
                    get_money();
                    break;
                case ("3"):
                    show_balance();
                    break;
                case ("4"):
                    show_transactions();
                    break;
                case ("5"):
                    search_by_attributes();
                    break;
                case("6"):
                    translation();
                    break;
                case("7"):
                    System.out.println("До свидания!");
                    System.exit(0);
                default:
                    System.out.println("Введите цифру от 0 до 6");
            }
        }
    }
    private void add_account(){
        System.out.print("Введите название счёта: ");
        String name = scanner.nextLine().trim();
        boolean flag = true;
        int hash = name.hashCode();
        for(Account c:accounts){
            if(c.getHash() == hash){
                if(name.equals(c.getName())){
                    flag = false;
                }
            }
        }
        if(flag) {
            accounts.add(new Account(name));
            System.out.println("Вы успешно создали аккаунт "+"\"" + name + "\"");
        }
        else{
            System.out.println("Такое название уже существует");
            add_account();
        }
    }

    private void put_money(){
        if(!accounts.isEmpty()) {
            boolean success = false;
            while(!success) {
                System.out.print("Введите название счёта и сумму: ");
                String name = scanner.next();
                int hash = name.hashCode();
                try {
                    int summ = scanner.nextInt();
                    if(summ<=0){
                        System.out.println("Неверная сумма");
                        continue;
                    }
                    boolean flag = true;
                    for (Account c:accounts) {
                        if (hash == c.getHash()) {
                            if(name.equals(c.getName())) {
                                c.deposit(summ);
                                transactions.add(new Transaction(1,1,name,summ));
                                System.out.println("Сумма успешно внесена на аккаунт: " + "\"" + name + "\"");
                                flag = false;
                                success = true;
                                break;
                            }
                        }
                    }
                    if (flag) {
                        System.out.println("Неверное название");
                    }

                }
                catch (InputMismatchException e) {
                    System.out.println("Неверная сумма");
                    scanner.nextLine();
                }
            }
            scanner.nextLine();

        }
        else{
            System.out.println("Нет аккаунтов");
        }
    }

    private void get_money(){
        if(!accounts.isEmpty()) {
            boolean success = false;
            while(!success) {
                try {
                    System.out.print("Введите название счёта и сумму для списания: ");
                    String name = scanner.next();
                    int summ = scanner.nextInt();
                    scanner.nextLine();
                    if(summ<=0){
                        System.out.println("Неверная сумма");
                        continue;
                    }
                    int hash = name.hashCode();
                    boolean flag = true;
                    for (Account c : accounts) {
                        if (hash == c.getHash()) {
                            if (name.equals(c.getName())) {
                                boolean res = c.withdraw(summ);
                                if(res) {
                                    transactions.add(new Transaction(2, 1,name,summ));
                                }
                                else {
                                    while(!res) {
                                        transactions.add(new Transaction(2, 2, name, summ));
                                        summ = scanner.nextInt();
                                        scanner.nextLine();
                                        res = c.withdraw(summ);
                                        if(res){
                                            transactions.add(new Transaction(2, 1,name,summ));
                                        }
                                    }
                                }

                                flag = false;
                                success = true;
                            }
                        }
                    }
                    if (flag) {
                        System.out.println("Неверное название");
                    }
                }
                catch (InputMismatchException e){
                    System.out.println("Неверная сумма");
                    scanner.nextLine();
                }
            }
        }
        else{
            System.out.println("Нет аккаунтов");
        }
    }

    private void show_balance(){
        if(!accounts.isEmpty()) {
            System.out.print("Введите название счёта: ");
            String name = scanner.nextLine();
            int hash = name.hashCode();
            boolean flag = true;
            for (Account c:accounts) {
                if (hash == c.getHash()) {
                    if(name.equals(c.getName())) {
                        c.show_balance();
                        flag = false;
                        break;
                    }
                }
            }
            if (flag) {
                System.out.println("Неверное название");
                show_balance();
            }
        }
        else{
            System.out.println("Нет аккаунтов");
        }
    }

    private void translation(){
        if(accounts.size() > 1) {

            boolean success = false;
            while(!success) {
                try {
                    System.out.print("Введите два аккаунта, с какого и на какой соответственно будете переводить деньги, а также сумму: ");
                    String name1 = scanner.next();
                    String name2 = scanner.next();
                    int summ = scanner.nextInt();
                    scanner.nextLine();
                    if(summ<=0){
                        System.out.println("Неверная сумма");
                        continue;
                    }
                    if(name1.equals(name2)){
                        System.out.println("Нельзя переводить на этот же счёт!");
                        continue;
                    }
                    int hash1 = name1.hashCode();
                    int hash2 = name2.hashCode();
                    boolean flag1 = true;
                    boolean flag2 = true;
                    Account acc1 = null;
                    Account acc2 = null;
                    for (Account c : accounts) {
                        if (c.getHash() == hash1) {
                            if (name1.equals(c.getName())) {
                                acc1 = c;
                                flag1 = false;
                            }
                        }
                        if (c.getHash() == hash2) {
                            if (name2.equals(c.getName())) {
                                acc2 = c;
                                flag2 = false;
                            }
                        }
                        if (!flag1 && !flag2) {
                            boolean res = acc1.translation(acc2, summ);
                            if(res) {
                                transactions.add(new Transaction(1,name1,name2,summ));
                                System.out.println("Вы успешно перевели " + summ + " с аккаунта " + "\"" + name1 + "\"" + " на аккаунт " + "\"" + name2 + "\"");
                                success = true;
                                break;
                            }
                            else{
                                transactions.add(new Transaction(2,name1,name2,summ));
                            }
                        }
                    }
                    if (flag1 || flag2) {
                        System.out.println("Неверные данные");
                    }
                }
                catch (InputMismatchException e){
                    System.out.println("Неверная сумма");
                    System.out.print("Введите верную сумму: ");
                    scanner.nextLine();
                }
            }
        }
        else{
            System.out.println("Необходимо минимум 2 аккаунта");
        }

    }


    private void show_transactions() {
        if(!transactions.isEmpty()) {
            System.out.println("~~~Транзакции~~~");
            for (Transaction c : transactions) {
                print_transaction(c);
            }
        }
        else{
            System.out.println("Пока нет транзакций!");
        }
    }
    private void print_transaction(Transaction c){
        if(c.getType() == 1){
            if(c.getStatus() == 1){
                System.out.println("Вы успешно перевели "+c.getSumm()+" на аккаунт "+"\""+c.getName1()+"\""+" | "+c.getDate());
            }
        }
        else if(c.getType() == 2){
            if(c.getStatus() == 1){
                System.out.println("Вы успешно сняли "+c.getSumm()+" с аккаунта "+"\""+c.getName1()+"\""+" | "+c.getDate());
            }
            if(c.getStatus() == 2){
                System.out.println("Не удалось снять "+c.getSumm()+" с аккаунта "+"\""+c.getName1()+"\""+" | "+c.getDate());
            }
        }
        else{
            if(c.getStatus() == 1){
                System.out.println("Вы успешно перевели " + c.getSumm() + " с аккаунта " + "\"" + c.getName1() + "\"" + " на аккаунт " + "\"" + c.getName2() + "\"");
            }
            if(c.getStatus() == 2){
                System.out.println("Не удалось перевести " + c.getSumm() + " с аккаунта " + "\"" + c.getName1() + "\"" + " на аккаунт " + "\"" + c.getName2() + "\"");
            }
        }
    }

    private void search_by_attributes(){
        if(!transactions.isEmpty()) {
            boolean flag = true;
            while (flag) {
                System.out.println("""
                        ~~~Поиск транзакций~~~
                        0 - по типу операции
                        1 - по сумме
                        2 - по дате
                        3 - назад""");
                String input = scanner.nextLine().trim();
                switch (input) {
                    case ("0"):
                        search_by_type();
                        break;
                    case ("1"):
                        search_by_summ();
                        break;
                    case ("2"):
                        search_by_date();
                        break;
                    case ("3"):
                        flag = false;
                        break;
                    default:
                        System.out.println("Введите цифру от 0 до 3");
                }
            }
        }
        else{
            System.out.println("Пока нет транзакций!");
        }
    }
    private void search_by_type(){
        boolean flag = true;
        while(flag) {
            System.out.println("""
                    ~~~Поиск по типу операции~~~
                    0 - депозит
                    1 - снятие
                    2 - перевод
                    3 - назад""");
            String input = scanner.nextLine().trim();
            switch (input) {
                case ("0"):
                    System.out.println("~~~Депозиты~~~");
                    int count = 0;
                    for (Transaction c : transactions) {
                        if (c.getType() == 1) {
                            print_transaction(c);
                            count++;
                        }
                    }
                    if(count == 0){
                        System.out.println("Нет таких транзакций!");
                    }
                    break;
                case ("1"):
                    System.out.println("~~~Снятия~~~");
                    int count1 = 0;
                    for (Transaction c : transactions) {
                        if (c.getType() == 2) {
                            print_transaction(c);
                            count1++;
                        }
                    }
                    if(count1 == 0){
                        System.out.println("Нет таких транзакций!");
                    }
                    break;
                case ("2"):
                    System.out.println("~~~Переводы~~~");
                    int count2 = 0;
                    for (Transaction c : transactions) {
                        if (c.getType() == 3) {
                            print_transaction(c);
                            count2++;
                        }
                    }
                    if(count2 == 0){
                        System.out.println("Нет таких транзакций!");
                    }
                    break;
                case ("3"):
                    flag = false;
                    break;
                default:
                    System.out.println("Введите цифру от 0 до 3");
            }
        }
    }

    private void search_by_summ(){
        System.out.println("~~~Поиск по сумме~~~");
        boolean success = false;
        while(!success) {
            try {
                System.out.print("Введите две суммы, чтобы вывести транзакции их в диапазоне: ");
                int summ1 = scanner.nextInt();
                int summ2 = scanner.nextInt();
                if(summ1 > summ2){
                    int temp = summ1;
                    summ1 = summ2;
                    summ2 = temp;
                }
                scanner.nextLine();
                int count = 0;
                for(Transaction c:transactions){
                    if(c.getSumm()>=summ1 && c.getSumm()<=summ2){
                        print_transaction(c);
                        count++;
                    }
                }
                if(count == 0){
                    System.out.println("Нет таких транзакций!");
                }
                success = true;
            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Неверные данные");
            }
        }
    }

    public void search_by_date() {
        System.out.println("~~~поиск по дате~~~");

        LocalDate searchDate = getValidDate();

        int count = 0;

        for(Transaction c:transactions)
        {
            if(searchDate.equals(c.getDate())){
                count++;
                print_transaction(c);
            }
        }
        if(count == 0){
            System.out.println("Нет таких транзакций!");
        }
    }

    private LocalDate getValidDate() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        while (true) {
            try {
                System.out.print("Введите дату в формате ДД.ММ.ГГГГ: ");
                String dateInput = scanner.nextLine().trim();

                // Проверка формата
                if (!dateInput.matches("\\d{2}\\.\\d{2}\\.\\d{4}")) {
                    System.out.println("Неверный формат даты");
                    continue;
                }

                return LocalDate.parse(dateInput, dateFormatter);

            } catch (DateTimeParseException e) {
                System.out.println("Ошибка: Неверная дата. Проверьте правильность ввода!");
            }
        }
    }
}
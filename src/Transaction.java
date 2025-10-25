import java.time.LocalDate;
public class Transaction {
    private LocalDate date;
    private int status; // 1 - success, 2 - failed
    private int type; //1 - deposit, 2 - withdrawal, 3 - transfer
    private int summ;
    private String name1, name2;

    Transaction(int type, int status, String name, int summ){
        if(type == 1){
            name1 = name;
            this.summ = summ;
            this.type = type;
            this.status = status;
            date = LocalDate.now();
        }
        else if(type == 2){
            name1 = name;
            this.summ = summ;
            this.type = type;
            this.status = status;
            date = LocalDate.now();
        }
    }
    Transaction(int status, String name1, String name2, int summ){
        type = 3;
        this.name1 = name1;
        this.name2 = name2;
        this.summ = summ;
        this.status = status;
        date = LocalDate.now();
    }

    public LocalDate getDate() {
        return date;
    }

    public String getName2() {
        return name2;
    }

    public String getName1() {
        return name1;
    }

    public int getSumm() {
        return summ;
    }

    public int getType() {
        return type;
    }

    public int getStatus() {
        return status;
    }
}

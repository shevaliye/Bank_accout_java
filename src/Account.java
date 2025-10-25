public class Account {
    private final String name;
    private int balance;
    private final int hash;

    Account(String name){
        this.name = name;
        hash = name.hashCode();
    }
    public boolean translation(Account acc, int summ){
        if(summ <= this.balance){
            acc.balance+=summ;
            this.balance-=summ;
            return true;
        }
        else{
            System.out.println("Недостаточно средств");
            return false;
        }
    }
    public int getHash(){
        return hash;
    }
    public String getName(){
        return name;
    }

    public void show_balance(){
        System.out.println("на вашем счёту "+"\"" + name + "\""+" "+balance+" рублей");
    }
    public void deposit(int summ)
    {
        balance+=summ;
    }
    public boolean withdraw(int summ)
    {
        if(balance >= summ){
            System.out.println("Вы успешно сняли "+summ+" рублей c аккаунта: "+"\"" + name + "\"");
            balance-= summ;
            return true;
        }
        else{
            System.out.print("На аккаунте "+"\"" + name + "\""+" недостаточно средств, введите другую сумму: ");
            return false;
        }
    }

}

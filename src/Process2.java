import java.util.ArrayList;

public class Process2 {
    public static ArrayList<String> senderArrayList = new ArrayList<>();
    public static ArrayList<String> receiverArrayList = new ArrayList<>();
    public static ArrayList<String> moneyArrayList = new ArrayList<>();

    public void initfunction(ArrayList<String> senderArrayList, ArrayList<String> receiverArrayList, ArrayList<String> moneyArrayList) {
        this.senderArrayList.addAll(senderArrayList);
        this.receiverArrayList.addAll(receiverArrayList);
        this.moneyArrayList.addAll(moneyArrayList);
        processClass();

    }public void processClass() {
        int size = senderArrayList.size();
        if (size !=0) {
            for (int i = 0; i < size - 1; i++) {
                String sender, rsever, money, sender2, rsever2, money2;
                sender = senderArrayList.get(i);
                rsever = receiverArrayList.get(i);
                money = moneyArrayList.get(i);
                for (int j = 1 + i; j < senderArrayList.size(); j++) {
                    sender2 = senderArrayList.get(j);
                    rsever2 = receiverArrayList.get(j);
                    money2 = moneyArrayList.get(j);
                    if (!sender.equals(rsever2) && rsever.equals(sender2)) {
                        if (Integer.parseInt(money) > Integer.parseInt(money2)) {
                            String n = receiverArrayList.get(i); receiverArrayList.set(i, n);
                            String r = senderArrayList.get(i);   senderArrayList.set(j, r);
                            String p = senderArrayList.get(i);   senderArrayList.set(j, p);
                            String s = receiverArrayList.get(j); receiverArrayList.set(j, s);
                            int m = Integer.parseInt(money);     int m1 = Integer.parseInt(money2);
                            int m2 = m - m1;
                            String mm = String.valueOf(m2);
                            moneyArrayList.set(i, mm);
                            moneyArrayList.set(j, money2);
                            i = -1;
                            break;
                        } else if (Integer.parseInt(money) < Integer.parseInt(money2)) {
                            String n = senderArrayList.get(i);   senderArrayList.set(i, n);
                            String r = receiverArrayList.get(j); receiverArrayList.set(i, r);
                            String s = senderArrayList.get(j);   senderArrayList.set(j, s);
                            String u = receiverArrayList.get(j); receiverArrayList.set(j, u);
                            int m = Integer.parseInt(money);     int m1 = Integer.parseInt(money2);
                            int m2 = m1 - m;
                            String mm = String.valueOf(m2);
                            moneyArrayList.set(j, mm);
                            moneyArrayList.set(i, money);
                            i = -1;
                            break;
                        }
                    }
                }
            }
        }
        processClass2();
    }public void processClass2(){
        if(senderArrayList.size()>0) {
            for (int i = 0; i < (senderArrayList.size()) - 1; i++) {
                String sender, rsever, money, sender2, rsever2, money2;
                sender = senderArrayList.get(i);
                rsever = receiverArrayList.get(i);
                money = moneyArrayList.get(i);
                for (int j = i + 1; j < senderArrayList.size(); j++) {
                    sender2 = senderArrayList.get(j);
                    rsever2 = receiverArrayList.get(j);
                    money2 = moneyArrayList.get(j);
                    if (sender.equals(sender2) && rsever.equals(rsever2)) {
                        int m = Integer.parseInt(money);
                        int m1 = Integer.parseInt(money2);
                        int m2 = m + m1;
                        String s = String.valueOf(m2);
                        senderArrayList.remove(j);
                        receiverArrayList.remove(j);
                        moneyArrayList.remove(j);
                        moneyArrayList.set(i, s);
                        i = -1;
                        break;
                    }
                }
            }
        }
      process3();
    }public void process3(){
        if(senderArrayList.size()>0) {
            for (int i = 0; i < (senderArrayList.size()) - 1; i++) {
                String sender, rsever, money, sender2, rsever2, money2;
                sender = senderArrayList.get(i);
                rsever = receiverArrayList.get(i);
                money = moneyArrayList.get(i);
                for (int j = i + 1; j < senderArrayList.size(); j++) {
                    sender2 = senderArrayList.get(j);
                    rsever2 = receiverArrayList.get(j);
                    money2 = moneyArrayList.get(j);
                    if (sender.equals(rsever2) && rsever.equals(sender2)) {
                        int m = Integer.parseInt(money);
                        int m1 = Integer.parseInt(money2);
                        if (m > m1) {
                            int m2 = m - m1;
                            String s = String.valueOf(m2);
                            senderArrayList.remove(j);
                            receiverArrayList.remove(j);
                            moneyArrayList.remove(j);
                            moneyArrayList.set(i, s);
                            i = -1;
                            break;
                        } else if (m1 > m) {
                            int m2 = m1 - m;
                            String s = String.valueOf(m2);
                            senderArrayList.remove(i);
                            receiverArrayList.remove(i);
                            moneyArrayList.remove(i);
                            moneyArrayList.set(i, s);
                            i = -1;
                            break;
                        } else if (m1 == m) {
                            senderArrayList.remove(i);
                            receiverArrayList.remove(i);
                            moneyArrayList.remove(i);
                            senderArrayList.remove(i);
                            receiverArrayList.remove(i);
                            moneyArrayList.remove(i);
                            i = -1;
                            break;
                        }
                    }
                }
            }
        }
        print();
    }public void print(){
        if(moneyArrayList.size()==0){
            System.out.println("\n☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆");
            System.out.println("\n\t"+"No one is a creditor and No one is a debtor");
            System.out.println("\n☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆");
            System.exit(0);
        }else {
            for (int o = 0; o < moneyArrayList.size(); o++) {
                System.out.println(senderArrayList.get(o) + "---" + moneyArrayList.get(o) + "-->" + receiverArrayList.get(o));
                System.out.println("\n");
            }
        }
    }
}







import  java.util.*;
public class Main {
    public static ArrayList<String> senderArrayList = new ArrayList<>();
    public static ArrayList<String> receiverArrayList = new ArrayList<>();
    public static ArrayList<String> moneyArrayList = new ArrayList<>();
    public static Regex regex = new Regex();
    public static Process2 process2 = new Process2();


    public static void main(String[] args) {

        Calendar calendar = Calendar.getInstance();
        System.out.println("\t\t\t\t\n ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^");
        System.out.println("\t\t      ☆☆☆ ☆☆☆  Welcome to Transition program ☆☆☆ ☆☆☆                           " );
        System.out.println("\t\t                               gdsk                                                  " );
        System.out.println("\t\t\t\t\t\t\t\t   Time: " + calendar.get(Calendar.HOUR) + ":" + calendar.get(Calendar.MINUTE) + ":" + calendar.get(Calendar.SECOND));
        System.out.println(" ^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^      ");
        trakonash();
    }

    public static void trakonash() {
        String sender, number = null, reciver, value;
        Scanner scanner = new Scanner(System.in);


        System.out.println("\n\n\n\n Enter the number of edges ");
        number = scanner.nextLine();

        if (regex.numberRegex(number) && !number.equals("0")) {

            int num = Integer.parseInt(number);

            for (int i = 0; i < num; i++) {

                boolean check = true;

                while (check) {
                    System.out.println("☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆");
                    System.out.println("☆        enter the name of sender            ☆");
                    sender = scanner.next();
                    boolean ifis = regex.nameRegex(sender);
                    System.out.println("☆        enter the name of receiver           ☆");
                    reciver = scanner.next();
                    boolean ifisR = regex.nameRegex(reciver);
                    System.out.println("☆        enter the name value of money        ☆");
                    value = scanner.next();
                    boolean ifisV = regex.valuRegex(value);
                    System.out.println("☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆");
                    if (ifis && ifisR && ifisV) {
                        check = false;
                        senderArrayList.add(sender);
                        receiverArrayList.add(reciver);
                        moneyArrayList.add(value);
                    }
                }
            }
            switch (num) {
                case 1:
                    onetarakonesh();
                    break;
                default:
                    process();
                    break;
            }
        } else {
            System.out.println("☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆");
            System.out.println("☆    you enter a wrong number try again!!!!  ☆");
            System.out.println("☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆");
            trakonash();
        }
    }

    private static void onetarakonesh() {
        System.out.println("\n☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆ ");
        for (int o = 0; o < moneyArrayList.size(); o++) {
            System.out.println("\n\t\t" + senderArrayList.get(o) + "----->" + receiverArrayList.get(o) + "----->" + moneyArrayList.get(o));
        }
        System.out.println("\n☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆☆ ");
    }

    public static void process() {

        for (int i = 0; i < (senderArrayList.size()) - 1; i++) {
            String sender, rsever, money, sender2, rsever2, money2;
            sender = senderArrayList.get(i);
            rsever = receiverArrayList.get(i);
            money = moneyArrayList.get(i);

            for (int j = 1 + i; j < senderArrayList.size(); j++) {
                sender2 = senderArrayList.get(j);
                rsever2 = receiverArrayList.get(j);
                money2 = moneyArrayList.get(j);

                if (sender.equals(sender2) && rsever.equals(rsever2)) {
                    int m = Integer.parseInt(money);int m1 = Integer.parseInt(money2);
                    int m2 = m + m1;
                    String s = String.valueOf(m2);
                    senderArrayList.remove(j);
                    receiverArrayList.remove(j);
                    moneyArrayList.remove(j);
                    moneyArrayList.set(i, s);
                    i = -1;
                    break;
                }
                if (sender.equals(rsever2) && rsever.equals(sender2)) {
                    if (Integer.parseInt(money) > Integer.parseInt(money2)) {
                        senderArrayList.remove(j);
                        receiverArrayList.remove(j);
                        moneyArrayList.remove(j);
                        int m = Integer.parseInt(money);int m1 = Integer.parseInt(money2);
                        int m2 = m - m1;
                        String s = String.valueOf(m2);
                        moneyArrayList.set(i, s);
                        i = -1;
                        break;
                    } else if (Integer.parseInt(money) < Integer.parseInt(money2)) {
                        senderArrayList.remove(i);
                        receiverArrayList.remove(i);
                        moneyArrayList.remove(i);
                        int m = Integer.parseInt(money);int m1 = Integer.parseInt(money2);
                        int m2 = m1 - m;
                        String s = String.valueOf(m2);
                        moneyArrayList.set(j, s);
                        i = -1;
                        break;
                    } else {
                        senderArrayList.remove(i);senderArrayList.remove(i);
                        receiverArrayList.remove(i);receiverArrayList.remove(i);
                        moneyArrayList.remove(i);moneyArrayList.remove(i);
                        i = -1;
                        break;
                    }
                }
                if (!sender.equals(rsever2) && rsever.equals(sender2)) {
                    if (Integer.parseInt(money) == Integer.parseInt(money2)) {
                        String r = receiverArrayList.get(j);
                        receiverArrayList.set(i, r);
                        receiverArrayList.remove(j);
                        senderArrayList.remove(j);
                        moneyArrayList.remove(j);
                        i = -1;
                        break;

                    }
                }
            }
        }//============================================
        process2 = new Process2();
        process2.initfunction(senderArrayList, receiverArrayList, moneyArrayList);
    }
}

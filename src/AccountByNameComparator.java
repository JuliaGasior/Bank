//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import java.util.Comparator;

public class AccountByNameComparator implements Comparator<Account> {
    public AccountByNameComparator() {
    }

    public int compare(Account a1, Account a2) {
        return a1.getOwner().compareTo(a2.getOwner());
    }
}
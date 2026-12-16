//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Bank implements Serializable {
    private List<Account> accounts = new ArrayList();

    public Bank() {
    }

    public void addAccount(Account account) {
        this.accounts.add(account);
    }

    public void display() {
        for(Account account : this.accounts) {
            System.out.println(account);
        }

    }

    public void displayByBalance() {
        List<Account> copy = new ArrayList(this.accounts);
        Collections.sort(copy);
        PrintStream var10001 = System.out;
        Objects.requireNonNull(var10001);
        copy.forEach(var10001::println);
    }

    public void displayByName() {
        List<Account> copy = new ArrayList(this.accounts);
        Collections.sort(copy, new AccountByNameComparator());
        PrintStream var10001 = System.out;
        Objects.requireNonNull(var10001);
        copy.forEach(var10001::println);
    }

    public void save(String fileName) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(this);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static Bank load(String fileName) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            return (Bank)ois.readObject();
        } catch (ClassNotFoundException | IOException e) {
            ((Exception)e).printStackTrace();
            return null;
        }
    }
}
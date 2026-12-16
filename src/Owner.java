//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import java.io.Serializable;

public class Owner implements Serializable {
    private String name;
    private String street;
    private String postalCode;
    private String city;

    public Owner(String name, String street, String postalCode, String city) {
        this.setName(name);
        this.setPostalCode(postalCode);
        this.street = street;
        this.city = city;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        if (name != null && name.length() >= 2) {
            this.name = name;
        } else {
            throw new IllegalArgumentException("Name is too short");
        }
    }

    public String getPostalCode() {
        return this.postalCode;
    }

    public void setPostalCode(String postalCode) {
        if (!postalCode.matches("\\d{2}-\\d{3}")) {
            throw new IllegalArgumentException("Invalid postal code");
        } else {
            this.postalCode = postalCode;
        }
    }
}
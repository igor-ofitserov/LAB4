package tcpWork.data;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private String surName;
    private String sex;
    private String birthday;

    public User(String name, String surName, String sex, String birthday) {
        this.name = name;
        this.surName = surName;
        this.sex = sex;
        this.birthday = birthday;
    }

    public String getName() { return name; }
    public String getSurName() { return surName; }
    public String getSex() { return sex; }
    public String getBirthday() { return birthday; }

    @Override
    public String toString() {
        return name + " " + surName + " (" + sex + ", " + birthday + ")";
    }
}
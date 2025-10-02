package com.example.callingConstructor;

public class person {
     private int personID;
    private String personName;


    public person(int personID, String personName) {
        this.personID = personID;
        this.personName = personName;
    }

    @Override
    public String toString() {
        return "person{" +
                "personID=" + personID +
                ", personName='" + personName + '\'' +
                '}';
    }
}

package com.example.autowiringUsingXml;

public class test1 {
    private test2 test2;

    public test2 getTest2() {
        return test2;
    }

    public void setTest2(test2 test2) {
        this.test2 = test2;
    }

    public test1(test2 test2) {
        this.test2 = test2;
    }
    public test1(){
        super();
    }

    @Override
    public String toString() {
        return "test1{" +
                "test2=" + test2 +
                '}';
    }
}

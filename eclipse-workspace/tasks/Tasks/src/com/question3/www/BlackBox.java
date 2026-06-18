package com.question3.www;

public final class BlackBox {
    private int sensitiveData;//2233
    private boolean tampered;
    public BlackBox(int sensitiveData) {
        this.sensitiveData = sensitiveData;
        this.tampered = false;
    }
   
    public int getData() {
        if (tampered) {
            throw new SecurityException("Access Denied : Data compromised.");
        }
        return sensitiveData;
    }

    public void setData(int value) {
        if (tampered) {
            throw new SecurityException("Modification Denied : BlackBox locked.");
        }
        sensitiveData = value;
    }

    public void detectTampering() {
        tampered = true;
        scrambleData();
    }

    private void scrambleData() {

        sensitiveData = (int) (Math.random() * 100000);
        System.out.println("It will change the value into: "+sensitiveData);
    }

    public boolean isTampered() {

        return tampered;
    }

    public static void main(String[] args) {

        BlackBox box = new BlackBox(12345);

        System.out.println("Original Data : " + box.getData());
        System.out.println( "Updated Data : "+ box.getData());
        System.out.println("Tampering Detected");
        box.detectTampering();
        System.out.println("Tampered Status : "+ box.isTampered());
        try {
            System.out.println("Data After Tampering : "+ box.getData());
        } catch (SecurityException e) {
            System.out.println( "Exception : "+ e.getMessage());
        }
    }
}
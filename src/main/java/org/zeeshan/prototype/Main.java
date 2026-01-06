package org.zeeshan.prototype;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("creating object using prototype design");
        PrototypePattern obj1 = new PrototypePattern();
        obj1.setId(1);
        obj1.loadUserName();
        System.out.println(obj1);

        try {
            PrototypePattern obj2 = (PrototypePattern) obj1.clone();
            System.out.println("Cloned obj: " + obj2);
            
            //obj1.setName("Aqsa"); // since it is not refrence type so it will not impact on obj2 if we use shallow copy also.
            
            obj1.getDomains().remove(0);
            System.out.println(obj1);
            System.out.println("Cloned obj: " + obj2);

        } catch (CloneNotSupportedException ex) {
            ex.printStackTrace();
        }
    }

}

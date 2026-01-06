package org.zeeshan.builderpattern;

public class Main {
    public static void main(String[] args) {
        User user = new User.UserBuilder(10).setName("Aqsa").setAddress("Jarwal").build();
        System.out.println("####: " + user.getId());
        System.out.println("####: " + user.getName());
        System.out.println("####: " + user.getAddress());
    }
    
}

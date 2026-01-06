package org.zeeshan.prototype;

import java.util.ArrayList;
import java.util.List;

public class PrototypePattern implements Cloneable{
    
    int id;
    String name;
    List<String> domains = new ArrayList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }    

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getDomains() {
        return domains;
    }

    public void setDomains(List<String> domains) {
        this.domains = domains;
    }
    
    public void loadUserName() throws InterruptedException{
        // we suppose this method is complex and takes 10min
        this.name = "Zeeshan";
        domains.add("zeeshantech");
        domains.add("zeeshanjava");
        Thread.sleep(5000);
    }
    
//    //Shallow Copy
//    @Override
//    public Object clone() throws CloneNotSupportedException{
//        return super.clone();
//    }
    
    //Deep Copy
    @Override
    public Object clone() throws CloneNotSupportedException {
        PrototypePattern obj = new PrototypePattern();
        obj.setId(this.getId());
        obj.setName(this.getName());
        for (String str : this.getDomains()) {
            obj.getDomains().add(str);
        }
        return obj;
    }

    @Override
    public String toString() {
        return "PrototypePattern{" + "id=" + id + ", name=" + name + ", domains=" + domains + '}';
    }
    
   
}

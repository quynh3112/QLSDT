package com.example.qlsdt;

public class QLSDT {
    private int id;
    private  String Name;
    private String sdt;
    private String email;
    public  QLSDT(int id,String name,String sdt,String email){
        this.Name=name;
        this.sdt=sdt;
        this.email=email;
        this.id=id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getEmail() {
        return email;
    }

    public String getSdt() {
        return sdt;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }
}


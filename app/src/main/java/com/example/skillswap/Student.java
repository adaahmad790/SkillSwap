package com.example.skillswap;

public class Student {

    private String name;
    private String email;
    private String teachesSkill;
    private String wantsSkill;

    public Student(String name, String email,
                   String teachesSkill, String wantsSkill) {

        this.name = name;
        this.email = email;
        this.teachesSkill = teachesSkill;
        this.wantsSkill = wantsSkill;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getTeachesSkill() {
        return teachesSkill;
    }

    public String getWantsSkill() {
        return wantsSkill;
    }
}

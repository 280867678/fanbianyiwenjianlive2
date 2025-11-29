package com.one.tomato.entity;

/* loaded from: classes3.dex */
public class CircleCategory {
    private int id;
    private String marks;
    private String name;

    public CircleCategory(int i, String str) {
        this.id = i;
        this.name = str;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getMarks() {
        return this.marks;
    }

    public void setMarks(String str) {
        this.marks = str;
    }
}

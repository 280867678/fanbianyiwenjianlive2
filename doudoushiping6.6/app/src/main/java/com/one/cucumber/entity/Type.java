package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes3.dex */
public class Type implements Serializable {
    private int type;

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String toString() {
        return "Type{type=" + this.type + '}';
    }
}

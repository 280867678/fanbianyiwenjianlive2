package com.one.cucumber.entity;

import com.one.cucumber.entity.main.MovBean;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class Selection implements Serializable {
    private int clsId;

    /* renamed from: id */
    private int f29549id;
    private int movCount;
    private ArrayList<MovBean> movList;
    private String name;
    private int navId;
    private int selectionType;

    public int getMovCount() {
        return this.movCount;
    }

    public void setMovCount(int i) {
        this.movCount = i;
    }

    public int getId() {
        return this.f29549id;
    }

    public void setId(int i) {
        this.f29549id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getSelectionType() {
        return this.selectionType;
    }

    public void setSelectionType(int i) {
        this.selectionType = i;
    }

    public int getClsId() {
        return this.clsId;
    }

    public void setClsId(int i) {
        this.clsId = i;
    }

    public int getNavId() {
        return this.navId;
    }

    public void setNavId(int i) {
        this.navId = i;
    }

    public ArrayList<MovBean> getMovList() {
        return this.movList;
    }

    public void setMovList(ArrayList<MovBean> arrayList) {
        this.movList = arrayList;
    }
}

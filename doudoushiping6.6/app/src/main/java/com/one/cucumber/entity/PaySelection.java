package com.one.cucumber.entity;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public class PaySelection {
    private int clsId;

    /* renamed from: id */
    private int f29538id;
    private ArrayList<PayMovieBean> movList;
    private String name;
    private int navId;
    private int selectionType;

    public int getId() {
        return this.f29538id;
    }

    public void setId(int i) {
        this.f29538id = i;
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

    public ArrayList<PayMovieBean> getMovList() {
        return this.movList;
    }

    public void setMovList(ArrayList<PayMovieBean> arrayList) {
        this.movList = arrayList;
    }
}

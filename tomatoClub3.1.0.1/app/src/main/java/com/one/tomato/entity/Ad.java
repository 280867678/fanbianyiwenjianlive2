package com.one.tomato.entity;

import com.one.tomato.entity.db.AdPage;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class Ad {
    public static final String TYPE_CIRCLE = "circle";
    public static final String TYPE_LIST = "list";
    public static final String TYPE_PAPA = "papa";
    public static final String TYPE_START = "start";
    private ArrayList<AdPage> circlePage;
    private ArrayList<AdPage> listPage;
    private ArrayList<AdPage> papaPage;
    private ArrayList<AdPage> startupPage;
    private int version;

    public ArrayList<AdPage> getCirclePage() {
        return this.circlePage;
    }

    public ArrayList<AdPage> getListPage() {
        return this.listPage;
    }

    public ArrayList<AdPage> getPapaPage() {
        return this.papaPage;
    }

    public ArrayList<AdPage> getStartupPage() {
        return this.startupPage;
    }

    public int getVersion() {
        return this.version;
    }

    public void setCirclePage(ArrayList<AdPage> arrayList) {
        this.circlePage = arrayList;
    }

    public void setListPage(ArrayList<AdPage> arrayList) {
        this.listPage = arrayList;
    }

    public void setPapaPage(ArrayList<AdPage> arrayList) {
        this.papaPage = arrayList;
    }

    public void setStartupPage(ArrayList<AdPage> arrayList) {
        this.startupPage = arrayList;
    }

    public void setVersion(int i) {
        this.version = i;
    }
}

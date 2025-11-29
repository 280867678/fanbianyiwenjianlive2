package com.one.cucumber.entity.main;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class ClassifyBean implements Serializable {
    private String clsIcon;
    private String clsName;
    private Object clsOrder;
    private String clsOtherName;
    private Object gmtCreate;
    private Object gmtModified;

    /* renamed from: id */
    private int f29574id;
    private Object isAdult;
    private String moduleName;
    private int navId;
    private String navName;

    public String getModuleName() {
        return this.moduleName;
    }

    public void setModuleName(String str) {
        this.moduleName = str;
    }

    public int getNavId() {
        return this.navId;
    }

    public void setNavId(int i) {
        this.navId = i;
    }

    public String getNavName() {
        return this.navName;
    }

    public void setNavName(String str) {
        this.navName = str;
    }

    public String getClsIcon() {
        return this.clsIcon;
    }

    public void setClsIcon(String str) {
        this.clsIcon = str;
    }

    public String getClsName() {
        return this.clsName;
    }

    public void setClsName(String str) {
        this.clsName = str;
    }

    public Object getClsOrder() {
        return this.clsOrder;
    }

    public void setClsOrder(Object obj) {
        this.clsOrder = obj;
    }

    public String getClsOtherName() {
        return this.clsOtherName;
    }

    public void setClsOtherName(String str) {
        this.clsOtherName = str;
    }

    public Object getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(Object obj) {
        this.gmtCreate = obj;
    }

    public Object getGmtModified() {
        return this.gmtModified;
    }

    public void setGmtModified(Object obj) {
        this.gmtModified = obj;
    }

    public int getId() {
        return this.f29574id;
    }

    public void setId(int i) {
        this.f29574id = i;
    }

    public Object getIsAdult() {
        return this.isAdult;
    }

    public void setIsAdult(Object obj) {
        this.isAdult = obj;
    }
}

package com.one.cucumber.entity;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class LabelSearch implements Serializable {
    private boolean isChecked;
    private boolean isSelected;
    private int pid;
    private String pname;
    private ArrayList<SubclassBean> subclass;

    public boolean isChecked() {
        return this.isChecked;
    }

    public void setChecked(boolean z) {
        this.isChecked = z;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public String getPname() {
        return this.pname;
    }

    public void setPname(String str) {
        this.pname = str;
    }

    public int getPid() {
        return this.pid;
    }

    public void setPid(int i) {
        this.pid = i;
    }

    public ArrayList<SubclassBean> getSubclass() {
        return this.subclass;
    }

    public void setSubclass(ArrayList<SubclassBean> arrayList) {
        this.subclass = arrayList;
    }

    /* loaded from: classes4.dex */
    public static class SubclassBean implements Serializable {

        /* renamed from: id */
        private int f29521id;
        private boolean isSelected;
        private String name;

        public boolean isSelected() {
            return this.isSelected;
        }

        public void setSelected(boolean z) {
            this.isSelected = z;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public int getId() {
            return this.f29521id;
        }

        public void setId(int i) {
            this.f29521id = i;
        }

        public String toString() {
            return "SubclassBean{name='" + this.name + "', id=" + this.f29521id + ", isSelected=" + this.isSelected + '}';
        }
    }

    public String toString() {
        return "LabelSearch{pname='" + this.pname + "', pid=" + this.pid + ", subclass=" + this.subclass + ", isSelected=" + this.isSelected + ", isChecked=" + this.isChecked + '}';
    }
}

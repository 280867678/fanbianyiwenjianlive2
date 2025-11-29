package com.one.cucumber.entity;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public class CareerBean {
    private ArrayList<CareerChildBean> careerChildBeans;
    private String name;
    private boolean select;

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public ArrayList<CareerChildBean> getCareerChildBeans() {
        return this.careerChildBeans;
    }

    public void setCareerChildBeans(ArrayList<CareerChildBean> arrayList) {
        this.careerChildBeans = arrayList;
    }

    public boolean isSelect() {
        return this.select;
    }

    public void setSelect(boolean z) {
        this.select = z;
    }

    /* loaded from: classes4.dex */
    public static class CareerChildBean {
        private boolean isSelect;
        private String name;

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public boolean isSelect() {
            return this.isSelect;
        }

        public void setSelect(boolean z) {
            this.isSelect = z;
        }
    }
}

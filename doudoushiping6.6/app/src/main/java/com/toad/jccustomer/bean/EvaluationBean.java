package com.toad.jccustomer.bean;

import java.io.Serializable;

/* loaded from: classes5.dex */
public class EvaluationBean implements Serializable {
    public String selectedArray;
    public String titleArray;

    public String getSelectedArray() {
        return this.selectedArray;
    }

    public String getTitleArray() {
        return this.titleArray;
    }

    public void setSelectedArray(String str) {
        this.selectedArray = str;
    }

    public void setTitleArray(String str) {
        this.titleArray = str;
    }
}

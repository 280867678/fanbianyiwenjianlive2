package com.one.cucumber.entity.event;

/* loaded from: classes4.dex */
public class SearchEvent {
    public static final int LABEL = 1001;
    public static final int LABEL_OVER = 1002;
    public static final int LENOVO = 1003;
    public static final int SEARCH = 1004;
    public String keyword;
    public int maxLabel;
    public Object obj;
    public int what;

    public static int getLABEL() {
        return 1001;
    }

    public SearchEvent(int i, Object obj, String str) {
        this.what = i;
        this.obj = obj;
        this.keyword = str;
    }

    public SearchEvent(int i, Object obj) {
        this.what = i;
        this.obj = obj;
    }

    public SearchEvent(int i, String str) {
        this.what = i;
        this.keyword = str;
    }

    public SearchEvent(int i) {
        this.what = i;
    }

    public SearchEvent(int i, int i2) {
        this.what = i;
        this.maxLabel = i2;
    }

    public SearchEvent(String str) {
        this.keyword = str;
    }

    public int getWhat() {
        return this.what;
    }

    public Object getObj() {
        return this.obj;
    }

    public void setObj(Object obj) {
        this.obj = obj;
    }

    public void setWhat(int i) {
        this.what = i;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }
}

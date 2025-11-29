package com.seven.movie.commonservice.lvideo.bean;

import java.util.List;

/* loaded from: classes10.dex */
public class TitleCheckBean {
    public static final String LONG = "LONG";
    public static final String SHORT = "SHORT";
    private int price;
    private String title;
    private String vodTable;
    private List<String> vodTagNames;

    public String getVodTable() {
        return this.vodTable;
    }

    public void setVodTable(String str) {
        this.vodTable = str;
    }

    public int getPrice() {
        return this.price;
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public List<String> getVodTagNames() {
        return this.vodTagNames;
    }

    public void setVodTagNames(List<String> list) {
        this.vodTagNames = list;
    }
}

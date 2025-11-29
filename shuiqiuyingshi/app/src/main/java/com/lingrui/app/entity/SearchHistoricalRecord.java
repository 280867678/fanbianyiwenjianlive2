package com.lingrui.app.entity;

/* loaded from: classes6.dex */
public class SearchHistoricalRecord {
    private Long id;
    private String searchContent;

    public SearchHistoricalRecord(Long l, String str) {
        this.id = l;
        this.searchContent = str;
    }

    public SearchHistoricalRecord() {
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public String getSearchContent() {
        return this.searchContent;
    }

    public void setSearchContent(String str) {
        this.searchContent = str;
    }
}

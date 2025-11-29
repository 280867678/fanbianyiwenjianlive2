package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class FeedbackQABean implements Serializable {
    private String content;

    /* renamed from: id */
    private int f29510id;
    private int sort;
    private int terminal;
    private String title;

    public int getId() {
        return this.f29510id;
    }

    public void setId(int i) {
        this.f29510id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public int getTerminal() {
        return this.terminal;
    }

    public void setTerminal(int i) {
        this.terminal = i;
    }

    public int getSort() {
        return this.sort;
    }

    public void setSort(int i) {
        this.sort = i;
    }
}

package com.niming.weipa.model;

import java.util.List;

/* loaded from: classes2.dex */
public class AnchorHotModel {
    private int id;
    private List<RelationListBean> member;
    private String title;

    public int getId() {
        return this.id;
    }

    public List<RelationListBean> getMember() {
        return this.member;
    }

    public String getTitle() {
        return this.title;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setMember(List<RelationListBean> list) {
        this.member = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}

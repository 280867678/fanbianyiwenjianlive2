package com.niming.weipa.p274ui.search.model;

import androidx.annotation.Keep;

@Keep
/* renamed from: com.niming.weipa.ui.search.model.SearchTopicModel */
/* loaded from: classes2.dex */
public class SearchTopicModel {
    private String cover_url;
    private String created_at;
    private int has_count;

    /* renamed from: id */
    private int f28594id;
    private String intro;
    private int is_choice;
    private String title;
    private int total_count;
    private Object updated_at;
    private int view_count;

    public int getId() {
        return this.f28594id;
    }

    public void setId(int i) {
        this.f28594id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getIntro() {
        return this.intro;
    }

    public void setIntro(String str) {
        this.intro = str;
    }

    public int getView_count() {
        return this.view_count;
    }

    public void setView_count(int i) {
        this.view_count = i;
    }

    public int getIs_choice() {
        return this.is_choice;
    }

    public void setIs_choice(int i) {
        this.is_choice = i;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public Object getUpdated_at() {
        return this.updated_at;
    }

    public void setUpdated_at(Object obj) {
        this.updated_at = obj;
    }

    public int getHas_count() {
        return this.has_count;
    }

    public void setHas_count(int i) {
        this.has_count = i;
    }

    public int getTotal_count() {
        return this.total_count;
    }

    public void setTotal_count(int i) {
        this.total_count = i;
    }

    public String getCover_url() {
        return this.cover_url;
    }

    public void setCover_url(String str) {
        this.cover_url = str;
    }
}

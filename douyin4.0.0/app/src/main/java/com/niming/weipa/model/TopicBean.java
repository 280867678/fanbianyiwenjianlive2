package com.niming.weipa.model;

import androidx.annotation.Keep;
import java.io.Serializable;

@Keep
/* loaded from: classes2.dex */
public class TopicBean implements Serializable {
    private String cover_oss_filename;
    private String cover_url;
    private String created_at;
    private int has_count;

    /* renamed from: id */
    private int f29330id;
    private String intro;
    private int is_choice;
    private String title;
    private int total_count;
    private String updated_at;
    private int view_count;

    public String getCover_url() {
        return this.cover_url;
    }

    public void setCover_url(String str) {
        this.cover_url = str;
    }

    public int getId() {
        return this.f29330id;
    }

    public void setId(int i) {
        this.f29330id = i;
    }

    public String getCover_oss_filename() {
        return this.cover_oss_filename;
    }

    public void setCover_oss_filename(String str) {
        this.cover_oss_filename = str;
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

    public String getUpdated_at() {
        return this.updated_at;
    }

    public void setUpdated_at(String str) {
        this.updated_at = str;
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
}

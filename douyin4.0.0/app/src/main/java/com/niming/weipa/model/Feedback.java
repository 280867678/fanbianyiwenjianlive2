package com.niming.weipa.model;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class Feedback implements Serializable {
    private String contact;
    private List<String> cover_url;
    private String created_at;

    /* renamed from: id */
    private String f29293id;

    /* renamed from: ip */
    private String f29294ip;
    private List<String> keys;
    private String mobile;
    private String nickname;
    private String title;
    private String user_id;

    public String getId() {
        return this.f29293id;
    }

    public void setId(String str) {
        this.f29293id = str;
    }

    public List<String> getKeys() {
        return this.keys;
    }

    public void setKeys(List<String> list) {
        this.keys = list;
    }

    public List<String> getCover_url() {
        return this.cover_url;
    }

    public void setCover_url(List<String> list) {
        this.cover_url = list;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getContact() {
        return this.contact;
    }

    public void setContact(String str) {
        this.contact = str;
    }

    public String getUser_id() {
        return this.user_id;
    }

    public void setUser_id(String str) {
        this.user_id = str;
    }

    public String getIp() {
        return this.f29294ip;
    }

    public void setIp(String str) {
        this.f29294ip = str;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }

    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String str) {
        this.nickname = str;
    }

    public String getMobile() {
        return this.mobile;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }
}

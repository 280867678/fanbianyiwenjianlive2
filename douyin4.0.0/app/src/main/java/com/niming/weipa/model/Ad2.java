package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class Ad2 implements Serializable {
    private int auth;
    private String channel;
    private int click;
    private String cover;
    private String created_at;
    private Object deleted_at;
    private String end_time;

    /* renamed from: id */
    private int f29276id;
    private String link;
    private String play;
    private String position;
    private int sort;
    private String start_time;
    private int status;
    private String title;
    private int type;
    private String updated_at;

    public int getAuth() {
        return this.auth;
    }

    public void setAuth(int i) {
        this.auth = i;
    }

    public String getChannel() {
        return this.channel;
    }

    public void setChannel(String str) {
        this.channel = str;
    }

    public int getId() {
        return this.f29276id;
    }

    public void setId(int i) {
        this.f29276id = i;
    }

    public String getPosition() {
        return this.position;
    }

    public void setPosition(String str) {
        this.position = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public String getStart_time() {
        return this.start_time;
    }

    public void setStart_time(String str) {
        this.start_time = str;
    }

    public String getEnd_time() {
        return this.end_time;
    }

    public void setEnd_time(String str) {
        this.end_time = str;
    }

    public int getClick() {
        return this.click;
    }

    public void setClick(int i) {
        this.click = i;
    }

    public int getSort() {
        return this.sort;
    }

    public void setSort(int i) {
        this.sort = i;
    }

    public String getLink() {
        return this.link;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getPlay() {
        return this.play;
    }

    public void setPlay(String str) {
        this.play = str;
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

    public Object getDeleted_at() {
        return this.deleted_at;
    }

    public void setDeleted_at(Object obj) {
        this.deleted_at = obj;
    }
}

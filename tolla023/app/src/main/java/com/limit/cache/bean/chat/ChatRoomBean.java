package com.limit.cache.bean.chat;

import java.io.Serializable;

/* loaded from: classes.dex */
public class ChatRoomBean implements Serializable {
    private String admin_id;
    private String back_img;
    private String content;
    private long end_time;

    /* renamed from: id */
    private int f23140id;
    private String room_img;
    private long start_time;
    private String title;
    private int type;

    public String getAdmin_id() {
        return this.admin_id;
    }

    public String getBack_img() {
        return this.back_img;
    }

    public String getContent() {
        return this.content;
    }

    public long getEnd_time() {
        return this.end_time;
    }

    public int getId() {
        return this.f23140id;
    }

    public String getRoom_img() {
        return this.room_img;
    }

    public long getStart_time() {
        return this.start_time;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public void setAdmin_id(String str) {
        this.admin_id = str;
    }

    public void setBack_img(String str) {
        this.back_img = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setEnd_time(long j) {
        this.end_time = j;
    }

    public void setId(int i) {
        this.f23140id = i;
    }

    public void setRoom_img(String str) {
        this.room_img = str;
    }

    public void setStart_time(long j) {
        this.start_time = j;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i) {
        this.type = i;
    }
}

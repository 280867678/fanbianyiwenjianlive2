package com.niming.weipa.model;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

@Entity
/* loaded from: classes2.dex */
public class MessageModel implements Serializable {
    @JSONField(name = "created_at")
    private long createdAt;
    @NonNull
    @PrimaryKey

    /* renamed from: id */
    private String f29314id;
    private boolean isRead;
    private String msg;
    private int status;
    private String type;
    @JSONField(name = "user_id")
    private String userId;

    public String getId() {
        return this.f29314id;
    }

    public void setId(String str) {
        this.f29314id = str;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public boolean isRead() {
        return this.isRead;
    }

    public void setRead(boolean z) {
        this.isRead = z;
    }

    public long getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(long j) {
        this.createdAt = j;
    }
}

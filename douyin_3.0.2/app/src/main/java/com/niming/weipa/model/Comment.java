package com.niming.weipa.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class Comment implements Serializable {
    private String content;
    @JSONField(name = "cover_path")
    private String cover_path;
    @JSONField(name = "created_at")
    private String created_at;
    @JSONField(name = "deleted_at")
    private String deletedAt;
    private String email;
    @JSONField(name = "global_type")
    private String global_type;

    /* renamed from: id */
    private String f27028id;
    private String name;
    private String nikename;
    @JSONField(name = "updated_at")
    private String updatedAt;
    @JSONField(name = "user_id")
    private String user_id;
    @JSONField(name = "video_id")
    private String video_id;

    public String getNikename() {
        return this.nikename;
    }

    public void setNikename(String str) {
        this.nikename = str;
    }

    public String getCreatedAt() {
        return this.created_at;
    }

    public void setCreatedAt(String str) {
        this.created_at = str;
    }

    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(String str) {
        this.updatedAt = str;
    }

    public String getDeletedAt() {
        return this.deletedAt;
    }

    public void setDeletedAt(String str) {
        this.deletedAt = str;
    }

    public String getId() {
        return this.f27028id;
    }

    public void setId(String str) {
        this.f27028id = str;
    }

    public String getVideoId() {
        return this.video_id;
    }

    public void setVideoId(String str) {
        this.video_id = str;
    }

    public String getGlobalType() {
        return this.global_type;
    }

    public void setGlobalType(String str) {
        this.global_type = str;
    }

    public String getUserId() {
        return this.user_id;
    }

    public void setUserId(String str) {
        this.user_id = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public String getCoverPath() {
        return this.cover_path;
    }

    public void setCoverPath(String str) {
        this.cover_path = str;
    }
}

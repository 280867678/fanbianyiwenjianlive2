package com.niming.weipa.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class InviteRecord implements Serializable {
    private String code;
    @JSONField(name = "created_at")
    private String createdAt;
    private String mobile;
    private String name;
    private String nikename;
    @JSONField(name = "owner_user_id")
    private String ownerUserId;
    @JSONField(name = "use_user_id")
    private String useUserId;

    public String getCode() {
        return this.code;
    }

    public String getCreatedAt() {
        return this.createdAt;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getName() {
        return this.name;
    }

    public String getNikename() {
        return this.nikename;
    }

    public String getOwnerUserId() {
        return this.ownerUserId;
    }

    public String getUseUserId() {
        return this.useUserId;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setCreatedAt(String str) {
        this.createdAt = str;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNikename(String str) {
        this.nikename = str;
    }

    public void setOwnerUserId(String str) {
        this.ownerUserId = str;
    }

    public void setUseUserId(String str) {
        this.useUserId = str;
    }
}

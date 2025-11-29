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

    public void setCode(String str) {
        this.code = str;
    }

    public String getOwnerUserId() {
        return this.ownerUserId;
    }

    public void setOwnerUserId(String str) {
        this.ownerUserId = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getMobile() {
        return this.mobile;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public String getUseUserId() {
        return this.useUserId;
    }

    public void setUseUserId(String str) {
        this.useUserId = str;
    }

    public String getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(String str) {
        this.createdAt = str;
    }

    public String getNikename() {
        return this.nikename;
    }

    public void setNikename(String str) {
        this.nikename = str;
    }
}

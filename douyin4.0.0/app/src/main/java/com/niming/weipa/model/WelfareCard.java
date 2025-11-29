package com.niming.weipa.model;

import com.alibaba.fastjson.annotation.JSONField;
import java.io.Serializable;

/* loaded from: classes2.dex */
public class WelfareCard implements Serializable {
    private String discount;
    private String expire;

    /* renamed from: id */
    private String f29348id;
    @JSONField(name = "invite_count")
    private int inviteCount;
    @JSONField(name = "invite_mini")
    private int inviteMini;
    private String remark;
    private int status;
    private String title;
    @JSONField(name = "user_id")
    private String userId;
    @JSONField(name = "wc_id")
    private String wcId;

    public String getId() {
        return this.f29348id;
    }

    public void setId(String str) {
        this.f29348id = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public String getDiscount() {
        return this.discount;
    }

    public void setDiscount(String str) {
        this.discount = str;
    }

    public int getInviteMini() {
        return this.inviteMini;
    }

    public void setInviteMini(int i) {
        this.inviteMini = i;
    }

    public int getInviteCount() {
        return this.inviteCount;
    }

    public void setInviteCount(int i) {
        this.inviteCount = i;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setUserId(String str) {
        this.userId = str;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getExpire() {
        return this.expire;
    }

    public void setExpire(String str) {
        this.expire = str;
    }

    public String getWcId() {
        return this.wcId;
    }

    public void setWcId(String str) {
        this.wcId = str;
    }
}

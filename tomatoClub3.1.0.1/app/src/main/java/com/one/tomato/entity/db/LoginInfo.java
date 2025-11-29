package com.one.tomato.entity.db;

import com.google.gson.annotations.SerializedName;
import org.litepal.crud.LitePalSupport;

/* loaded from: classes.dex */
public class LoginInfo extends LitePalSupport {
    @SerializedName("id")
    private int memberId;
    private String token = "";
    private String liveToken = "";

    public String getLiveToken() {
        return this.liveToken;
    }

    public int getMemberId() {
        return this.memberId;
    }

    public String getToken() {
        return this.token;
    }

    public void setMemberId(int i) {
        this.memberId = i;
    }
}

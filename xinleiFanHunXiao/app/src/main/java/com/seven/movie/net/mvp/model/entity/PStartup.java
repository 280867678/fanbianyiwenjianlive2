package com.seven.movie.net.mvp.model.entity;

import com.seven.movie.commonservice.cache.entity.SessionToken;

/* loaded from: classes14.dex */
public class PStartup {
    private String accessToken;
    private long accessTokenExpired;
    private int brandId;
    private Object detail;
    private String invitationCode;
    private String packageCode;
    private String packageId;
    private String refreshToken;
    private long refreshTokenExpired;
    private boolean tobeVerified;
    private Integer userId;

    public String getPackageCode() {
        return this.packageCode;
    }

    public void setPackageCode(String str) {
        this.packageCode = str;
    }

    public int getId() {
        return this.brandId;
    }

    public void setId(int i) {
        this.brandId = i;
    }

    public boolean isTobeVerified() {
        return this.tobeVerified;
    }

    public void setTobeVerified(boolean z) {
        this.tobeVerified = z;
    }

    public Integer getUserId() {
        Integer num = this.userId;
        if (num == null) {
            return 0;
        }
        return num;
    }

    public void setUserId(Integer num) {
        this.userId = num;
    }

    public Object getDetail() {
        return this.detail;
    }

    public void setDetail(Object obj) {
        this.detail = obj;
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public long getAccessTokenExpired() {
        return this.accessTokenExpired;
    }

    public void setAccessTokenExpired(long j) {
        this.accessTokenExpired = j;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public void setRefreshToken(String str) {
        this.refreshToken = str;
    }

    public long getRefreshTokenExpired() {
        return this.refreshTokenExpired;
    }

    public void setRefreshTokenExpired(long j) {
        this.refreshTokenExpired = j;
    }

    public String getInvitationCode() {
        return this.invitationCode;
    }

    public void setInvitationCode(String str) {
        this.invitationCode = str;
    }

    public String getPackageId() {
        return this.packageId;
    }

    public void setPackageId(String str) {
        this.packageId = str;
    }

    public SessionToken convertSessionToken() {
        return new SessionToken(this.accessToken, this.accessTokenExpired, this.refreshToken, this.refreshTokenExpired);
    }
}

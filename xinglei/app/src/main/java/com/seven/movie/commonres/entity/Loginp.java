package com.seven.movie.commonres.entity;

import com.seven.movie.commonservice.cache.entity.SessionToken;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class Loginp {
    private String accessToken;
    private int accessTokenExpired;
    private String packageCode;
    private String packageId;
    private String refreshToken;
    private int refreshTokenExpired;
    private int uid;
    private ArrayList<ResgisterShowq> userRegisterToastDTOList;

    public String getPackageId() {
        return this.packageId;
    }

    public void setPackageId(String str) {
        this.packageId = str;
    }

    public String getPackageCode() {
        return this.packageCode;
    }

    public void setPackageCode(String str) {
        this.packageCode = str;
    }

    public ArrayList<ResgisterShowq> getUserRegisterToastDTOList() {
        return this.userRegisterToastDTOList;
    }

    public void setUserRegisterToastDTOList(ArrayList<ResgisterShowq> arrayList) {
        this.userRegisterToastDTOList = arrayList;
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public int getAccessTokenExpired() {
        return this.accessTokenExpired;
    }

    public void setAccessTokenExpired(int i) {
        this.accessTokenExpired = i;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public void setRefreshToken(String str) {
        this.refreshToken = str;
    }

    public int getRefreshTokenExpired() {
        return this.refreshTokenExpired;
    }

    public void setRefreshTokenExpired(int i) {
        this.refreshTokenExpired = i;
    }

    public int getUid() {
        return this.uid;
    }

    public void setUid(int i) {
        this.uid = i;
    }

    public SessionToken convertSessionToken() {
        return new SessionToken(this.accessToken, this.accessTokenExpired, this.refreshToken, this.refreshTokenExpired);
    }
}

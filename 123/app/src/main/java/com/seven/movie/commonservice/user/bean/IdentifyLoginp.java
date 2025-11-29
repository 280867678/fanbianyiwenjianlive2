package com.seven.movie.commonservice.user.bean;

import java.util.ArrayList;

/* loaded from: classes10.dex */
public class IdentifyLoginp {
    private String accessToken;
    private int accessTokenExpired;
    private int brandId;
    private String exInvitationCode;
    private String invitationCode;
    private String packageCode;
    private int packageId;
    private String refreshToken;
    private int refreshTokenExpired;
    private boolean tobeVerified;
    private int userId;
    private ArrayList<UserRegisterToastDTOListBean> userRegisterToastDTOList;
    private String uuid;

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

    public int getBrandId() {
        return this.brandId;
    }

    public void setBrandId(int i) {
        this.brandId = i;
    }

    public String getExInvitationCode() {
        return this.exInvitationCode;
    }

    public void setExInvitationCode(String str) {
        this.exInvitationCode = str;
    }

    public String getInvitationCode() {
        return this.invitationCode;
    }

    public void setInvitationCode(String str) {
        this.invitationCode = str;
    }

    public String getPackageCode() {
        return this.packageCode;
    }

    public void setPackageCode(String str) {
        this.packageCode = str;
    }

    public int getPackageId() {
        return this.packageId;
    }

    public void setPackageId(int i) {
        this.packageId = i;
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

    public boolean isTobeVerified() {
        return this.tobeVerified;
    }

    public void setTobeVerified(boolean z) {
        this.tobeVerified = z;
    }

    public int getUserId() {
        return this.userId;
    }

    public void setUserId(int i) {
        this.userId = i;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public ArrayList<UserRegisterToastDTOListBean> getUserRegisterToastDTOList() {
        return this.userRegisterToastDTOList;
    }

    public void setUserRegisterToastDTOList(ArrayList<UserRegisterToastDTOListBean> arrayList) {
        this.userRegisterToastDTOList = arrayList;
    }

    /* loaded from: classes10.dex */
    public static class UserRegisterToastDTOListBean {
        private boolean isUniversalPromotion;
        private int num;
        private String registerToast;
        private int toastType;

        public boolean isUniversalPromotion() {
            return this.isUniversalPromotion;
        }

        public void setUniversalPromotion(boolean z) {
            this.isUniversalPromotion = z;
        }

        public int getNum() {
            return this.num;
        }

        public void setNum(int i) {
            this.num = i;
        }

        public String getRegisterToast() {
            return this.registerToast;
        }

        public void setRegisterToast(String str) {
            this.registerToast = str;
        }

        public int getToastType() {
            return this.toastType;
        }

        public void setToastType(int i) {
            this.toastType = i;
        }
    }
}

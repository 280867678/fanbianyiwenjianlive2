package com.tencent.qcloud.core.auth;

import java.util.Date;

/* loaded from: classes2.dex */
public class OAuth2Credentials implements QCloudCredentials {
    public String accessToken;
    public String authorizationCode;
    public String openId;
    public String platform;
    public String refreshToken;
    public String scope;
    public Date tokenStartTime;
    public Date validFromDate;

    /* loaded from: classes2.dex */
    public static final class Builder {
        public String accessToken;
        public String authorizationCode;
        public long expiresIn;
        public String openId;
        public String platform;
        public String refreshToken;
        public String scope;
        public long tokenStartTime;

        public Builder accessToken(String str) {
            this.accessToken = str;
            return this;
        }

        public Builder authorizationCode(String str) {
            this.authorizationCode = str;
            return this;
        }

        public OAuth2Credentials build() {
            return new OAuth2Credentials(this);
        }

        public Builder expiresInSeconds(long j) {
            this.expiresIn = j;
            return this;
        }

        public Builder openId(String str) {
            this.openId = str;
            return this;
        }

        public Builder platform(String str) {
            this.platform = str;
            return this;
        }

        public Builder refreshToken(String str) {
            this.refreshToken = str;
            return this;
        }

        public Builder scope(String str) {
            this.scope = str;
            return this;
        }

        public Builder tokenStartTime(long j) {
            this.tokenStartTime = j;
            return this;
        }
    }

    public String getAccessToken() {
        return this.accessToken;
    }

    public String getAuthorizationCode() {
        return this.authorizationCode;
    }

    public long getExpiresInSeconds() {
        return (this.validFromDate.getTime() - this.tokenStartTime.getTime()) / 1000;
    }

    public String getOpenId() {
        return this.openId;
    }

    public String getPlatform() {
        return this.platform;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public String getScope() {
        return this.scope;
    }

    @Override // com.tencent.qcloud.core.auth.QCloudCredentials
    public String getSecretId() {
        return this.openId;
    }

    public Date getTokenStartTime() {
        return this.tokenStartTime;
    }

    public Date getValidFromDate() {
        return this.validFromDate;
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > this.validFromDate.getTime();
    }

    public OAuth2Credentials(Builder builder) {
        this.platform = builder.platform;
        this.accessToken = builder.accessToken;
        this.tokenStartTime = new Date(builder.tokenStartTime);
        this.validFromDate = new Date(builder.tokenStartTime + (builder.expiresIn * 1000));
        this.refreshToken = builder.refreshToken;
        this.openId = builder.openId;
        this.scope = builder.scope;
        this.authorizationCode = builder.authorizationCode;
    }
}

package com.qq.e.ads.rewardvideo;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ServerSideVerificationOptions {
    public static final String TRANS_ID = "transId";

    /* renamed from: a  reason: collision with root package name */
    private String f4070a;

    /* renamed from: b  reason: collision with root package name */
    private String f4071b;
    private final JSONObject c;

    /* loaded from: classes6.dex */
    public static class Builder {

        /* renamed from: a  reason: collision with root package name */
        private String f4072a;

        /* renamed from: b  reason: collision with root package name */
        private String f4073b;

        public ServerSideVerificationOptions build() {
            return new ServerSideVerificationOptions(this);
        }

        public Builder setCustomData(String str) {
            this.f4072a = str;
            return this;
        }

        public Builder setUserId(String str) {
            this.f4073b = str;
            return this;
        }
    }

    private ServerSideVerificationOptions(Builder builder) {
        this.c = new JSONObject();
        this.f4070a = builder.f4072a;
        this.f4071b = builder.f4073b;
    }

    public String getCustomData() {
        return this.f4070a;
    }

    public JSONObject getOptions() {
        return this.c;
    }

    public String getUserId() {
        return this.f4071b;
    }
}

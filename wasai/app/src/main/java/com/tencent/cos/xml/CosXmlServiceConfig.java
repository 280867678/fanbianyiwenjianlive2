package com.tencent.cos.xml;

import com.tencent.cos.xml.common.VersionInfo;
import com.tencent.qcloud.core.http.HttpConstants;

/* loaded from: classes.dex */
public class CosXmlServiceConfig {
    public static final String DEFAULT_PROTOCOL = "http";
    public static final String DEFAULT_USER_AGENT = VersionInfo.getUserAgent();
    private String appid;
    private boolean isDebuggable;
    private String protocol;
    private String region;
    private String userAgent;

    public CosXmlServiceConfig(Builder builder) {
        this.protocol = builder.protocol;
        this.userAgent = builder.userAgent;
        this.appid = builder.appid;
        this.region = builder.region;
        this.isDebuggable = builder.isDebuggable;
    }

    public String getProtocol() {
        return this.protocol;
    }

    public String getUserAgent() {
        return this.userAgent;
    }

    public String getRegion() {
        return this.region;
    }

    public String getAppid() {
        return this.appid;
    }

    public boolean isDebuggable() {
        return this.isDebuggable;
    }

    /* loaded from: classes.dex */
    public static final class Builder {
        private String appid;
        private String region;
        private String protocol = "http";
        private String userAgent = CosXmlServiceConfig.DEFAULT_USER_AGENT;
        private boolean isDebuggable = false;

        public Builder isHttps(boolean z) {
            if (z) {
                this.protocol = HttpConstants.Scheme.HTTPS;
            } else {
                this.protocol = "http";
            }
            return this;
        }

        public Builder setAppidAndRegion(String str, String str2) {
            this.appid = str;
            this.region = str2;
            return this;
        }

        public Builder setDebuggable(boolean z) {
            this.isDebuggable = z;
            return this;
        }

        public CosXmlServiceConfig builder() {
            return new CosXmlServiceConfig(this);
        }
    }
}

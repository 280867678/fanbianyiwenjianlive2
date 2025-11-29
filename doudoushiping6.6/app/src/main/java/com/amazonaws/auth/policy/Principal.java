package com.amazonaws.auth.policy;

import com.xiaomi.mipush.sdk.C16737c;

/* loaded from: classes2.dex */
public class Principal {

    /* renamed from: a */
    public static final Principal f6102a = new Principal("AWS", "*");

    /* renamed from: b */
    public static final Principal f6103b = new Principal("Service", "*");

    /* renamed from: c */
    public static final Principal f6104c = new Principal("Federated", "*");

    /* renamed from: d */
    public static final Principal f6105d = new Principal("*", "*");

    /* renamed from: e */
    private final String f6106e;

    /* renamed from: f */
    private final String f6107f;

    public Principal(Services services) {
        if (services != null) {
            this.f6106e = services.getServiceId();
            this.f6107f = "Service";
            return;
        }
        throw new IllegalArgumentException("Null AWS service name specified");
    }

    public Principal(String str, String str2) {
        this.f6107f = str;
        this.f6106e = "AWS".equals(str) ? str2.replaceAll(C16737c.f52603s, "") : str2;
    }

    public Principal(String str) {
        if (str != null) {
            this.f6106e = str.replaceAll(C16737c.f52603s, "");
            this.f6107f = "AWS";
            return;
        }
        throw new IllegalArgumentException("Null AWS account ID specified");
    }

    public Principal(WebIdentityProviders webIdentityProviders) {
        if (webIdentityProviders != null) {
            this.f6106e = webIdentityProviders.getWebIdentityProvider();
            this.f6107f = "Federated";
            return;
        }
        throw new IllegalArgumentException("Null web identity provider specified");
    }

    /* renamed from: a */
    public String m66118a() {
        return this.f6107f;
    }

    /* renamed from: b */
    public String m66117b() {
        return this.f6106e;
    }

    /* loaded from: classes2.dex */
    public enum Services {
        AWSDataPipeline("datapipeline.amazonaws.com"),
        AmazonElasticTranscoder("elastictranscoder.amazonaws.com"),
        AmazonEC2("ec2.amazonaws.com"),
        AWSOpsWorks("opsworks.amazonaws.com"),
        AWSCloudHSM("cloudhsm.amazonaws.com"),
        AllServices("*");
        
        private String serviceId;

        Services(String str) {
            this.serviceId = str;
        }

        public String getServiceId() {
            return this.serviceId;
        }

        public static Services fromString(String str) {
            Services[] values;
            if (str == null) {
                return null;
            }
            for (Services services : values()) {
                if (services.getServiceId().equalsIgnoreCase(str)) {
                    return services;
                }
            }
            return null;
        }
    }

    /* loaded from: classes2.dex */
    public enum WebIdentityProviders {
        Facebook("graph.facebook.com"),
        Google("accounts.google.com"),
        Amazon("www.amazon.com"),
        AllProviders("*");
        
        private String webIdentityProvider;

        WebIdentityProviders(String str) {
            this.webIdentityProvider = str;
        }

        public String getWebIdentityProvider() {
            return this.webIdentityProvider;
        }

        public static WebIdentityProviders fromString(String str) {
            WebIdentityProviders[] values;
            if (str == null) {
                return null;
            }
            for (WebIdentityProviders webIdentityProviders : values()) {
                if (webIdentityProviders.getWebIdentityProvider().equalsIgnoreCase(str)) {
                    return webIdentityProviders;
                }
            }
            return null;
        }
    }

    public int hashCode() {
        return ((this.f6107f.hashCode() + 31) * 31) + this.f6106e.hashCode();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Principal)) {
            return false;
        }
        Principal principal = (Principal) obj;
        return m66118a().equals(principal.m66118a()) && m66117b().equals(principal.m66117b());
    }
}

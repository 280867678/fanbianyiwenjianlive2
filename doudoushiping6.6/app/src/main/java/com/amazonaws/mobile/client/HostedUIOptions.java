package com.amazonaws.mobile.client;

import java.util.Map;

/* loaded from: classes2.dex */
public class HostedUIOptions {

    /* renamed from: a */
    private final Builder f6762a;

    HostedUIOptions(Builder builder) {
        this.f6762a = builder;
    }

    /* renamed from: a */
    public String[] m65450a() {
        return this.f6762a.f6763a;
    }

    /* renamed from: b */
    public String m65449b() {
        return this.f6762a.f6764b;
    }

    /* renamed from: c */
    public String m65448c() {
        return this.f6762a.f6765c;
    }

    /* renamed from: d */
    public Boolean m65447d() {
        return this.f6762a.f6766d;
    }

    /* renamed from: e */
    public String m65446e() {
        return this.f6762a.f6767e;
    }

    /* renamed from: f */
    public Map<String, String> m65445f() {
        return this.f6762a.f6768f;
    }

    /* renamed from: g */
    public Map<String, String> m65444g() {
        return this.f6762a.f6769g;
    }

    /* renamed from: h */
    public Map<String, String> m65443h() {
        return this.f6762a.f6770h;
    }

    /* renamed from: i */
    public static Builder m65442i() {
        return new Builder();
    }

    /* loaded from: classes2.dex */
    public static class Builder {

        /* renamed from: a */
        private String[] f6763a;

        /* renamed from: b */
        private String f6764b;

        /* renamed from: c */
        private String f6765c;

        /* renamed from: d */
        private Boolean f6766d;

        /* renamed from: e */
        private String f6767e;

        /* renamed from: f */
        private Map<String, String> f6768f;

        /* renamed from: g */
        private Map<String, String> f6769g;

        /* renamed from: h */
        private Map<String, String> f6770h;

        /* renamed from: a */
        public Builder m65438a(Map<String, String> map) {
            this.f6768f = map;
            return this;
        }

        /* renamed from: b */
        public Builder m65433b(Map<String, String> map) {
            this.f6769g = map;
            return this;
        }

        /* renamed from: c */
        public Builder m65430c(Map<String, String> map) {
            this.f6770h = map;
            return this;
        }

        /* renamed from: a */
        public Builder m65436a(String... strArr) {
            this.f6763a = strArr;
            return this;
        }

        /* renamed from: a */
        public Builder m65439a(String str) {
            this.f6764b = str;
            return this;
        }

        /* renamed from: b */
        public Builder m65434b(String str) {
            this.f6765c = str;
            return this;
        }

        /* renamed from: a */
        public Builder m65437a(boolean z) {
            this.f6766d = Boolean.valueOf(z);
            return this;
        }

        /* renamed from: c */
        public Builder m65431c(String str) {
            this.f6767e = str;
            return this;
        }

        /* renamed from: a */
        public HostedUIOptions m65441a() {
            return new HostedUIOptions(this);
        }
    }
}

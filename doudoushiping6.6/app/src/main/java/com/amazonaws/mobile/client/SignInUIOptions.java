package com.amazonaws.mobile.client;

import android.app.Activity;

/* loaded from: classes2.dex */
public class SignInUIOptions {

    /* renamed from: a */
    private final Builder f6783a;

    SignInUIOptions(Builder builder) {
        this.f6783a = builder;
    }

    /* renamed from: a */
    public Integer m65413a() {
        return this.f6783a.f6784a;
    }

    /* renamed from: b */
    public Integer m65412b() {
        return this.f6783a.f6785b;
    }

    /* renamed from: c */
    public boolean m65411c() {
        return this.f6783a.f6786c;
    }

    /* renamed from: d */
    public Class<? extends Activity> m65410d() {
        return this.f6783a.f6787d;
    }

    /* renamed from: e */
    public HostedUIOptions m65409e() {
        return this.f6783a.f6788e;
    }

    /* renamed from: f */
    public static Builder m65408f() {
        return new Builder();
    }

    /* loaded from: classes2.dex */
    public static class Builder {

        /* renamed from: a */
        private Integer f6784a;

        /* renamed from: b */
        private Integer f6785b;

        /* renamed from: c */
        private boolean f6786c;

        /* renamed from: d */
        private Class<? extends Activity> f6787d;

        /* renamed from: e */
        private HostedUIOptions f6788e;

        /* renamed from: a */
        public Builder m65403a(Integer num) {
            this.f6784a = num;
            return this;
        }

        /* renamed from: b */
        public Builder m65400b(Integer num) {
            this.f6785b = num;
            return this;
        }

        /* renamed from: a */
        public Builder m65402a(boolean z) {
            this.f6786c = z;
            return this;
        }

        /* renamed from: a */
        public Builder m65404a(Class<? extends Activity> cls) {
            this.f6787d = cls;
            return this;
        }

        /* renamed from: a */
        public Builder m65406a(HostedUIOptions hostedUIOptions) {
            this.f6788e = hostedUIOptions;
            return this;
        }

        /* renamed from: a */
        public SignInUIOptions m65407a() {
            return new SignInUIOptions(this);
        }
    }
}

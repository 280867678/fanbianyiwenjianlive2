package com.amazonaws.mobile.client;

/* loaded from: classes2.dex */
public class SignOutOptions {

    /* renamed from: a */
    private final Builder f6789a;

    SignOutOptions(Builder builder) {
        this.f6789a = builder;
    }

    /* renamed from: a */
    public boolean m65396a() {
        return this.f6789a.f6790a;
    }

    /* renamed from: b */
    public boolean m65395b() {
        return this.f6789a.f6791b;
    }

    /* renamed from: c */
    public static Builder m65394c() {
        return new Builder();
    }

    /* loaded from: classes2.dex */
    public static class Builder {

        /* renamed from: a */
        private boolean f6790a;

        /* renamed from: b */
        private boolean f6791b;

        /* renamed from: a */
        public Builder m65391a(boolean z) {
            this.f6790a = z;
            return this;
        }

        /* renamed from: b */
        public Builder m65389b(boolean z) {
            this.f6791b = z;
            return this;
        }

        /* renamed from: a */
        public SignOutOptions m65393a() {
            return new SignOutOptions(this);
        }
    }
}

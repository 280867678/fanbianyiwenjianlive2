package com.amazonaws.mobile.client;

/* loaded from: classes2.dex */
public class FederatedSignInOptions {

    /* renamed from: a */
    private final Builder f6759a;

    FederatedSignInOptions(Builder builder) {
        this.f6759a = builder;
    }

    /* renamed from: a */
    public String m65458a() {
        return this.f6759a.f6760a;
    }

    /* renamed from: b */
    public String m65457b() {
        return this.f6759a.f6761b;
    }

    /* renamed from: c */
    public static Builder m65456c() {
        return new Builder();
    }

    /* loaded from: classes2.dex */
    public static class Builder {

        /* renamed from: a */
        private String f6760a;

        /* renamed from: b */
        private String f6761b;

        /* renamed from: a */
        public Builder m65453a(String str) {
            this.f6761b = str;
            return this;
        }

        /* renamed from: b */
        public Builder m65451b(String str) {
            this.f6760a = str;
            return this;
        }

        /* renamed from: a */
        public FederatedSignInOptions m65455a() {
            return new FederatedSignInOptions(this);
        }
    }
}

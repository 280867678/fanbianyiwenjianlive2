package com.bumptech.glide.integration.webp.p272d;

/* renamed from: com.bumptech.glide.integration.webp.d.n */
/* loaded from: classes.dex */
public final class C3474n {

    /* renamed from: a */
    public static final C3474n f13957a = new C3476b().m14065f().m14068c();

    /* renamed from: b */
    public static final C3474n f13958b = new C3476b().m14066e().m14068c();

    /* renamed from: c */
    public static final C3474n f13959c = new C3476b().m14067d().m14068c();

    /* renamed from: d */
    private EnumC3477c f13960d;

    /* renamed from: e */
    private int f13961e;

    /* renamed from: com.bumptech.glide.integration.webp.d.n$b */
    /* loaded from: classes.dex */
    public static final class C3476b {

        /* renamed from: a */
        private EnumC3477c f13962a;

        /* renamed from: b */
        private int f13963b;

        /* renamed from: c */
        public C3474n m14068c() {
            return new C3474n(this);
        }

        /* renamed from: d */
        public C3476b m14067d() {
            this.f13962a = EnumC3477c.CACHE_ALL;
            return this;
        }

        /* renamed from: e */
        public C3476b m14066e() {
            this.f13962a = EnumC3477c.CACHE_AUTO;
            return this;
        }

        /* renamed from: f */
        public C3476b m14065f() {
            this.f13962a = EnumC3477c.CACHE_NONE;
            return this;
        }
    }

    /* renamed from: com.bumptech.glide.integration.webp.d.n$c */
    /* loaded from: classes.dex */
    public enum EnumC3477c {
        CACHE_NONE,
        CACHE_LIMITED,
        CACHE_AUTO,
        CACHE_ALL
    }

    private C3474n(C3476b c3476b) {
        this.f13960d = c3476b.f13962a;
        this.f13961e = c3476b.f13963b;
    }

    /* renamed from: a */
    public boolean m14073a() {
        return this.f13960d == EnumC3477c.CACHE_ALL;
    }

    /* renamed from: b */
    public int m14072b() {
        return this.f13961e;
    }

    /* renamed from: c */
    public boolean m14071c() {
        return this.f13960d == EnumC3477c.CACHE_NONE;
    }
}

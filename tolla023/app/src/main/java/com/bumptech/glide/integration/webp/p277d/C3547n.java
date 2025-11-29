package com.bumptech.glide.integration.webp.p277d;

/* renamed from: com.bumptech.glide.integration.webp.d.n */
/* loaded from: classes.dex */
public final class C3547n {

    /* renamed from: a */
    public static final C3547n f14130a = new C3549b().m14976f().m14979c();

    /* renamed from: b */
    public static final C3547n f14131b = new C3549b().m14977e().m14979c();

    /* renamed from: c */
    public static final C3547n f14132c = new C3549b().m14978d().m14979c();

    /* renamed from: d */
    private EnumC3550c f14133d;

    /* renamed from: e */
    private int f14134e;

    /* renamed from: com.bumptech.glide.integration.webp.d.n$b */
    /* loaded from: classes.dex */
    public static final class C3549b {

        /* renamed from: a */
        private EnumC3550c f14135a;

        /* renamed from: b */
        private int f14136b;

        /* renamed from: c */
        public C3547n m14979c() {
            return new C3547n(this);
        }

        /* renamed from: d */
        public C3549b m14978d() {
            this.f14135a = EnumC3550c.CACHE_ALL;
            return this;
        }

        /* renamed from: e */
        public C3549b m14977e() {
            this.f14135a = EnumC3550c.CACHE_AUTO;
            return this;
        }

        /* renamed from: f */
        public C3549b m14976f() {
            this.f14135a = EnumC3550c.CACHE_NONE;
            return this;
        }
    }

    /* renamed from: com.bumptech.glide.integration.webp.d.n$c */
    /* loaded from: classes.dex */
    public enum EnumC3550c {
        CACHE_NONE,
        CACHE_LIMITED,
        CACHE_AUTO,
        CACHE_ALL
    }

    private C3547n(C3549b c3549b) {
        this.f14133d = c3549b.f14135a;
        this.f14134e = c3549b.f14136b;
    }

    /* renamed from: a */
    public boolean m14984a() {
        return this.f14133d == EnumC3550c.CACHE_ALL;
    }

    /* renamed from: b */
    public int m14983b() {
        return this.f14134e;
    }

    /* renamed from: c */
    public boolean m14982c() {
        return this.f14133d == EnumC3550c.CACHE_NONE;
    }
}

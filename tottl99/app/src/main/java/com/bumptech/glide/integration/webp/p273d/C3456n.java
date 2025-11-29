package com.bumptech.glide.integration.webp.p273d;

/* renamed from: com.bumptech.glide.integration.webp.d.n */
/* loaded from: classes.dex */
public final class C3456n {

    /* renamed from: a */
    public static final C3456n f13951a = new C3458b().mo12847f().mo12844c();

    /* renamed from: b */
    public static final C3456n f13952b = new C3458b().mo12846e().mo12844c();

    /* renamed from: c */
    public static final C3456n f13953c = new C3458b().mo12845d().mo12844c();

    /* renamed from: d */
    private EnumC3459c f13954d;

    /* renamed from: e */
    private int f13955e;

    /* renamed from: com.bumptech.glide.integration.webp.d.n$b */
    /* loaded from: classes.dex */
    public static final class C3458b {

        /* renamed from: a */
        private EnumC3459c f13956a;

        /* renamed from: b */
        private int f13957b;

        /* renamed from: c */
        public C3456n mo12844c() {
            return new C3456n(this);
        }

        /* renamed from: d */
        public C3458b mo12845d() {
            this.f13956a = EnumC3459c.CACHE_ALL;
            return this;
        }

        /* renamed from: e */
        public C3458b mo12846e() {
            this.f13956a = EnumC3459c.CACHE_AUTO;
            return this;
        }

        /* renamed from: f */
        public C3458b mo12847f() {
            this.f13956a = EnumC3459c.CACHE_NONE;
            return this;
        }
    }

    /* renamed from: com.bumptech.glide.integration.webp.d.n$c */
    /* loaded from: classes.dex */
    public enum EnumC3459c {
        CACHE_NONE,
        CACHE_LIMITED,
        CACHE_AUTO,
        CACHE_ALL
    }

    private C3456n(C3458b c3458b) {
        this.f13954d = c3458b.f13956a;
        this.f13955e = c3458b.f13957b;
    }

    /* renamed from: a */
    public boolean mo12841a() {
        return this.f13954d == EnumC3459c.CACHE_ALL;
    }

    /* renamed from: b */
    public int mo12842b() {
        return this.f13955e;
    }

    /* renamed from: c */
    public boolean mo12843c() {
        return this.f13954d == EnumC3459c.CACHE_NONE;
    }
}

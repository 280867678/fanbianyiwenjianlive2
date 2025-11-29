package com.limit.cache.p341d;

import com.limit.cache.ApplicationC5437b;
import com.p302bw.jus.bean.gen.C4044a;
import com.p302bw.jus.bean.gen.C4047b;

/* renamed from: com.limit.cache.d.t */
/* loaded from: classes.dex */
public class C5496t {

    /* renamed from: a */
    private C4044a f23188a;

    /* renamed from: b */
    private C4047b f23189b;

    /* renamed from: com.limit.cache.d.t$b */
    /* loaded from: classes.dex */
    public static class C5498b {

        /* renamed from: a */
        private static final C5496t f23190a = new C5496t();
    }

    private C5496t() {
        m8195c();
    }

    /* renamed from: b */
    public static C5496t m8196b() {
        return C5498b.f23190a;
    }

    /* renamed from: c */
    private void m8195c() {
        C4044a c4044a = new C4044a(new C4044a.C4045a(ApplicationC5437b.f23061h, "downloadMovie").getWritableDatabase());
        this.f23188a = c4044a;
        this.f23189b = c4044a.m13819d();
    }

    /* renamed from: a */
    public C4047b m8197a() {
        return this.f23189b;
    }
}

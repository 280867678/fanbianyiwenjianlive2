package com.limit.cache.p337d;

import com.limit.cache.ApplicationC5319b;
import com.p298bw.jus.bean.gen.C3953a;
import com.p298bw.jus.bean.gen.C3956b;

/* renamed from: com.limit.cache.d.q */
/* loaded from: classes.dex */
public class C5368q {

    /* renamed from: a */
    private C3953a f20754a;

    /* renamed from: b */
    private C3956b f20755b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.limit.cache.d.q$b */
    /* loaded from: classes.dex */
    public static class C5370b {

        /* renamed from: a */
        private static final C5368q f20756a = new C5368q();
    }

    private C5368q() {
        m23931c();
    }

    /* renamed from: b */
    public static C5368q m23930b() {
        return C5370b.f20756a;
    }

    /* renamed from: c */
    private void m23931c() {
        C3953a c3953a = new C3953a(new C3953a.C3954a(ApplicationC5319b.f20658h, "downloadMovie").getWritableDatabase());
        this.f20754a = c3953a;
        this.f20755b = c3953a.mo13757d();
    }

    /* renamed from: a */
    public C3956b mo20846a() {
        return this.f20755b;
    }
}

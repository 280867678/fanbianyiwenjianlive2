package com.limit.cache.p336d;

import com.limit.cache.ApplicationC5344b;
import com.p297bw.jus.bean.gen.C3971a;
import com.p297bw.jus.bean.gen.C3974b;

/* renamed from: com.limit.cache.d.q */
/* loaded from: classes.dex */
public class C5393q {

    /* renamed from: a */
    private C3971a f22907a;

    /* renamed from: b */
    private C3974b f22908b;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.limit.cache.d.q$b */
    /* loaded from: classes.dex */
    public static class C5395b {

        /* renamed from: a */
        private static final C5393q f22909a = new C5393q();
    }

    private C5393q() {
        m7405c();
    }

    /* renamed from: b */
    public static C5393q m7406b() {
        return C5395b.f22909a;
    }

    /* renamed from: c */
    private void m7405c() {
        C3971a c3971a = new C3971a(new C3971a.C3972a(ApplicationC5344b.f22811h, "downloadMovie").getWritableDatabase());
        this.f22907a = c3971a;
        this.f22908b = c3971a.m12908d();
    }

    /* renamed from: a */
    public C3974b m7407a() {
        return this.f22908b;
    }
}

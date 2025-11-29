package com.tencent.liteav.p372c;

import com.tencent.liteav.p378i.C12757a;
import java.util.List;

/* renamed from: com.tencent.liteav.c.f */
/* loaded from: classes5.dex */
public class C12570f {

    /* renamed from: a */
    private static C12570f f43339a;

    /* renamed from: b */
    private List<C12757a.C12765h> f43340b;

    /* renamed from: a */
    public static C12570f m29484a() {
        if (f43339a == null) {
            synchronized (C12571g.class) {
                if (f43339a == null) {
                    f43339a = new C12570f();
                }
            }
        }
        return f43339a;
    }

    /* renamed from: a */
    public void m29483a(List<C12757a.C12765h> list) {
        this.f43340b = list;
    }

    /* renamed from: b */
    public C12757a.C12765h m29482b() {
        List<C12757a.C12765h> list = this.f43340b;
        if (list == null || list.size() == 0) {
            return null;
        }
        return this.f43340b.get(0);
    }

    /* renamed from: c */
    public void m29481c() {
        List<C12757a.C12765h> list = this.f43340b;
        if (list != null) {
            list.clear();
        }
        this.f43340b = null;
    }
}

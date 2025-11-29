package com.tencent.liteav.p372c;

import com.tencent.liteav.p373d.C12587f;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.tencent.liteav.c.d */
/* loaded from: classes5.dex */
public class C12568d {

    /* renamed from: a */
    private static C12568d f43333a;

    /* renamed from: b */
    private final LinkedList<C12587f> f43334b = new LinkedList<>();

    /* renamed from: c */
    private C12587f f43335c;

    /* renamed from: a */
    public static C12568d m29493a() {
        if (f43333a == null) {
            f43333a = new C12568d();
        }
        return f43333a;
    }

    private C12568d() {
    }

    /* renamed from: a */
    public void m29492a(C12587f fVar) {
        this.f43335c = fVar;
        this.f43334b.add(fVar);
    }

    /* renamed from: b */
    public C12587f m29491b() {
        return this.f43335c;
    }

    /* renamed from: c */
    public void m29490c() {
        if (this.f43334b.size() != 0) {
            this.f43334b.removeLast();
        }
    }

    /* renamed from: d */
    public List<C12587f> m29489d() {
        return this.f43334b;
    }

    /* renamed from: e */
    public void m29488e() {
        this.f43334b.clear();
    }
}

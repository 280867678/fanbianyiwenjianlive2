package com.asha.vrlib.p099b;

import com.asha.vrlib.plugins.hotspot.AbstractC3440a;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: com.asha.vrlib.b.e */
/* loaded from: classes2.dex */
public class C3292e {

    /* renamed from: e */
    private static final Queue<C3292e> f9850e = new LinkedBlockingQueue();

    /* renamed from: a */
    private AbstractC3440a f9851a;

    /* renamed from: b */
    private long f9852b;

    /* renamed from: c */
    private C3304m f9853c;

    /* renamed from: d */
    private C3293f f9854d;

    /* renamed from: a */
    public AbstractC3440a m61024a() {
        return this.f9851a;
    }

    /* renamed from: a */
    public void m61019a(AbstractC3440a aVar) {
        this.f9851a = aVar;
    }

    /* renamed from: b */
    public long m61018b() {
        return this.f9852b;
    }

    /* renamed from: a */
    public void m61023a(long j) {
        this.f9852b = j;
    }

    /* renamed from: c */
    public C3304m m61017c() {
        return this.f9853c;
    }

    /* renamed from: a */
    public void m61020a(C3304m mVar) {
        this.f9853c = mVar;
    }

    /* renamed from: d */
    public C3293f m61016d() {
        return this.f9854d;
    }

    /* renamed from: a */
    public void m61021a(C3293f fVar) {
        this.f9854d = fVar;
    }

    /* renamed from: e */
    public static C3292e m61015e() {
        C3292e poll = f9850e.poll();
        return poll == null ? new C3292e() : poll;
    }

    /* renamed from: a */
    public static void m61022a(C3292e eVar) {
        eVar.f9851a = null;
        eVar.f9852b = 0L;
        eVar.f9853c = null;
        eVar.f9854d = null;
        f9850e.add(eVar);
    }
}

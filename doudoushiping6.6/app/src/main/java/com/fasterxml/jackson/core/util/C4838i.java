package com.fasterxml.jackson.core.util;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.fasterxml.jackson.core.util.i */
/* loaded from: classes4.dex */
class C4838i {

    /* renamed from: a */
    private final Object f14490a = new Object();

    /* renamed from: b */
    private final Map<SoftReference<C4830a>, Boolean> f14491b = new ConcurrentHashMap();

    /* renamed from: c */
    private final ReferenceQueue<C4830a> f14492c = new ReferenceQueue<>();

    C4838i() {
    }

    /* renamed from: a */
    public static C4838i m53893a() {
        return C4839a.f14493a;
    }

    /* renamed from: b */
    public int m53891b() {
        int i;
        synchronized (this.f14490a) {
            i = 0;
            m53890c();
            for (SoftReference<C4830a> softReference : this.f14491b.keySet()) {
                softReference.clear();
                i++;
            }
            this.f14491b.clear();
        }
        return i;
    }

    /* renamed from: a */
    public SoftReference<C4830a> m53892a(C4830a aVar) {
        SoftReference<C4830a> softReference = new SoftReference<>(aVar, this.f14492c);
        this.f14491b.put(softReference, true);
        m53890c();
        return softReference;
    }

    /* renamed from: c */
    private void m53890c() {
        while (true) {
            SoftReference softReference = (SoftReference) this.f14492c.poll();
            if (softReference != null) {
                this.f14491b.remove(softReference);
            } else {
                return;
            }
        }
    }

    /* renamed from: com.fasterxml.jackson.core.util.i$a */
    /* loaded from: classes4.dex */
    private static final class C4839a {

        /* renamed from: a */
        static final C4838i f14493a = new C4838i();

        private C4839a() {
        }
    }
}

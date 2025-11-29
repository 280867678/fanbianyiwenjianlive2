package com;

import arm.g;
import arm.yf;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ۖۢۖۖۢۢۢۖۖۢۢۢۢۖۖۖۢۖۢۖۢۖۖۢۢۖۢۖۢۢ */
/* renamed from: com.nX */
/* loaded from: classes6.dex */
public class C8537nX {

    /* renamed from: a */
    public final AtomicReference<yf> f27544a = new AtomicReference<>();

    /* renamed from: b */
    public final g<yf, List<Class<?>>> f27545b = new C4569eW();

    /* renamed from: a */
    public List<Class<?>> m42188a(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        List<Class<?>> list;
        C11495sV andSet = this.f27544a.getAndSet(null);
        if (andSet == null) {
            andSet = new C11495sV(cls, cls2, cls3);
        } else {
            andSet.f39326a = cls;
            andSet.f39327b = cls2;
            andSet.f39328c = cls3;
        }
        synchronized (this.f27545b) {
            list = (List) this.f27545b.get(andSet);
        }
        this.f27544a.set(andSet);
        return list;
    }

    /* renamed from: a */
    public void m42187a(Class<?> cls, Class<?> cls2, Class<?> cls3, List<Class<?>> list) {
        synchronized (this.f27545b) {
            this.f27545b.put(new C11495sV(cls, cls2, cls3), list);
        }
    }
}

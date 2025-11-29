package com;

import arm.d9;
import arm.g;
import arm.yf;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ۢۖۢۢۢۢۖۢۖۖۖۢۖۖۖۢۖۖۖۢۖۖۢۢۖۖۖۢۖۢ */
/* renamed from: com.nq */
/* loaded from: classes6.dex */
public class C8556nq {

    /* renamed from: c */
    public static final d9<?, ?, ?> f27602c = new C3938cE(Object.class, Object.class, Object.class, Collections.singletonList(new C8530nQ(Object.class, Object.class, Object.class, Collections.emptyList(), new C8536nW(), null)), null);

    /* renamed from: a */
    public final g<yf, d9<?, ?, ?>> f27603a = new C4569eW();

    /* renamed from: b */
    public final AtomicReference<yf> f27604b = new AtomicReference<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <Data, TResource, Transcode> d9<Data, TResource, Transcode> m42146a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        C3938cE cEVar;
        C11495sV andSet = this.f27604b.getAndSet(null);
        if (andSet == null) {
            andSet = new C11495sV();
        }
        andSet.f39326a = cls;
        andSet.f39327b = cls2;
        andSet.f39328c = cls3;
        synchronized (this.f27603a) {
            cEVar = (C3938cE) this.f27603a.get(andSet);
        }
        this.f27604b.set(andSet);
        return cEVar;
    }

    /* renamed from: a */
    public void m42145a(Class<?> cls, Class<?> cls2, Class<?> cls3, d9<?, ?, ?> d9Var) {
        synchronized (this.f27603a) {
            g<yf, d9<?, ?, ?>> gVar = this.f27603a;
            C11495sV sVVar = new C11495sV(cls, cls2, cls3);
            if (d9Var == null) {
                d9Var = f27602c;
            }
            gVar.put(sVVar, d9Var);
        }
    }
}

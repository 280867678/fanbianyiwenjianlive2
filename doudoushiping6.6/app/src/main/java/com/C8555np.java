package com;

import arm.qd;
import arm.rd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: ۖۖۢۖۢۢۢۢۢۢۢۢۢۢۢۖۢۖۖۖۖۢۢۢۢۢۢۖۖۢ */
/* renamed from: com.np */
/* loaded from: classes6.dex */
public class C8555np {

    /* renamed from: a */
    public final List<rd.a<?, ?>> f27601a = new ArrayList();

    /* renamed from: a */
    public synchronized <Z, R> qd<Z, R> m42149a(Class<Z> cls, Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return C8536nW.f27543a;
        }
        for (C8554no noVar : this.f27601a) {
            if (noVar.m42150a(cls, cls2)) {
                return noVar.f27600c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    /* renamed from: a */
    public synchronized <Z, R> void m42148a(Class<Z> cls, Class<R> cls2, qd<Z, R> qdVar) {
        this.f27601a.add(new C8554no(cls, cls2, qdVar));
    }

    /* renamed from: b */
    public synchronized <Z, R> List<Class<R>> m42147b(Class<Z> cls, Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        Iterator<rd.a<?, ?>> it2 = this.f27601a.iterator();
        while (it2.hasNext()) {
            if (it2.next().m42150a(cls, cls2)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }
}

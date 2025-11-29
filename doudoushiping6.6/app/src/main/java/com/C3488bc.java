package com;

import arm.ok;
import java.util.LinkedHashSet;
import java.util.Set;

/* compiled from: ۖۢۢۖۢۖۢۖۖۢۖۖۖۢۖۢۢۖۖۖۖۢۖۖۢۢۖۢۢۖ */
/* renamed from: com.bc */
/* loaded from: classes6.dex */
public final class C3488bc {

    /* renamed from: a */
    public final Set<ok> f10395a = new LinkedHashSet();

    /* renamed from: a */
    public synchronized void m60328a(C8062lf lfVar) {
        this.f10395a.remove(lfVar);
    }

    /* renamed from: b */
    public synchronized void m60327b(C8062lf lfVar) {
        this.f10395a.add(lfVar);
    }

    /* renamed from: c */
    public synchronized boolean m60326c(C8062lf lfVar) {
        return this.f10395a.contains(lfVar);
    }
}

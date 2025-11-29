package com;

import arm.j7;
import arm.j8;
import arm.z8;
import java.lang.ref.ReferenceQueue;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: ۢۢۢۖۖۖۖۢۖۖۖۢۖۖۖۢۢۖۢۢۢۢۢۢۢۢۖۖۢۢ */
/* renamed from: com.gW */
/* loaded from: classes6.dex */
public final class C5192gW {

    /* renamed from: a */
    public final boolean f15442a;

    /* renamed from: b */
    public final Map<j7, j8.b> f15443b = new HashMap();

    /* renamed from: c */
    public final ReferenceQueue<z8<?>> f15444c = new ReferenceQueue<>();

    /* renamed from: d */
    public AbstractC11363pw f15445d;

    public C5192gW(boolean z) {
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC5190gU());
        this.f15442a = z;
        newSingleThreadExecutor.execute(new RunnableC7569hU(this));
    }

    /* renamed from: a */
    public synchronized void m52375a(j7 j7Var, z8<?> z8Var) {
        C5191gV put = this.f15443b.put(j7Var, new C5191gV(j7Var, z8Var, this.f15444c, this.f15442a));
        if (put != null) {
            put.f15441c = null;
            put.clear();
        }
    }

    /* renamed from: a */
    public void m52374a(C5191gV gVVar) {
        synchronized (this) {
            this.f15443b.remove(gVVar.f15439a);
            if (gVVar.f15440b && gVVar.f15441c != null) {
                this.f15445d.mo33747a(gVVar.f15439a, new C15954tx<>(gVVar.f15441c, true, false, gVVar.f15439a, this.f15445d));
            }
        }
    }

    /* renamed from: a */
    public void m52373a(AbstractC11363pw pwVar) {
        synchronized (pwVar) {
            synchronized (this) {
                this.f15445d = pwVar;
            }
        }
    }

    /* renamed from: b */
    public synchronized z8<?> m52372b(j7 j7Var) {
        C5191gV gVVar = (C5191gV) this.f15443b.get(j7Var);
        if (gVVar == null) {
            return null;
        }
        C15954tx txVar = gVVar.get();
        if (txVar == null) {
            m52374a(gVVar);
        }
        return txVar;
    }

    /* renamed from: a */
    public synchronized void m52376a(AbstractC4545dz dzVar) {
        C5191gV remove = this.f15443b.remove(dzVar);
        if (remove != null) {
            remove.f15441c = null;
            remove.clear();
        }
    }
}

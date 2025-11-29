package com.google.android.gms.internal.p218c;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.c.j */
/* loaded from: classes.dex */
final class C3426j extends WeakReference<Throwable> {

    /* renamed from: a */
    private final int f21932a;

    public C3426j(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        if (th != null) {
            this.f21932a = System.identityHashCode(th);
            return;
        }
        throw new NullPointerException("The referent cannot be null");
    }

    public final int hashCode() {
        return this.f21932a;
    }

    public final boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C3426j jVar = (C3426j) obj;
        return this.f21932a == jVar.f21932a && get() == jVar.get();
    }
}

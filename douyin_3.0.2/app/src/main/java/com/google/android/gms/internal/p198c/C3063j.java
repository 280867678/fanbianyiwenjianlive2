package com.google.android.gms.internal.p198c;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.gms.internal.c.j */
/* loaded from: classes.dex */
final class C3063j extends WeakReference<Throwable> {

    /* renamed from: a */
    private final int f19906a;

    public C3063j(Throwable th, ReferenceQueue<Throwable> referenceQueue) {
        super(th, referenceQueue);
        if (th != null) {
            this.f19906a = System.identityHashCode(th);
            return;
        }
        throw new NullPointerException("The referent cannot be null");
    }

    public final int hashCode() {
        return this.f19906a;
    }

    public final boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C3063j jVar = (C3063j) obj;
        return this.f19906a == jVar.f19906a && get() == jVar.get();
    }
}

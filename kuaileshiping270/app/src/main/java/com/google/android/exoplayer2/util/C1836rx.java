package com.google.android.exoplayer2.util;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.google.android.exoplayer2.util.rx */
/* loaded from: classes5.dex */
public final class C1836rx<T> implements AbstractC1944ux<T> {
    public final AtomicReference<AbstractC1944ux<T>> OooO00o;

    public C1836rx(AbstractC1944ux<? extends T> uxVar) {
        C1907tw.OooO0o0(uxVar, "sequence");
        this.OooO00o = new AtomicReference<>(uxVar);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1944ux
    public Iterator<T> iterator() {
        AbstractC1944ux<T> andSet = this.OooO00o.getAndSet(null);
        if (andSet != null) {
            return andSet.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}

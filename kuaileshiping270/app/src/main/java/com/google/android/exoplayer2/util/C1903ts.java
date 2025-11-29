package com.google.android.exoplayer2.util;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: com.google.android.exoplayer2.util.ts */
/* loaded from: classes5.dex */
public final class C1903ts<T> implements AbstractC1615ls<T>, Serializable {
    public static final AtomicReferenceFieldUpdater<C1903ts<?>, Object> OooO0o = AtomicReferenceFieldUpdater.newUpdater(C1903ts.class, Object.class, "OooO0o0");
    public volatile AbstractC1618lv<? extends T> OooO0Oo;
    public volatile Object OooO0o0 = C2049xs.OooO00o;

    public C1903ts(AbstractC1618lv<? extends T> lvVar) {
        C1907tw.OooO0o0(lvVar, "initializer");
        this.OooO0Oo = lvVar;
        C2049xs xsVar = C2049xs.OooO00o;
    }

    public boolean OooO00o() {
        return this.OooO0o0 != C2049xs.OooO00o;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1615ls
    public T getValue() {
        T t = (T) this.OooO0o0;
        if (t != C2049xs.OooO00o) {
            return t;
        }
        AbstractC1618lv<? extends T> lvVar = this.OooO0Oo;
        if (lvVar != null) {
            T invoke = lvVar.invoke();
            if (OooO0o.compareAndSet(this, C2049xs.OooO00o, invoke)) {
                this.OooO0Oo = null;
                return invoke;
            }
        }
        return (T) this.OooO0o0;
    }

    public String toString() {
        return OooO00o() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}

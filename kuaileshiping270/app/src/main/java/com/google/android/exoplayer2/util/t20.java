package com.google.android.exoplayer2.util;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes5.dex */
public abstract class t20<T> extends i30 {
    public static final AtomicReferenceFieldUpdater OooO00o = AtomicReferenceFieldUpdater.newUpdater(t20.class, Object.class, "_consensus");
    public volatile Object _consensus = s20.OooO00o;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.util.i30
    public t20<?> OooO00o() {
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.util.i30
    public final Object OooO0OO(Object obj) {
        Object obj2 = this._consensus;
        if (obj2 == s20.OooO00o) {
            obj2 = OooO0o0(OooO0oO(obj));
        }
        OooO0Oo(obj, obj2);
        return obj2;
    }

    public abstract void OooO0Oo(T t, Object obj);

    public long OooO0o() {
        return 0L;
    }

    public final Object OooO0o0(Object obj) {
        if (c00.OooO00o()) {
            if (!(obj != s20.OooO00o)) {
                throw new AssertionError();
            }
        }
        Object obj2 = this._consensus;
        Object obj3 = s20.OooO00o;
        return obj2 != obj3 ? obj2 : OooO00o.compareAndSet(this, obj3, obj) ? obj : this._consensus;
    }

    public abstract Object OooO0oO(T t);
}

package com.google.android.exoplayer2.util;

import java.io.Serializable;

/* renamed from: com.google.android.exoplayer2.util.us */
/* loaded from: classes5.dex */
public final class C1939us<T> implements AbstractC1615ls<T>, Serializable {
    public AbstractC1618lv<? extends T> OooO0Oo;
    public final Object OooO0o;
    public volatile Object OooO0o0;

    public C1939us(AbstractC1618lv<? extends T> lvVar, Object obj) {
        C1907tw.OooO0o0(lvVar, "initializer");
        this.OooO0Oo = lvVar;
        this.OooO0o0 = C2049xs.OooO00o;
        this.OooO0o = obj == null ? this : obj;
    }

    public boolean OooO00o() {
        return this.OooO0o0 != C2049xs.OooO00o;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1615ls
    public T getValue() {
        T t;
        T t2 = (T) this.OooO0o0;
        if (t2 != C2049xs.OooO00o) {
            return t2;
        }
        synchronized (this.OooO0o) {
            t = (T) this.OooO0o0;
            if (t == C2049xs.OooO00o) {
                AbstractC1618lv<? extends T> lvVar = this.OooO0Oo;
                C1907tw.OooO0OO(lvVar);
                t = lvVar.invoke();
                this.OooO0o0 = t;
                this.OooO0Oo = null;
            }
        }
        return t;
    }

    public String toString() {
        return OooO00o() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ C1939us(AbstractC1618lv lvVar, Object obj, int i, C1728ow owVar) {
        this(lvVar, (i & 2) != 0 ? null : obj);
    }
}

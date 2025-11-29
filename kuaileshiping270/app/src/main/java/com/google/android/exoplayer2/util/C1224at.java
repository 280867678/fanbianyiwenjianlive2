package com.google.android.exoplayer2.util;

import java.io.Serializable;

/* renamed from: com.google.android.exoplayer2.util.at */
/* loaded from: classes5.dex */
public final class C1224at<T> implements AbstractC1615ls<T>, Serializable {
    public AbstractC1618lv<? extends T> OooO0Oo;
    public Object OooO0o0 = C2049xs.OooO00o;

    public C1224at(AbstractC1618lv<? extends T> lvVar) {
        C1907tw.OooO0o0(lvVar, "initializer");
        this.OooO0Oo = lvVar;
    }

    public boolean OooO00o() {
        return this.OooO0o0 != C2049xs.OooO00o;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1615ls
    public T getValue() {
        if (this.OooO0o0 == C2049xs.OooO00o) {
            AbstractC1618lv<? extends T> lvVar = this.OooO0Oo;
            C1907tw.OooO0OO(lvVar);
            this.OooO0o0 = lvVar.invoke();
            this.OooO0Oo = null;
        }
        return (T) this.OooO0o0;
    }

    public String toString() {
        return OooO00o() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}

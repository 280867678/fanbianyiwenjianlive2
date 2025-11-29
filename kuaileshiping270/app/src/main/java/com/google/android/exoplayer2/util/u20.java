package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final class u20 implements AbstractC2056xz {
    public final AbstractC1582ku OooO0Oo;

    public u20(AbstractC1582ku kuVar) {
        this.OooO0Oo = kuVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2056xz
    public AbstractC1582ku getCoroutineContext() {
        return this.OooO0Oo;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + getCoroutineContext() + ')';
    }
}

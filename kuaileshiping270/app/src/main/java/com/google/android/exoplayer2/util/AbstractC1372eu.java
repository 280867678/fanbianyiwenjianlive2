package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1582ku;

/* renamed from: com.google.android.exoplayer2.util.eu */
/* loaded from: classes5.dex */
public abstract class AbstractC1372eu implements AbstractC1582ku.OooO0O0 {
    public final AbstractC1582ku.OooO0OO<?> key;

    public AbstractC1372eu(AbstractC1582ku.OooO0OO<?> oooO0OO) {
        C1907tw.OooO0o0(oooO0OO, "key");
        this.key = oooO0OO;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public <R> R fold(R r, AbstractC1227aw<? super R, ? super AbstractC1582ku.OooO0O0, ? extends R> awVar) {
        C1907tw.OooO0o0(awVar, "operation");
        return (R) AbstractC1582ku.OooO0O0.OooO00o.OooO00o(this, r, awVar);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku.OooO0O0, com.google.android.exoplayer2.util.AbstractC1582ku
    public <E extends AbstractC1582ku.OooO0O0> E get(AbstractC1582ku.OooO0OO<E> oooO0OO) {
        C1907tw.OooO0o0(oooO0OO, "key");
        return (E) AbstractC1582ku.OooO0O0.OooO00o.OooO0O0(this, oooO0OO);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku.OooO0O0
    public AbstractC1582ku.OooO0OO<?> getKey() {
        return this.key;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public AbstractC1582ku minusKey(AbstractC1582ku.OooO0OO<?> oooO0OO) {
        C1907tw.OooO0o0(oooO0OO, "key");
        return AbstractC1582ku.OooO0O0.OooO00o.OooO0OO(this, oooO0OO);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public AbstractC1582ku plus(AbstractC1582ku kuVar) {
        C1907tw.OooO0o0(kuVar, "context");
        return AbstractC1582ku.OooO0O0.OooO00o.OooO0Oo(this, kuVar);
    }
}

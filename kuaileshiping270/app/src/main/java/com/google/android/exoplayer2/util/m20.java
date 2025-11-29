package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1582ku;

/* loaded from: classes5.dex */
public final class m20 implements AbstractC1582ku.OooO0O0 {
    public static final OooO00o OooO0o = new OooO00o(null);
    public final AbstractC1582ku.OooO0OO<?> OooO0Oo = OooO0o;
    public final Throwable OooO0o0;

    /* loaded from: classes5.dex */
    public static final class OooO00o implements AbstractC1582ku.OooO0OO<m20> {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    public m20(Throwable th) {
        this.OooO0o0 = th;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public <R> R fold(R r, AbstractC1227aw<? super R, ? super AbstractC1582ku.OooO0O0, ? extends R> awVar) {
        return (R) AbstractC1582ku.OooO0O0.OooO00o.OooO00o(this, r, awVar);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku.OooO0O0, com.google.android.exoplayer2.util.AbstractC1582ku
    public <E extends AbstractC1582ku.OooO0O0> E get(AbstractC1582ku.OooO0OO<E> oooO0OO) {
        return (E) AbstractC1582ku.OooO0O0.OooO00o.OooO0O0(this, oooO0OO);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku.OooO0O0
    public AbstractC1582ku.OooO0OO<?> getKey() {
        return this.OooO0Oo;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public AbstractC1582ku minusKey(AbstractC1582ku.OooO0OO<?> oooO0OO) {
        return AbstractC1582ku.OooO0O0.OooO00o.OooO0OO(this, oooO0OO);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public AbstractC1582ku plus(AbstractC1582ku kuVar) {
        return AbstractC1582ku.OooO0O0.OooO00o.OooO0Oo(this, kuVar);
    }
}

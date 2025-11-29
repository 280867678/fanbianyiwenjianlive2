package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.yu */
/* loaded from: classes5.dex */
public abstract class AbstractC2088yu extends AbstractC1762pu {
    public AbstractC2088yu(AbstractC1476hu<Object> huVar) {
        super(huVar);
        if (huVar != null) {
            if (!(huVar.getContext() == C1617lu.OooO0Oo)) {
                throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1476hu
    public AbstractC1582ku getContext() {
        return C1617lu.OooO0Oo;
    }
}

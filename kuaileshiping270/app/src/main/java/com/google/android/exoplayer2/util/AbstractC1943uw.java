package com.google.android.exoplayer2.util;

import java.io.Serializable;

/* renamed from: com.google.android.exoplayer2.util.uw */
/* loaded from: classes7.dex */
public abstract class AbstractC1943uw<R> implements AbstractC1764pw<R>, Serializable {
    public final int arity;

    public AbstractC1943uw(int i) {
        this.arity = i;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1764pw
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String OooO0o0 = C2016ww.OooO0o0(this);
        C1907tw.OooO0Oo(OooO0o0, "Reflection.renderLambdaToString(this)");
        return OooO0o0;
    }
}

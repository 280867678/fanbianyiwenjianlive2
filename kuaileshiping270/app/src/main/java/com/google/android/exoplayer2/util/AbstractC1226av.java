package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.av */
/* loaded from: classes7.dex */
public abstract class AbstractC1226av extends AbstractC1870su implements AbstractC1764pw<Object> {
    public final int arity;

    public AbstractC1226av(int i, AbstractC1476hu<Object> huVar) {
        super(huVar);
        this.arity = i;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1764pw
    public int getArity() {
        return this.arity;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1762pu
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String OooO0Oo = C2016ww.OooO0Oo(this);
        C1907tw.OooO0Oo(OooO0Oo, "Reflection.renderLambdaToString(this)");
        return OooO0Oo;
    }

    public AbstractC1226av(int i) {
        this(i, null);
    }
}

package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public class k30<T> extends AbstractC1909ty<T> implements AbstractC1905tu {
    public final AbstractC1476hu<T> OooO0oO;

    /* JADX WARN: Multi-variable type inference failed */
    public k30(AbstractC1582ku kuVar, AbstractC1476hu<? super T> huVar) {
        super(kuVar, true);
        this.OooO0oO = huVar;
    }

    @Override // com.google.android.exoplayer2.util.j10
    public void OooOO0O(Object obj) {
        w20.OooO0OO(C1689nu.OooO0O0(this.OooO0oO), C1767pz.OooO00o(obj, this.OooO0oO), null, 2, null);
    }

    @Override // com.google.android.exoplayer2.util.j10
    public final boolean Oooo0o0() {
        return true;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1905tu
    public final AbstractC1905tu getCallerFrame() {
        return (AbstractC1905tu) this.OooO0oO;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1905tu
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    public final c10 o00ooo() {
        return (c10) this.OooO0o.get(c10.OooO0OO);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1909ty
    public void o0OoOo0(Object obj) {
        AbstractC1476hu<T> huVar = this.OooO0oO;
        huVar.resumeWith(C1767pz.OooO00o(obj, huVar));
    }
}

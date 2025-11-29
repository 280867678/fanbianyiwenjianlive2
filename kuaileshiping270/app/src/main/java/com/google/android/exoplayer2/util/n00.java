package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final class n00 extends AbstractC2092yy {
    public final m00 OooO0Oo;

    public n00(m00 m00Var) {
        this.OooO0Oo = m00Var;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2128zy
    public void OooO0O0(Throwable th) {
        this.OooO0Oo.OooO0Oo();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2015wv
    public /* bridge */ /* synthetic */ C2122zs invoke(Throwable th) {
        OooO0O0(th);
        return C2122zs.OooO00o;
    }

    public String toString() {
        return "DisposeOnCancel[" + this.OooO0Oo + ']';
    }
}

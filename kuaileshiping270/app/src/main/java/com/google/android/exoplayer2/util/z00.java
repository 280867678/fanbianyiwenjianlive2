package com.google.android.exoplayer2.util;

/* loaded from: classes5.dex */
public final class z00 extends AbstractC2092yy {
    public final AbstractC2015wv<Throwable, C2122zs> OooO0Oo;

    /* JADX WARN: Multi-variable type inference failed */
    public z00(AbstractC2015wv<? super Throwable, C2122zs> wvVar) {
        this.OooO0Oo = wvVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2128zy
    public void OooO0O0(Throwable th) {
        this.OooO0Oo.invoke(th);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2015wv
    public /* bridge */ /* synthetic */ C2122zs invoke(Throwable th) {
        OooO0O0(th);
        return C2122zs.OooO00o;
    }

    public String toString() {
        return "InvokeOnCancel[" + d00.OooO00o(this.OooO0Oo) + '@' + d00.OooO0O0(this) + ']';
    }
}

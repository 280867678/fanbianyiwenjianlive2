package com.google.android.exoplayer2.util;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes5.dex */
public final class a10 extends e10<c10> {
    public static final AtomicIntegerFieldUpdater OooO = AtomicIntegerFieldUpdater.newUpdater(a10.class, "_invoked");
    public final AbstractC2015wv<Throwable, C2122zs> OooO0oo;
    public volatile int _invoked = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public a10(c10 c10Var, AbstractC2015wv<? super Throwable, C2122zs> wvVar) {
        super(c10Var);
        this.OooO0oo = wvVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1694nz
    public void OooOOo(Throwable th) {
        if (OooO.compareAndSet(this, 0, 1)) {
            this.OooO0oo.invoke(th);
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2015wv
    public /* bridge */ /* synthetic */ C2122zs invoke(Throwable th) {
        OooOOo(th);
        return C2122zs.OooO00o;
    }

    @Override // com.google.android.exoplayer2.util.c30
    public String toString() {
        return "InvokeOnCancelling[" + d00.OooO00o(this) + '@' + d00.OooO0O0(this) + ']';
    }
}

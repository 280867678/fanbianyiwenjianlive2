package com.google.android.exoplayer2.util;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* loaded from: classes5.dex */
public final class i00<T> extends k30<T> {
    public static final AtomicIntegerFieldUpdater OooO0oo = AtomicIntegerFieldUpdater.newUpdater(i00.class, "_decision");
    public volatile int _decision = 0;

    public i00(AbstractC1582ku kuVar, AbstractC1476hu<? super T> huVar) {
        super(kuVar, huVar);
    }

    @Override // com.google.android.exoplayer2.util.k30, com.google.android.exoplayer2.util.j10
    public void OooOO0O(Object obj) {
        o0OoOo0(obj);
    }

    public final boolean o00oO0O() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!OooO0oo.compareAndSet(this, 0, 1));
        return true;
    }

    public final boolean o00oO0o() {
        do {
            int i = this._decision;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!OooO0oo.compareAndSet(this, 0, 2));
        return true;
    }

    @Override // com.google.android.exoplayer2.util.k30, com.google.android.exoplayer2.util.AbstractC1909ty
    public void o0OoOo0(Object obj) {
        if (!o00oO0o()) {
            w20.OooO0OO(C1689nu.OooO0O0(this.OooO0oO), C1767pz.OooO00o(obj, this.OooO0oO), null, 2, null);
        }
    }

    public final Object oo000o() {
        if (o00oO0O()) {
            return C1726ou.OooO0OO();
        }
        Object OooO0oo2 = k10.OooO0oo(Oooo00O());
        if (!(OooO0oo2 instanceof C1622lz)) {
            return OooO0oo2;
        }
        throw ((C1622lz) OooO0oo2).OooO00o;
    }
}

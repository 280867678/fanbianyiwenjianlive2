package com.google.android.exoplayer2.util;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.exoplayer2.util.gx */
/* loaded from: classes5.dex */
public final class C1445gx extends AbstractC2013wt {
    public final int OooO0Oo;
    public int OooO0o;
    public boolean OooO0o0;
    public final int OooO0oO;

    public C1445gx(int i, int i2, int i3) {
        this.OooO0oO = i3;
        this.OooO0Oo = i2;
        boolean z = true;
        if (i3 <= 0 ? i < i2 : i > i2) {
            z = false;
        }
        this.OooO0o0 = z;
        this.OooO0o = !z ? this.OooO0Oo : i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.OooO0o0;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2013wt
    public int nextInt() {
        int i = this.OooO0o;
        if (i != this.OooO0Oo) {
            this.OooO0o = this.OooO0oO + i;
        } else if (this.OooO0o0) {
            this.OooO0o0 = false;
        } else {
            throw new NoSuchElementException();
        }
        return i;
    }
}

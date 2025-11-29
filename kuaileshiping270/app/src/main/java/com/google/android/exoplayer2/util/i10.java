package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.c10;

/* loaded from: classes5.dex */
public abstract class i10<J extends c10> extends AbstractC1694nz implements m00, x00 {
    public final J OooO0oO;

    public i10(J j) {
        this.OooO0oO = j;
    }

    @Override // com.google.android.exoplayer2.util.x00
    public n10 OooO0OO() {
        return null;
    }

    @Override // com.google.android.exoplayer2.util.m00
    public void OooO0Oo() {
        J j = this.OooO0oO;
        if (j != null) {
            ((j10) j).OoooOo0(this);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlinx.coroutines.JobSupport");
    }

    @Override // com.google.android.exoplayer2.util.x00
    public boolean isActive() {
        return true;
    }
}

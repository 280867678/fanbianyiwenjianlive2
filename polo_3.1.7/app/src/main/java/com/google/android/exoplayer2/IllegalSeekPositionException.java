package com.google.android.exoplayer2;

import e.j.a.a.g0;

/* loaded from: classes.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final g0 timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(g0 g0Var, int i2, long j) {
        this.timeline = g0Var;
        this.windowIndex = i2;
        this.positionMs = j;
    }
}

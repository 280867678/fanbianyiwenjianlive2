package com.google.android.exoplayer2;

import p067e.p170j.p171a.p172a.Timeline;

/* loaded from: classes.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final Timeline timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(Timeline g0Var, int i, long j) {
        this.timeline = g0Var;
        this.windowIndex = i;
        this.positionMs = j;
    }
}

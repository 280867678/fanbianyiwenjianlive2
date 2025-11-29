package com.google.android.exoplayer2;

/* loaded from: classes4.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final AbstractC5959af timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(AbstractC5959af afVar, int i, long j) {
        this.timeline = afVar;
        this.windowIndex = i;
        this.positionMs = j;
    }
}

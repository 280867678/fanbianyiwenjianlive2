package com.google.android.exoplayer2;

/* loaded from: classes.dex */
public final class IllegalSeekPositionException extends IllegalStateException {

    /* renamed from: a */
    public final Timeline f13982a;

    /* renamed from: b */
    public final int f13983b;

    /* renamed from: c */
    public final long f13984c;

    public IllegalSeekPositionException(Timeline timeline, int i, long j) {
        this.f13982a = timeline;
        this.f13983b = i;
        this.f13984c = j;
    }
}

package com.google.android.exoplayer2.trackselection;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroup;

/* compiled from: FixedTrackSelection.java */
/* loaded from: classes.dex */
public final class c extends b {
    private final int g;
    @Nullable
    private final Object h;

    public c(TrackGroup trackGroup, int i) {
        this(trackGroup, i, 0, null);
    }

    @Override // com.google.android.exoplayer2.trackselection.e
    public void a(long j, long j2, long j3) {
    }

    @Override // com.google.android.exoplayer2.trackselection.e
    public int b() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.trackselection.e
    public int g() {
        return this.g;
    }

    @Override // com.google.android.exoplayer2.trackselection.e
    @Nullable
    public Object h() {
        return this.h;
    }

    public c(TrackGroup trackGroup, int i, int i2, @Nullable Object obj) {
        super(trackGroup, i);
        this.g = i2;
        this.h = obj;
    }
}

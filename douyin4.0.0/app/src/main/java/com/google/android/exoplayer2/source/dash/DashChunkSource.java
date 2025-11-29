package com.google.android.exoplayer2.source.dash;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.dash.PlayerEmsgHandler;
import com.google.android.exoplayer2.source.dash.p190a.DashManifest;
import com.google.android.exoplayer2.source.p189a.ChunkSource;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;

/* renamed from: com.google.android.exoplayer2.source.dash.b */
/* loaded from: classes.dex */
public interface DashChunkSource extends ChunkSource {

    /* compiled from: DashChunkSource.java */
    /* renamed from: com.google.android.exoplayer2.source.dash.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC2669a {
        /* renamed from: a */
        DashChunkSource mo24481a(LoaderErrorThrower rVar, DashManifest bVar, int i, int[] iArr, TrackSelection fVar, int i2, long j, boolean z, boolean z2, @Nullable PlayerEmsgHandler.C2686c cVar);
    }

    /* renamed from: a */
    void mo24487a(DashManifest bVar, int i);
}

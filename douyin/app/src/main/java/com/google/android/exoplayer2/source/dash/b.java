package com.google.android.exoplayer2.source.dash;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.d0.g;
import com.google.android.exoplayer2.source.dash.i;
import com.google.android.exoplayer2.trackselection.f;
import com.google.android.exoplayer2.upstream.r;

/* compiled from: DashChunkSource.java */
/* loaded from: classes.dex */
public interface b extends g {

    /* compiled from: DashChunkSource.java */
    /* loaded from: classes.dex */
    public interface a {
        b a(r rVar, com.google.android.exoplayer2.source.dash.k.b bVar, int i, int[] iArr, f fVar, int i2, long j, boolean z, boolean z2, @Nullable i.c cVar);
    }

    void a(com.google.android.exoplayer2.source.dash.k.b bVar, int i);
}

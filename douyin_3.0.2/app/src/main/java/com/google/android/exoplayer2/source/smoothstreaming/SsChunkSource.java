package com.google.android.exoplayer2.source.smoothstreaming;

import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.source.p169a.ChunkSource;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.trackselection.TrackSelection;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;

/* renamed from: com.google.android.exoplayer2.source.smoothstreaming.d */
/* loaded from: classes.dex */
public interface SsChunkSource extends ChunkSource {

    /* compiled from: SsChunkSource.java */
    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC2373a {
        /* renamed from: a */
        SsChunkSource mo21515a(LoaderErrorThrower rVar, SsManifest aVar, int i, TrackSelection fVar, TrackEncryptionBox[] gVarArr);
    }

    /* renamed from: a */
    void mo21516a(SsManifest aVar);
}

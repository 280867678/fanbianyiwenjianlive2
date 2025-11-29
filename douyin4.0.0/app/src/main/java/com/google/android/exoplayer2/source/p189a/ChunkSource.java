package com.google.android.exoplayer2.source.p189a;

import com.google.android.exoplayer2.SeekParameters;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.a.g */
/* loaded from: classes.dex */
public interface ChunkSource {
    /* renamed from: a */
    int mo24106a(long j, List<? extends MediaChunk> list);

    /* renamed from: a */
    long mo24107a(long j, SeekParameters aaVar);

    /* renamed from: a */
    void mo24109a() throws IOException;

    /* renamed from: a */
    void mo24104a(Chunk cVar);

    /* renamed from: a */
    void mo24102a(MediaChunk lVar, long j, long j2, ChunkHolder eVar);

    /* renamed from: a */
    boolean mo24103a(Chunk cVar, boolean z, Exception exc);
}

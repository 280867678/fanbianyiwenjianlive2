package com.google.android.exoplayer2.source.p169a;

import com.google.android.exoplayer2.SeekParameters;
import java.io.IOException;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.source.a.g */
/* loaded from: classes.dex */
public interface ChunkSource {
    /* renamed from: a */
    int mo21521a(long j, List<? extends MediaChunk> list);

    /* renamed from: a */
    long mo21522a(long j, SeekParameters aaVar);

    /* renamed from: a */
    void mo21524a() throws IOException;

    /* renamed from: a */
    void mo21519a(Chunk cVar);

    /* renamed from: a */
    void mo21517a(MediaChunk lVar, long j, long j2, ChunkHolder eVar);

    /* renamed from: a */
    boolean mo21518a(Chunk cVar, boolean z, Exception exc);
}

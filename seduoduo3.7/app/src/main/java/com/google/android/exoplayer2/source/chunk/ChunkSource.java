package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.SeekParameters;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public interface ChunkSource {
    /* renamed from: a */
    int mo27044a(long j, List<? extends MediaChunk> list);

    /* renamed from: a */
    long mo27046a(long j, SeekParameters seekParameters);

    /* renamed from: a */
    void mo27049a() throws IOException;

    /* renamed from: a */
    void mo27047a(long j, long j2, List<? extends MediaChunk> list, ChunkHolder chunkHolder);

    /* renamed from: a */
    void mo27042a(Chunk chunk);

    /* renamed from: a */
    boolean mo27045a(long j, Chunk chunk, List<? extends MediaChunk> list);

    /* renamed from: a */
    boolean mo27041a(Chunk chunk, boolean z, Exception exc, long j);

    void release();
}

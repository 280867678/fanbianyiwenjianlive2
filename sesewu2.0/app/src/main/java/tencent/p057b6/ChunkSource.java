package tencent.p057b6;

import java.util.List;
import tencent.p679v4.SeekParameters;

/* renamed from: tencent.b6.j */
/* loaded from: classes.dex */
public interface ChunkSource {
    /* renamed from: a */
    void mo8145a();

    /* renamed from: c */
    long mo8144c(long j, SeekParameters w1Var);

    /* renamed from: e */
    boolean mo8143e(long j, Chunk fVar, List<? extends MediaChunk> list);

    /* renamed from: f */
    int mo8142f(long j, List<? extends MediaChunk> list);

    /* renamed from: g */
    void mo8141g(Chunk fVar);

    /* renamed from: i */
    void mo8140i(long j, long j2, List<? extends MediaChunk> list, ChunkHolder hVar);

    /* renamed from: j */
    boolean mo8139j(Chunk fVar, boolean z, Exception exc, long j);

    void release();
}

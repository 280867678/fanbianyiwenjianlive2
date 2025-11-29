package p067e.p170j.p171a.p172a.p196r0.p198i0;

import java.io.IOException;
import java.util.List;
import p067e.p170j.p171a.p172a.SeekParameters;

/* renamed from: e.j.a.a.r0.i0.h */
/* loaded from: classes.dex */
public interface ChunkSource {
    /* renamed from: a */
    int mo7151a(long j, List<? extends MediaChunk> list);

    /* renamed from: a */
    long mo7152a(long j, SeekParameters e0Var);

    /* renamed from: a */
    void mo7155a() throws IOException;

    /* renamed from: a */
    void mo7153a(long j, long j2, List<? extends MediaChunk> list, ChunkHolder fVar);

    /* renamed from: a */
    void mo7149a(Chunk dVar);

    /* renamed from: a */
    boolean mo7148a(Chunk dVar, boolean z, Exception exc, long j);
}

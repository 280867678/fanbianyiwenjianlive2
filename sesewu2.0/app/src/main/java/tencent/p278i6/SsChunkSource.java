package tencent.p278i6;

import tencent.p057b6.ChunkSource;
import tencent.p309j6.SsManifest;
import tencent.p650u6.ExoTrackSelection;
import tencent.p712w6.LoaderErrorThrower;
import tencent.p712w6.TransferListener;

/* renamed from: tencent.i6.c */
/* loaded from: classes.dex */
public interface SsChunkSource extends ChunkSource {

    /* compiled from: SsChunkSource.java */
    /* renamed from: tencent.i6.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC2381a {
        /* renamed from: a */
        SsChunkSource mo8134a(LoaderErrorThrower yVar, SsManifest aVar, int i, ExoTrackSelection gVar, TransferListener d0Var);
    }

    /* renamed from: b */
    void mo8136b(ExoTrackSelection gVar);

    /* renamed from: h */
    void mo8135h(SsManifest aVar);
}

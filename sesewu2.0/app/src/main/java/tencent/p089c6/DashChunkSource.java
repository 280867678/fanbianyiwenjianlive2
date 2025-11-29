package tencent.p089c6;

import java.util.List;
import tencent.p057b6.ChunkSource;
import tencent.p089c6.PlayerEmsgHandler;
import tencent.p121d6.DashManifest;
import tencent.p650u6.ExoTrackSelection;
import tencent.p679v4.Format;
import tencent.p712w6.LoaderErrorThrower;
import tencent.p712w6.TransferListener;

/* renamed from: tencent.c6.c */
/* loaded from: classes.dex */
public interface DashChunkSource extends ChunkSource {

    /* compiled from: DashChunkSource.java */
    /* renamed from: tencent.c6.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC1245a {
        /* renamed from: a */
        DashChunkSource mo9514a(LoaderErrorThrower yVar, DashManifest bVar, int i, int[] iArr, ExoTrackSelection gVar, int i2, long j, boolean z, List<Format> list, PlayerEmsgHandler.C1252c cVar, TransferListener d0Var);
    }

    /* renamed from: b */
    void mo9519b(ExoTrackSelection gVar);

    /* renamed from: d */
    void mo9518d(DashManifest bVar, int i);
}

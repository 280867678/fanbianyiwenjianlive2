package tencent.p650u6;

import java.util.List;
import tencent.p057b6.MediaChunk;
import tencent.p057b6.MediaChunkIterator;
import tencent.p804z5.TrackGroup;

/* renamed from: tencent.u6.h */
/* loaded from: classes.dex */
public final class FixedTrackSelection extends BaseTrackSelection {
    public FixedTrackSelection(TrackGroup q0Var, int i, int i2) {
        super(q0Var, new int[]{i}, i2);
    }

    @Override // tencent.p650u6.ExoTrackSelection
    /* renamed from: j */
    public void mo3094j(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] oVarArr) {
    }

    @Override // tencent.p650u6.ExoTrackSelection
    /* renamed from: n */
    public int mo3093n() {
        return 0;
    }

    @Override // tencent.p650u6.ExoTrackSelection
    /* renamed from: o */
    public int mo3092o() {
        return 0;
    }

    @Override // tencent.p650u6.ExoTrackSelection
    /* renamed from: q */
    public Object mo3091q() {
        return null;
    }
}

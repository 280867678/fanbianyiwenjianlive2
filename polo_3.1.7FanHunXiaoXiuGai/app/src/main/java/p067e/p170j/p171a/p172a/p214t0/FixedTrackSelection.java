package p067e.p170j.p171a.p172a.p214t0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.source.TrackGroup;
import java.util.List;
import p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunk;
import p067e.p170j.p171a.p172a.p196r0.p198i0.MediaChunkIterator;

/* renamed from: e.j.a.a.t0.c */
/* loaded from: classes.dex */
public final class FixedTrackSelection extends BaseTrackSelection {

    /* renamed from: g */
    public final int f16094g;
    @Nullable

    /* renamed from: h */
    public final Object f16095h;

    public FixedTrackSelection(TrackGroup trackGroup, int i) {
        this(trackGroup, i, 0, null);
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.BaseTrackSelection, p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: a */
    public void mo6649a(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mVarArr) {
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: b */
    public int mo6646b() {
        return 0;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    /* renamed from: g */
    public int mo6639g() {
        return this.f16094g;
    }

    @Override // p067e.p170j.p171a.p172a.p214t0.AbstractC4604f
    @Nullable
    /* renamed from: h */
    public Object mo6638h() {
        return this.f16095h;
    }

    public FixedTrackSelection(TrackGroup trackGroup, int i, int i2, @Nullable Object obj) {
        super(trackGroup, i);
        this.f16094g = i2;
        this.f16095h = obj;
    }
}

package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import java.util.List;

/* loaded from: classes.dex */
public interface ExoTrackSelection extends TrackSelection {

    /* loaded from: classes.dex */
    public static final class Definition {

        /* renamed from: a */
        public final TrackGroup f18546a;

        /* renamed from: b */
        public final int[] f18547b;

        /* renamed from: c */
        public final int f18548c;

        public Definition(TrackGroup trackGroup, int... iArr) {
            this(trackGroup, iArr, 0);
        }

        public Definition(TrackGroup trackGroup, int[] iArr, int i) {
            this.f18546a = trackGroup;
            this.f18547b = iArr;
            this.f18548c = i;
        }
    }

    /* loaded from: classes.dex */
    public interface Factory {
        /* renamed from: a */
        ExoTrackSelection[] mo26513a(Definition[] definitionArr, BandwidthMeter bandwidthMeter, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline);
    }

    /* renamed from: a */
    int mo26518a();

    /* renamed from: a */
    int mo26539a(long j, List<? extends MediaChunk> list);

    /* renamed from: a */
    void mo26542a(float f);

    /* renamed from: a */
    void mo26517a(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mediaChunkIteratorArr);

    /* renamed from: a */
    void mo26538a(boolean z);

    /* renamed from: a */
    boolean mo26541a(int i, long j);

    /* renamed from: a */
    boolean mo26540a(long j, Chunk chunk, List<? extends MediaChunk> list);

    @Nullable
    /* renamed from: b */
    Object mo26516b();

    /* renamed from: c */
    void mo26537c();

    /* renamed from: d */
    void mo26536d();

    /* renamed from: f */
    void mo26535f();

    /* renamed from: g */
    int mo26534g();

    /* renamed from: h */
    Format mo26533h();

    /* renamed from: i */
    int mo26515i();

    /* renamed from: j */
    void mo26532j();
}

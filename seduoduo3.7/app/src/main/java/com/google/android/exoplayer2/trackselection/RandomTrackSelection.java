package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.RandomTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionUtil;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import java.util.List;
import java.util.Random;

/* loaded from: classes.dex */
public final class RandomTrackSelection extends BaseTrackSelection {

    /* renamed from: h */
    public final Random f18559h;

    /* renamed from: i */
    public int f18560i;

    /* loaded from: classes.dex */
    public static final class Factory implements ExoTrackSelection.Factory {

        /* renamed from: a */
        public final Random f18561a = new Random();

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection.Factory
        /* renamed from: a */
        public ExoTrackSelection[] mo26513a(ExoTrackSelection.Definition[] definitionArr, BandwidthMeter bandwidthMeter, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
            return TrackSelectionUtil.m26501a(definitionArr, new TrackSelectionUtil.AdaptiveTrackSelectionFactory() { // from class: c.b.a.a.l.d
                @Override // com.google.android.exoplayer2.trackselection.TrackSelectionUtil.AdaptiveTrackSelectionFactory
                /* renamed from: a */
                public final ExoTrackSelection mo26500a(ExoTrackSelection.Definition definition) {
                    return RandomTrackSelection.Factory.this.m26514a(definition);
                }
            });
        }

        /* renamed from: a */
        public /* synthetic */ ExoTrackSelection m26514a(ExoTrackSelection.Definition definition) {
            return new RandomTrackSelection(definition.f18546a, definition.f18547b, definition.f18548c, this.f18561a);
        }
    }

    public RandomTrackSelection(TrackGroup trackGroup, int[] iArr, int i, Random random) {
        super(trackGroup, iArr, i);
        this.f18559h = random;
        this.f18560i = random.nextInt(this.f18440b);
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: a */
    public void mo26517a(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mediaChunkIteratorArr) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i = 0;
        for (int i2 = 0; i2 < this.f18440b; i2++) {
            if (!m26595b(i2, elapsedRealtime)) {
                i++;
            }
        }
        this.f18560i = this.f18559h.nextInt(i);
        if (i != this.f18440b) {
            int i3 = 0;
            for (int i4 = 0; i4 < this.f18440b; i4++) {
                if (!m26595b(i4, elapsedRealtime)) {
                    i3++;
                    if (this.f18560i == i3) {
                        this.f18560i = i4;
                        return;
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    @Nullable
    /* renamed from: b */
    public Object mo26516b() {
        return null;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: i */
    public int mo26515i() {
        return 3;
    }

    @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
    /* renamed from: a */
    public int mo26518a() {
        return this.f18560i;
    }
}

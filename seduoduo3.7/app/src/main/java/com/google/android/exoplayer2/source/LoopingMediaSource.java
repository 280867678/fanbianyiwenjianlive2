package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.AbstractConcatenatedTimeline;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Map;

@Deprecated
/* loaded from: classes.dex */
public final class LoopingMediaSource extends CompositeMediaSource<Void> {

    /* renamed from: j */
    public final MaskingMediaSource f16598j;

    /* renamed from: k */
    public final int f16599k;

    /* renamed from: l */
    public final Map<MediaSource.MediaPeriodId, MediaSource.MediaPeriodId> f16600l;

    /* renamed from: m */
    public final Map<MediaPeriod, MediaSource.MediaPeriodId> f16601m;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class InfinitelyLoopingTimeline extends ForwardingTimeline {
        public InfinitelyLoopingTimeline(Timeline timeline) {
            super(timeline);
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo28205a(int i, int i2, boolean z) {
            int a = this.f16584c.mo28205a(i, i2, z);
            return a == -1 ? mo28211a(z) : a;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo28204b(int i, int i2, boolean z) {
            int b = this.f16584c.mo28204b(i, i2, z);
            return b == -1 ? mo28210b(z) : b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class LoopingTimeline extends AbstractConcatenatedTimeline {

        /* renamed from: f */
        public final Timeline f16602f;

        /* renamed from: g */
        public final int f16603g;

        /* renamed from: h */
        public final int f16604h;

        /* renamed from: i */
        public final int f16605i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoopingTimeline(Timeline timeline, int i) {
            super(false, new ShuffleOrder.UnshuffledShuffleOrder(i));
            boolean z = false;
            this.f16602f = timeline;
            this.f16603g = timeline.mo27798a();
            this.f16604h = timeline.mo27793b();
            this.f16605i = i;
            int i2 = this.f16603g;
            if (i2 > 0) {
                Assertions.m25709b(i <= Integer.MAX_VALUE / i2 ? true : z, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo27798a() {
            return this.f16603g * this.f16605i;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo27793b() {
            return this.f16604h * this.f16605i;
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* renamed from: c */
        public int mo28201c(int i) {
            return i / this.f16604h;
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* renamed from: d */
        public Object mo28200d(int i) {
            return Integer.valueOf(i);
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* renamed from: e */
        public int mo28199e(int i) {
            return i * this.f16603g;
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* renamed from: f */
        public int mo28198f(int i) {
            return i * this.f16604h;
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* renamed from: g */
        public Timeline mo28197g(int i) {
            return this.f16602f;
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* renamed from: b */
        public int mo28203b(int i) {
            return i / this.f16603g;
        }

        @Override // com.google.android.exoplayer2.AbstractConcatenatedTimeline
        /* renamed from: b */
        public int mo28202b(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            return ((Integer) obj).intValue();
        }
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* renamed from: c */
    public boolean mo28169c() {
        return false;
    }

    @Override // com.google.android.exoplayer2.source.BaseMediaSource, com.google.android.exoplayer2.source.MediaSource
    @Nullable
    /* renamed from: d */
    public Timeline mo28167d() {
        if (this.f16599k != Integer.MAX_VALUE) {
            return new LoopingTimeline(this.f16598j.m28182i(), this.f16599k);
        }
        return new InfinitelyLoopingTimeline(this.f16598j.m28182i());
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f16598j.mo12168a();
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        super.mo12162a(transferListener);
        m28256a((LoopingMediaSource) null, this.f16598j);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        if (this.f16599k == Integer.MAX_VALUE) {
            return this.f16598j.mo12165a(mediaPeriodId, allocator, j);
        }
        MediaSource.MediaPeriodId a = mediaPeriodId.mo28166a(AbstractConcatenatedTimeline.m30817c(mediaPeriodId.f16640a));
        this.f16600l.put(a, mediaPeriodId);
        MaskingMediaPeriod a2 = this.f16598j.mo12165a(a, allocator, j);
        this.f16601m.put(a2, a);
        return a2;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo12166a(MediaPeriod mediaPeriod) {
        this.f16598j.mo12166a(mediaPeriod);
        MediaSource.MediaPeriodId remove = this.f16601m.remove(mediaPeriod);
        if (remove != null) {
            this.f16600l.remove(remove);
        }
    }

    /* renamed from: a */
    public void mo27934b(Void r1, MediaSource mediaSource, Timeline timeline) {
        Timeline timeline2;
        int i = this.f16599k;
        if (i != Integer.MAX_VALUE) {
            timeline2 = new LoopingTimeline(timeline, i);
        } else {
            timeline2 = new InfinitelyLoopingTimeline(timeline);
        }
        m28272a(timeline2);
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public MediaSource.MediaPeriodId mo27937a(Void r2, MediaSource.MediaPeriodId mediaPeriodId) {
        return this.f16599k != Integer.MAX_VALUE ? this.f16600l.get(mediaPeriodId) : mediaPeriodId;
    }
}

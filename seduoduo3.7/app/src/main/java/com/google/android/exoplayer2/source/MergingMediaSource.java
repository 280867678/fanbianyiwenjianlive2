package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.Multimap;
import com.google.common.collect.MultimapBuilder;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class MergingMediaSource extends CompositeMediaSource<Integer> {

    /* renamed from: j */
    public static final MediaItem f16664j = new MediaItem.Builder().m30443b("MergingMediaSource").m30457a();

    /* renamed from: k */
    public final boolean f16665k;

    /* renamed from: l */
    public final boolean f16666l;

    /* renamed from: m */
    public final MediaSource[] f16667m;

    /* renamed from: n */
    public final Timeline[] f16668n;

    /* renamed from: o */
    public final ArrayList<MediaSource> f16669o;

    /* renamed from: p */
    public final CompositeSequenceableLoaderFactory f16670p;

    /* renamed from: q */
    public final Map<Object, Long> f16671q;

    /* renamed from: r */
    public final Multimap<Object, ClippingMediaPeriod> f16672r;

    /* renamed from: s */
    public int f16673s;

    /* renamed from: t */
    public long[][] f16674t;
    @Nullable

    /* renamed from: u */
    public IllegalMergeException f16675u;

    /* loaded from: classes.dex */
    public static final class IllegalMergeException extends IOException {

        /* renamed from: a */
        public final int f16678a;

        @Documented
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface Reason {
        }

        public IllegalMergeException(int i) {
            this.f16678a = i;
        }
    }

    public MergingMediaSource(MediaSource... mediaSourceArr) {
        this(false, mediaSourceArr);
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
        super.mo12158h();
        Arrays.fill(this.f16668n, (Object) null);
        this.f16673s = -1;
        this.f16675u = null;
        this.f16669o.clear();
        Collections.addAll(this.f16669o, this.f16667m);
    }

    /* renamed from: i */
    public final void m28130i() {
        Timeline.Period period = new Timeline.Period();
        for (int i = 0; i < this.f16673s; i++) {
            long j = -this.f16668n[0].m30088a(i, period).m30064f();
            int i2 = 1;
            while (true) {
                Timeline[] timelineArr = this.f16668n;
                if (i2 < timelineArr.length) {
                    this.f16674t[i][i2] = j - (-timelineArr[i2].m30088a(i, period).m30064f());
                    i2++;
                }
            }
        }
    }

    /* renamed from: j */
    public final void m28129j() {
        Timeline[] timelineArr;
        Timeline.Period period = new Timeline.Period();
        for (int i = 0; i < this.f16673s; i++) {
            long j = Long.MIN_VALUE;
            int i2 = 0;
            while (true) {
                timelineArr = this.f16668n;
                if (i2 >= timelineArr.length) {
                    break;
                }
                long d = timelineArr[i2].m30088a(i, period).m30067d();
                if (d != -9223372036854775807L) {
                    long j2 = d + this.f16674t[i][i2];
                    if (j == Long.MIN_VALUE || j2 < j) {
                        j = j2;
                    }
                }
                i2++;
            }
            Object a = timelineArr[0].mo27797a(i);
            this.f16671q.put(a, Long.valueOf(j));
            for (ClippingMediaPeriod clippingMediaPeriod : this.f16672r.get(a)) {
                clippingMediaPeriod.m28266a(0L, j);
            }
        }
    }

    public MergingMediaSource(boolean z, MediaSource... mediaSourceArr) {
        this(z, false, mediaSourceArr);
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        MediaSource[] mediaSourceArr = this.f16667m;
        return mediaSourceArr.length > 0 ? mediaSourceArr[0].mo12168a() : f16664j;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo12161b() throws IOException {
        IllegalMergeException illegalMergeException = this.f16675u;
        if (illegalMergeException == null) {
            super.mo12161b();
            return;
        }
        throw illegalMergeException;
    }

    public MergingMediaSource(boolean z, boolean z2, MediaSource... mediaSourceArr) {
        this(z, z2, new DefaultCompositeSequenceableLoaderFactory(), mediaSourceArr);
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        super.mo12162a(transferListener);
        for (int i = 0; i < this.f16667m.length; i++) {
            m28256a((MergingMediaSource) Integer.valueOf(i), this.f16667m[i]);
        }
    }

    public MergingMediaSource(boolean z, boolean z2, CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory, MediaSource... mediaSourceArr) {
        this.f16665k = z;
        this.f16666l = z2;
        this.f16667m = mediaSourceArr;
        this.f16670p = compositeSequenceableLoaderFactory;
        this.f16669o = new ArrayList<>(Arrays.asList(mediaSourceArr));
        this.f16673s = -1;
        this.f16668n = new Timeline[mediaSourceArr.length];
        this.f16674t = new long[0];
        this.f16671q = new HashMap();
        this.f16672r = MultimapBuilder.m17957a().m17952a().mo17947c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ClippedTimeline extends ForwardingTimeline {

        /* renamed from: d */
        public final long[] f16676d;

        /* renamed from: e */
        public final long[] f16677e;

        public ClippedTimeline(Timeline timeline, Map<Object, Long> map) {
            super(timeline);
            int b = timeline.mo27793b();
            this.f16677e = new long[timeline.mo27793b()];
            Timeline.Window window = new Timeline.Window();
            for (int i = 0; i < b; i++) {
                this.f16677e[i] = timeline.m30086a(i, window).f14355r;
            }
            int a = timeline.mo27798a();
            this.f16676d = new long[a];
            Timeline.Period period = new Timeline.Period();
            for (int i2 = 0; i2 < a; i2++) {
                timeline.mo27152a(i2, period, true);
                Long l = map.get(period.f14328c);
                Assertions.m25717a(l);
                long longValue = l.longValue();
                this.f16676d[i2] = longValue == Long.MIN_VALUE ? period.f14330e : longValue;
                long j = period.f14330e;
                if (j != -9223372036854775807L) {
                    long[] jArr = this.f16677e;
                    int i3 = period.f14329d;
                    jArr[i3] = jArr[i3] - (j - this.f16676d[i2]);
                }
            }
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.Window mo27151a(int i, Timeline.Window window, long j) {
            long j2;
            super.mo27151a(i, window, j);
            window.f14355r = this.f16677e[i];
            long j3 = window.f14355r;
            if (j3 != -9223372036854775807L) {
                long j4 = window.f14354q;
                if (j4 != -9223372036854775807L) {
                    j2 = Math.min(j4, j3);
                    window.f14354q = j2;
                    return window;
                }
            }
            j2 = window.f14354q;
            window.f14354q = j2;
            return window;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.Period mo27152a(int i, Timeline.Period period, boolean z) {
            super.mo27152a(i, period, z);
            period.f14330e = this.f16676d[i];
            return period;
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MediaPeriod[] mediaPeriodArr = new MediaPeriod[this.f16667m.length];
        int a = this.f16668n[0].mo27794a(mediaPeriodId.f16640a);
        for (int i = 0; i < mediaPeriodArr.length; i++) {
            mediaPeriodArr[i] = this.f16667m[i].mo12165a(mediaPeriodId.mo28166a(this.f16668n[i].mo27797a(a)), allocator, j - this.f16674t[a][i]);
        }
        MergingMediaPeriod mergingMediaPeriod = new MergingMediaPeriod(this.f16670p, this.f16674t[a], mediaPeriodArr);
        if (!this.f16666l) {
            return mergingMediaPeriod;
        }
        Long l = this.f16671q.get(mediaPeriodId.f16640a);
        Assertions.m25717a(l);
        ClippingMediaPeriod clippingMediaPeriod = new ClippingMediaPeriod(mergingMediaPeriod, true, 0L, l.longValue());
        this.f16672r.put(mediaPeriodId.f16640a, clippingMediaPeriod);
        return clippingMediaPeriod;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo12166a(MediaPeriod mediaPeriod) {
        if (this.f16666l) {
            ClippingMediaPeriod clippingMediaPeriod = (ClippingMediaPeriod) mediaPeriod;
            Iterator<Map.Entry<Object, ClippingMediaPeriod>> it = this.f16672r.entries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Object, ClippingMediaPeriod> next = it.next();
                if (next.getValue().equals(clippingMediaPeriod)) {
                    this.f16672r.remove(next.getKey(), next.getValue());
                    break;
                }
            }
            mediaPeriod = clippingMediaPeriod.f16507a;
        }
        MergingMediaPeriod mergingMediaPeriod = (MergingMediaPeriod) mediaPeriod;
        int i = 0;
        while (true) {
            MediaSource[] mediaSourceArr = this.f16667m;
            if (i < mediaSourceArr.length) {
                mediaSourceArr[i].mo12166a(mergingMediaPeriod.m28138a(i));
                i++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public void mo27934b(Integer num, MediaSource mediaSource, Timeline timeline) {
        if (this.f16675u == null) {
            if (this.f16673s == -1) {
                this.f16673s = timeline.mo27798a();
            } else if (timeline.mo27798a() != this.f16673s) {
                this.f16675u = new IllegalMergeException(0);
                return;
            }
            if (this.f16674t.length == 0) {
                this.f16674t = (long[][]) Array.newInstance(long.class, this.f16673s, this.f16668n.length);
            }
            this.f16669o.remove(mediaSource);
            this.f16668n[num.intValue()] = timeline;
            if (this.f16669o.isEmpty()) {
                if (this.f16665k) {
                    m28130i();
                }
                ClippedTimeline clippedTimeline = this.f16668n[0];
                if (this.f16666l) {
                    m28129j();
                    clippedTimeline = new ClippedTimeline(clippedTimeline, this.f16671q);
                }
                m28272a(clippedTimeline);
            }
        }
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public MediaSource.MediaPeriodId mo27937a(Integer num, MediaSource.MediaPeriodId mediaPeriodId) {
        if (num.intValue() == 0) {
            return mediaPeriodId;
        }
        return null;
    }
}

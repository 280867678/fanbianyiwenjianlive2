package com.google.android.exoplayer2;

import android.os.Handler;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.MediaPeriodQueue;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableList;

/* loaded from: classes.dex */
public final class MediaPeriodQueue {

    /* renamed from: a */
    public final Timeline.Period f14117a = new Timeline.Period();

    /* renamed from: b */
    public final Timeline.Window f14118b = new Timeline.Window();
    @Nullable

    /* renamed from: c */
    public final AnalyticsCollector f14119c;

    /* renamed from: d */
    public final Handler f14120d;

    /* renamed from: e */
    public long f14121e;

    /* renamed from: f */
    public int f14122f;

    /* renamed from: g */
    public boolean f14123g;
    @Nullable

    /* renamed from: h */
    public MediaPeriodHolder f14124h;
    @Nullable

    /* renamed from: i */
    public MediaPeriodHolder f14125i;
    @Nullable

    /* renamed from: j */
    public MediaPeriodHolder f14126j;

    /* renamed from: k */
    public int f14127k;
    @Nullable

    /* renamed from: l */
    public Object f14128l;

    /* renamed from: m */
    public long f14129m;

    public MediaPeriodQueue(@Nullable AnalyticsCollector analyticsCollector, Handler handler) {
        this.f14119c = analyticsCollector;
        this.f14120d = handler;
    }

    /* renamed from: a */
    public final boolean m30375a(long j, long j2) {
        return j == -9223372036854775807L || j == j2;
    }

    /* renamed from: a */
    public boolean m30369a(Timeline timeline, int i) {
        this.f14122f = i;
        return m30370a(timeline);
    }

    /* renamed from: b */
    public MediaPeriodHolder m30352b() {
        MediaPeriodHolder mediaPeriodHolder = this.f14125i;
        Assertions.m25710b((mediaPeriodHolder == null || mediaPeriodHolder.m30390d() == null) ? false : true);
        this.f14125i = this.f14125i.m30390d();
        m30347g();
        return this.f14125i;
    }

    /* renamed from: c */
    public void m30351c() {
        if (this.f14127k != 0) {
            MediaPeriodHolder mediaPeriodHolder = this.f14124h;
            Assertions.m25712b(mediaPeriodHolder);
            MediaPeriodHolder mediaPeriodHolder2 = mediaPeriodHolder;
            this.f14128l = mediaPeriodHolder2.f14095b;
            this.f14129m = mediaPeriodHolder2.f14099f.f14109a.f16643d;
            while (mediaPeriodHolder2 != null) {
                mediaPeriodHolder2.m30380l();
                mediaPeriodHolder2 = mediaPeriodHolder2.m30390d();
            }
            this.f14124h = null;
            this.f14126j = null;
            this.f14125i = null;
            this.f14127k = 0;
            m30347g();
        }
    }

    @Nullable
    /* renamed from: d */
    public MediaPeriodHolder m30350d() {
        return this.f14126j;
    }

    @Nullable
    /* renamed from: e */
    public MediaPeriodHolder m30349e() {
        return this.f14124h;
    }

    @Nullable
    /* renamed from: f */
    public MediaPeriodHolder m30348f() {
        return this.f14125i;
    }

    /* renamed from: g */
    public final void m30347g() {
        if (this.f14119c != null) {
            final ImmutableList.Builder n = ImmutableList.m18413n();
            for (MediaPeriodHolder mediaPeriodHolder = this.f14124h; mediaPeriodHolder != null; mediaPeriodHolder = mediaPeriodHolder.m30390d()) {
                n.mo18319a((ImmutableList.Builder) mediaPeriodHolder.f14099f.f14109a);
            }
            MediaPeriodHolder mediaPeriodHolder2 = this.f14125i;
            final MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodHolder2 == null ? null : mediaPeriodHolder2.f14099f.f14109a;
            this.f14120d.post(new Runnable() { // from class: c.b.a.a.H
                @Override // java.lang.Runnable
                public final void run() {
                    MediaPeriodQueue.this.m30354a(n, mediaPeriodId);
                }
            });
        }
    }

    /* renamed from: h */
    public boolean m30346h() {
        MediaPeriodHolder mediaPeriodHolder = this.f14126j;
        return mediaPeriodHolder == null || (!mediaPeriodHolder.f14099f.f14116h && mediaPeriodHolder.m30382j() && this.f14126j.f14099f.f14113e != -9223372036854775807L && this.f14127k < 100);
    }

    /* renamed from: a */
    public boolean m30357a(Timeline timeline, boolean z) {
        this.f14123g = z;
        return m30370a(timeline);
    }

    /* renamed from: a */
    public boolean m30356a(MediaPeriod mediaPeriod) {
        MediaPeriodHolder mediaPeriodHolder = this.f14126j;
        return mediaPeriodHolder != null && mediaPeriodHolder.f14094a == mediaPeriod;
    }

    /* renamed from: a */
    public void m30376a(long j) {
        MediaPeriodHolder mediaPeriodHolder = this.f14126j;
        if (mediaPeriodHolder != null) {
            mediaPeriodHolder.m30394b(j);
        }
    }

    @Nullable
    /* renamed from: a */
    public MediaPeriodInfo m30374a(long j, PlaybackInfo playbackInfo) {
        MediaPeriodHolder mediaPeriodHolder = this.f14126j;
        if (mediaPeriodHolder == null) {
            return m30371a(playbackInfo);
        }
        return m30367a(playbackInfo.f14170b, mediaPeriodHolder, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
        if (r1 != (-9223372036854775807L)) goto L10;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.exoplayer2.MediaPeriodHolder m30353a(com.google.android.exoplayer2.RendererCapabilities[] r12, com.google.android.exoplayer2.trackselection.TrackSelector r13, com.google.android.exoplayer2.upstream.Allocator r14, com.google.android.exoplayer2.MediaSourceList r15, com.google.android.exoplayer2.MediaPeriodInfo r16, com.google.android.exoplayer2.trackselection.TrackSelectorResult r17) {
        /*
            r11 = this;
            r0 = r11
            r8 = r16
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r0.f14126j
            if (r1 != 0) goto L1e
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r1 = r8.f14109a
            boolean r1 = r1.m28177a()
            if (r1 == 0) goto L1b
            long r1 = r8.f14111c
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L1b
            goto L2c
        L1b:
            r1 = 0
            goto L2c
        L1e:
            long r1 = r1.m30386f()
            com.google.android.exoplayer2.MediaPeriodHolder r3 = r0.f14126j
            com.google.android.exoplayer2.MediaPeriodInfo r3 = r3.f14099f
            long r3 = r3.f14113e
            long r1 = r1 + r3
            long r3 = r8.f14110b
            long r1 = r1 - r3
        L2c:
            r3 = r1
            com.google.android.exoplayer2.MediaPeriodHolder r10 = new com.google.android.exoplayer2.MediaPeriodHolder
            r1 = r10
            r2 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r8 = r16
            r9 = r17
            r1.<init>(r2, r3, r5, r6, r7, r8, r9)
            com.google.android.exoplayer2.MediaPeriodHolder r1 = r0.f14126j
            if (r1 == 0) goto L43
            r1.m30401a(r10)
            goto L47
        L43:
            r0.f14124h = r10
            r0.f14125i = r10
        L47:
            r1 = 0
            r0.f14128l = r1
            r0.f14126j = r10
            int r1 = r0.f14127k
            int r1 = r1 + 1
            r0.f14127k = r1
            r11.m30347g()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.MediaPeriodQueue.m30353a(com.google.android.exoplayer2.RendererCapabilities[], com.google.android.exoplayer2.trackselection.TrackSelector, com.google.android.exoplayer2.upstream.Allocator, com.google.android.exoplayer2.MediaSourceList, com.google.android.exoplayer2.MediaPeriodInfo, com.google.android.exoplayer2.trackselection.TrackSelectorResult):com.google.android.exoplayer2.MediaPeriodHolder");
    }

    @Nullable
    /* renamed from: a */
    public MediaPeriodHolder m30377a() {
        MediaPeriodHolder mediaPeriodHolder = this.f14124h;
        if (mediaPeriodHolder == null) {
            return null;
        }
        if (mediaPeriodHolder == this.f14125i) {
            this.f14125i = mediaPeriodHolder.m30390d();
        }
        this.f14124h.m30380l();
        this.f14127k--;
        if (this.f14127k == 0) {
            this.f14126j = null;
            MediaPeriodHolder mediaPeriodHolder2 = this.f14124h;
            this.f14128l = mediaPeriodHolder2.f14095b;
            this.f14129m = mediaPeriodHolder2.f14099f.f14109a.f16643d;
        }
        this.f14124h = this.f14124h.m30390d();
        m30347g();
        return this.f14124h;
    }

    /* renamed from: a */
    public boolean m30373a(MediaPeriodHolder mediaPeriodHolder) {
        boolean z = false;
        Assertions.m25710b(mediaPeriodHolder != null);
        if (mediaPeriodHolder.equals(this.f14126j)) {
            return false;
        }
        this.f14126j = mediaPeriodHolder;
        while (mediaPeriodHolder.m30390d() != null) {
            mediaPeriodHolder = mediaPeriodHolder.m30390d();
            if (mediaPeriodHolder == this.f14125i) {
                this.f14125i = this.f14124h;
                z = true;
            }
            mediaPeriodHolder.m30380l();
            this.f14127k--;
        }
        this.f14126j.m30401a((MediaPeriodHolder) null);
        m30347g();
        return z;
    }

    /* renamed from: a */
    public boolean m30368a(Timeline timeline, long j, long j2) {
        MediaPeriodInfo mediaPeriodInfo;
        MediaPeriodHolder mediaPeriodHolder = this.f14124h;
        MediaPeriodHolder mediaPeriodHolder2 = null;
        while (true) {
            MediaPeriodHolder mediaPeriodHolder3 = mediaPeriodHolder2;
            mediaPeriodHolder2 = mediaPeriodHolder;
            if (mediaPeriodHolder2 == null) {
                return true;
            }
            MediaPeriodInfo mediaPeriodInfo2 = mediaPeriodHolder2.f14099f;
            if (mediaPeriodHolder3 == null) {
                mediaPeriodInfo = m30366a(timeline, mediaPeriodInfo2);
            } else {
                MediaPeriodInfo a = m30367a(timeline, mediaPeriodHolder3, j);
                if (a == null) {
                    return !m30373a(mediaPeriodHolder3);
                }
                if (!m30372a(mediaPeriodInfo2, a)) {
                    return !m30373a(mediaPeriodHolder3);
                }
                mediaPeriodInfo = a;
            }
            mediaPeriodHolder2.f14099f = mediaPeriodInfo.m30379a(mediaPeriodInfo2.f14111c);
            if (!m30375a(mediaPeriodInfo2.f14113e, mediaPeriodInfo.f14113e)) {
                long j3 = mediaPeriodInfo.f14113e;
                return !m30373a(mediaPeriodHolder2) && !(mediaPeriodHolder2 == this.f14125i && ((j2 > Long.MIN_VALUE ? 1 : (j2 == Long.MIN_VALUE ? 0 : -1)) == 0 || (j2 > ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : mediaPeriodHolder2.m30387e(j3)) ? 1 : (j2 == ((j3 > (-9223372036854775807L) ? 1 : (j3 == (-9223372036854775807L) ? 0 : -1)) == 0 ? Long.MAX_VALUE : mediaPeriodHolder2.m30387e(j3)) ? 0 : -1)) >= 0));
            }
            mediaPeriodHolder = mediaPeriodHolder2.m30390d();
        }
    }

    /* renamed from: a */
    public MediaPeriodInfo m30366a(Timeline timeline, MediaPeriodInfo mediaPeriodInfo) {
        long j;
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f14109a;
        boolean a = m30355a(mediaPeriodId);
        boolean a2 = m30365a(timeline, mediaPeriodId);
        boolean a3 = m30363a(timeline, mediaPeriodId, a);
        timeline.mo30083a(mediaPeriodInfo.f14109a.f16640a, this.f14117a);
        if (mediaPeriodId.m28177a()) {
            j = this.f14117a.m30078a(mediaPeriodId.f16641b, mediaPeriodId.f16642c);
        } else {
            j = mediaPeriodInfo.f14112d;
            if (j == -9223372036854775807L || j == Long.MIN_VALUE) {
                j = this.f14117a.m30067d();
            }
        }
        return new MediaPeriodInfo(mediaPeriodId, mediaPeriodInfo.f14110b, mediaPeriodInfo.f14111c, mediaPeriodInfo.f14112d, j, a, a2, a3);
    }

    /* renamed from: a */
    public MediaSource.MediaPeriodId m30360a(Timeline timeline, Object obj, long j) {
        return m30358a(timeline, obj, j, m30362a(timeline, obj), this.f14117a);
    }

    /* renamed from: a */
    public /* synthetic */ void m30354a(ImmutableList.Builder builder, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f14119c.m30015a(builder.m18411a(), mediaPeriodId);
    }

    /* renamed from: a */
    public static MediaSource.MediaPeriodId m30358a(Timeline timeline, Object obj, long j, long j2, Timeline.Period period) {
        timeline.mo30083a(obj, period);
        int b = period.m30070b(j);
        if (b == -1) {
            return new MediaSource.MediaPeriodId(obj, j2, period.m30077a(j));
        }
        return new MediaSource.MediaPeriodId(obj, b, period.m30068c(b), j2);
    }

    /* renamed from: a */
    public final long m30362a(Timeline timeline, Object obj) {
        int a;
        int i = timeline.mo30083a(obj, this.f14117a).f14329d;
        Object obj2 = this.f14128l;
        if (!(obj2 == null || (a = timeline.mo27794a(obj2)) == -1 || timeline.m30088a(a, this.f14117a).f14329d != i)) {
            return this.f14129m;
        }
        for (MediaPeriodHolder mediaPeriodHolder = this.f14124h; mediaPeriodHolder != null; mediaPeriodHolder = mediaPeriodHolder.m30390d()) {
            if (mediaPeriodHolder.f14095b.equals(obj)) {
                return mediaPeriodHolder.f14099f.f14109a.f16643d;
            }
        }
        for (MediaPeriodHolder mediaPeriodHolder2 = this.f14124h; mediaPeriodHolder2 != null; mediaPeriodHolder2 = mediaPeriodHolder2.m30390d()) {
            int a2 = timeline.mo27794a(mediaPeriodHolder2.f14095b);
            if (a2 != -1 && timeline.m30088a(a2, this.f14117a).f14329d == i) {
                return mediaPeriodHolder2.f14099f.f14109a.f16643d;
            }
        }
        long j = this.f14121e;
        this.f14121e = 1 + j;
        if (this.f14124h == null) {
            this.f14128l = obj;
            this.f14129m = j;
        }
        return j;
    }

    /* renamed from: a */
    public final boolean m30372a(MediaPeriodInfo mediaPeriodInfo, MediaPeriodInfo mediaPeriodInfo2) {
        return mediaPeriodInfo.f14110b == mediaPeriodInfo2.f14110b && mediaPeriodInfo.f14109a.equals(mediaPeriodInfo2.f14109a);
    }

    /* renamed from: a */
    public final boolean m30370a(Timeline timeline) {
        MediaPeriodHolder mediaPeriodHolder = this.f14124h;
        if (mediaPeriodHolder == null) {
            return true;
        }
        int a = timeline.mo27794a(mediaPeriodHolder.f14095b);
        while (true) {
            a = timeline.m30087a(a, this.f14117a, this.f14118b, this.f14122f, this.f14123g);
            while (mediaPeriodHolder.m30390d() != null && !mediaPeriodHolder.f14099f.f14114f) {
                mediaPeriodHolder = mediaPeriodHolder.m30390d();
            }
            MediaPeriodHolder d = mediaPeriodHolder.m30390d();
            if (a == -1 || d == null || timeline.mo27794a(d.f14095b) != a) {
                break;
            }
            mediaPeriodHolder = d;
        }
        boolean a2 = m30373a(mediaPeriodHolder);
        mediaPeriodHolder.f14099f = m30366a(timeline, mediaPeriodHolder.f14099f);
        return !a2;
    }

    @Nullable
    /* renamed from: a */
    public final MediaPeriodInfo m30371a(PlaybackInfo playbackInfo) {
        return m30364a(playbackInfo.f14170b, playbackInfo.f14171c, playbackInfo.f14172d, playbackInfo.f14188t);
    }

    @Nullable
    /* renamed from: a */
    public final MediaPeriodInfo m30367a(Timeline timeline, MediaPeriodHolder mediaPeriodHolder, long j) {
        long j2;
        MediaPeriodInfo mediaPeriodInfo = mediaPeriodHolder.f14099f;
        long f = (mediaPeriodHolder.m30386f() + mediaPeriodInfo.f14113e) - j;
        if (mediaPeriodInfo.f14114f) {
            long j3 = 0;
            int a = timeline.m30087a(timeline.mo27794a(mediaPeriodInfo.f14109a.f16640a), this.f14117a, this.f14118b, this.f14122f, this.f14123g);
            if (a == -1) {
                return null;
            }
            int i = timeline.mo27152a(a, this.f14117a, true).f14329d;
            Object obj = this.f14117a.f14328c;
            long j4 = mediaPeriodInfo.f14109a.f16643d;
            if (timeline.m30086a(i, this.f14118b).f14356s == a) {
                Pair<Object, Long> a2 = timeline.m30084a(this.f14118b, this.f14117a, i, -9223372036854775807L, Math.max(0L, f));
                if (a2 == null) {
                    return null;
                }
                obj = a2.first;
                j3 = ((Long) a2.second).longValue();
                MediaPeriodHolder d = mediaPeriodHolder.m30390d();
                if (d == null || !d.f14095b.equals(obj)) {
                    j4 = this.f14121e;
                    this.f14121e = 1 + j4;
                } else {
                    j4 = d.f14099f.f14109a.f16643d;
                }
                j2 = -9223372036854775807L;
            } else {
                j2 = 0;
            }
            return m30364a(timeline, m30358a(timeline, obj, j3, j4, this.f14117a), j2, j3);
        }
        MediaSource.MediaPeriodId mediaPeriodId = mediaPeriodInfo.f14109a;
        timeline.mo30083a(mediaPeriodId.f16640a, this.f14117a);
        if (mediaPeriodId.m28177a()) {
            int i2 = mediaPeriodId.f16641b;
            int a3 = this.f14117a.m30079a(i2);
            if (a3 == -1) {
                return null;
            }
            int b = this.f14117a.m30071b(i2, mediaPeriodId.f16642c);
            if (b < a3) {
                return m30361a(timeline, mediaPeriodId.f16640a, i2, b, mediaPeriodInfo.f14111c, mediaPeriodId.f16643d);
            }
            long j5 = mediaPeriodInfo.f14111c;
            if (j5 == -9223372036854775807L) {
                Timeline.Window window = this.f14118b;
                Timeline.Period period = this.f14117a;
                Pair<Object, Long> a4 = timeline.m30084a(window, period, period.f14329d, -9223372036854775807L, Math.max(0L, f));
                if (a4 == null) {
                    return null;
                }
                j5 = ((Long) a4.second).longValue();
            }
            return m30359a(timeline, mediaPeriodId.f16640a, j5, mediaPeriodInfo.f14111c, mediaPeriodId.f16643d);
        }
        int c = this.f14117a.m30068c(mediaPeriodId.f16644e);
        if (c != this.f14117a.m30079a(mediaPeriodId.f16644e)) {
            return m30361a(timeline, mediaPeriodId.f16640a, mediaPeriodId.f16644e, c, mediaPeriodInfo.f14113e, mediaPeriodId.f16643d);
        }
        Object obj2 = mediaPeriodId.f16640a;
        long j6 = mediaPeriodInfo.f14113e;
        return m30359a(timeline, obj2, j6, j6, mediaPeriodId.f16643d);
    }

    @Nullable
    /* renamed from: a */
    public final MediaPeriodInfo m30364a(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j, long j2) {
        timeline.mo30083a(mediaPeriodId.f16640a, this.f14117a);
        return mediaPeriodId.m28177a() ? m30361a(timeline, mediaPeriodId.f16640a, mediaPeriodId.f16641b, mediaPeriodId.f16642c, j, mediaPeriodId.f16643d) : m30359a(timeline, mediaPeriodId.f16640a, j2, j, mediaPeriodId.f16643d);
    }

    /* renamed from: a */
    public final MediaPeriodInfo m30361a(Timeline timeline, Object obj, int i, int i2, long j, long j2) {
        MediaSource.MediaPeriodId mediaPeriodId = new MediaSource.MediaPeriodId(obj, i, i2, j2);
        long a = timeline.mo30083a(mediaPeriodId.f16640a, this.f14117a).m30078a(mediaPeriodId.f16641b, mediaPeriodId.f16642c);
        long b = i2 == this.f14117a.m30068c(i) ? this.f14117a.m30073b() : 0L;
        return new MediaPeriodInfo(mediaPeriodId, (a == -9223372036854775807L || b < a) ? b : Math.max(0L, a - 1), j, -9223372036854775807L, a, false, false, false);
    }

    /* renamed from: a */
    public final MediaPeriodInfo m30359a(Timeline timeline, Object obj, long j, long j2, long j3) {
        long j4 = j;
        timeline.mo30083a(obj, this.f14117a);
        int a = this.f14117a.m30077a(j4);
        MediaSource.MediaPeriodId mediaPeriodId = new MediaSource.MediaPeriodId(obj, j3, a);
        boolean a2 = m30355a(mediaPeriodId);
        boolean a3 = m30365a(timeline, mediaPeriodId);
        boolean a4 = m30363a(timeline, mediaPeriodId, a2);
        long b = a != -1 ? this.f14117a.m30072b(a) : -9223372036854775807L;
        long j5 = (b == -9223372036854775807L || b == Long.MIN_VALUE) ? this.f14117a.f14330e : b;
        if (j5 != -9223372036854775807L && j4 >= j5) {
            j4 = Math.max(0L, j5 - 1);
        }
        return new MediaPeriodInfo(mediaPeriodId, j4, j2, b, j5, a2, a3, a4);
    }

    /* renamed from: a */
    public final boolean m30355a(MediaSource.MediaPeriodId mediaPeriodId) {
        return !mediaPeriodId.m28177a() && mediaPeriodId.f16644e == -1;
    }

    /* renamed from: a */
    public final boolean m30365a(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId) {
        if (!m30355a(mediaPeriodId)) {
            return false;
        }
        return timeline.m30086a(timeline.mo30083a(mediaPeriodId.f16640a, this.f14117a).f14329d, this.f14118b).f14357t == timeline.mo27794a(mediaPeriodId.f16640a);
    }

    /* renamed from: a */
    public final boolean m30363a(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, boolean z) {
        int a = timeline.mo27794a(mediaPeriodId.f16640a);
        return !timeline.m30086a(timeline.m30088a(a, this.f14117a).f14329d, this.f14118b).f14350m && timeline.m30082b(a, this.f14117a, this.f14118b, this.f14122f, this.f14123g) && z;
    }
}

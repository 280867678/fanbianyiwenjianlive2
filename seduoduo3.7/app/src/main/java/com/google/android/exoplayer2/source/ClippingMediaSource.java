package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public final class ClippingMediaSource extends CompositeMediaSource<Void> {

    /* renamed from: j */
    public final MediaSource f16515j;

    /* renamed from: k */
    public final long f16516k;

    /* renamed from: l */
    public final long f16517l;

    /* renamed from: m */
    public final boolean f16518m;

    /* renamed from: n */
    public final boolean f16519n;

    /* renamed from: o */
    public final boolean f16520o;

    /* renamed from: p */
    public final ArrayList<ClippingMediaPeriod> f16521p;

    /* renamed from: q */
    public final Timeline.Window f16522q;
    @Nullable

    /* renamed from: r */
    public ClippingTimeline f16523r;
    @Nullable

    /* renamed from: s */
    public IllegalClippingException f16524s;

    /* renamed from: t */
    public long f16525t;

    /* renamed from: u */
    public long f16526u;

    /* loaded from: classes.dex */
    public static final class IllegalClippingException extends IOException {

        /* renamed from: a */
        public final int f16531a;

        @Documented
        @Retention(RetentionPolicy.SOURCE)
        /* loaded from: classes.dex */
        public @interface Reason {
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public IllegalClippingException(int r4) {
            /*
                r3 = this;
                java.lang.String r0 = m28259a(r4)
                java.lang.String r0 = java.lang.String.valueOf(r0)
                int r1 = r0.length()
                java.lang.String r2 = "Illegal clipping: "
                if (r1 == 0) goto L15
                java.lang.String r0 = r2.concat(r0)
                goto L1a
            L15:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r2)
            L1a:
                r3.<init>(r0)
                r3.f16531a = r4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.ClippingMediaSource.IllegalClippingException.<init>(int):void");
        }

        /* renamed from: a */
        public static String m28259a(int i) {
            return i != 0 ? i != 1 ? i != 2 ? IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN : "start exceeds end" : "not seekable to start" : "invalid period count";
        }
    }

    public ClippingMediaSource(MediaSource mediaSource, long j, long j2, boolean z, boolean z2, boolean z3) {
        Assertions.m25714a(j >= 0);
        Assertions.m25717a(mediaSource);
        this.f16515j = mediaSource;
        this.f16516k = j;
        this.f16517l = j2;
        this.f16518m = z;
        this.f16519n = z2;
        this.f16520o = z3;
        this.f16521p = new ArrayList<>();
        this.f16522q = new Timeline.Window();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f16515j.mo12168a();
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
        super.mo12158h();
        this.f16524s = null;
        this.f16523r = null;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        super.mo12162a(transferListener);
        m28256a((ClippingMediaSource) null, this.f16515j);
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo12161b() throws IOException {
        IllegalClippingException illegalClippingException = this.f16524s;
        if (illegalClippingException == null) {
            super.mo12161b();
            return;
        }
        throw illegalClippingException;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        ClippingMediaPeriod clippingMediaPeriod = new ClippingMediaPeriod(this.f16515j.mo12165a(mediaPeriodId, allocator, j), this.f16518m, this.f16525t, this.f16526u);
        this.f16521p.add(clippingMediaPeriod);
        return clippingMediaPeriod;
    }

    /* renamed from: b */
    public final void m28260b(Timeline timeline) {
        long j;
        timeline.m30086a(0, this.f16522q);
        long e = this.f16522q.m30058e();
        long j2 = Long.MIN_VALUE;
        if (this.f16523r == null || this.f16521p.isEmpty() || this.f16519n) {
            long j3 = this.f16516k;
            long j4 = this.f16517l;
            if (this.f16520o) {
                long c = this.f16522q.m30060c();
                j3 += c;
                j4 += c;
            }
            this.f16525t = e + j3;
            if (this.f16517l != Long.MIN_VALUE) {
                j2 = e + j4;
            }
            this.f16526u = j2;
            int size = this.f16521p.size();
            for (int i = 0; i < size; i++) {
                this.f16521p.get(i).m28266a(this.f16525t, this.f16526u);
            }
            j = j3;
            j2 = j4;
        } else {
            j = this.f16525t - e;
            if (this.f16517l != Long.MIN_VALUE) {
                j2 = this.f16526u - e;
            }
        }
        try {
            this.f16523r = new ClippingTimeline(timeline, j, j2);
            m28272a((Timeline) this.f16523r);
        } catch (IllegalClippingException e2) {
            this.f16524s = e2;
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo12166a(MediaPeriod mediaPeriod) {
        Assertions.m25710b(this.f16521p.remove(mediaPeriod));
        this.f16515j.mo12166a(((ClippingMediaPeriod) mediaPeriod).f16507a);
        if (this.f16521p.isEmpty() && !this.f16519n) {
            ClippingTimeline clippingTimeline = this.f16523r;
            Assertions.m25717a(clippingTimeline);
            m28260b(clippingTimeline.f16584c);
        }
    }

    /* renamed from: a */
    public void mo27934b(Void r1, MediaSource mediaSource, Timeline timeline) {
        if (this.f16524s == null) {
            m28260b(timeline);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ClippingTimeline extends ForwardingTimeline {

        /* renamed from: d */
        public final long f16527d;

        /* renamed from: e */
        public final long f16528e;

        /* renamed from: f */
        public final long f16529f;

        /* renamed from: g */
        public final boolean f16530g;

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0072, code lost:
            if (r11 == r8) goto L36;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public ClippingTimeline(com.google.android.exoplayer2.Timeline r8, long r9, long r11) throws com.google.android.exoplayer2.source.ClippingMediaSource.IllegalClippingException {
            /*
                r7 = this;
                r7.<init>(r8)
                int r0 = r8.mo27798a()
                r1 = 0
                r2 = 1
                if (r0 != r2) goto L78
                com.google.android.exoplayer2.Timeline$Window r0 = new com.google.android.exoplayer2.Timeline$Window
                r0.<init>()
                com.google.android.exoplayer2.Timeline$Window r8 = r8.m30086a(r1, r0)
                r3 = 0
                long r9 = java.lang.Math.max(r3, r9)
                boolean r0 = r8.f14353p
                if (r0 != 0) goto L2d
                int r0 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
                if (r0 == 0) goto L2d
                boolean r0 = r8.f14349l
                if (r0 == 0) goto L27
                goto L2d
            L27:
                com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException r8 = new com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                r8.<init>(r2)
                throw r8
            L2d:
                r5 = -9223372036854775808
                int r0 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
                if (r0 != 0) goto L36
                long r11 = r8.f14355r
                goto L3a
            L36:
                long r11 = java.lang.Math.max(r3, r11)
            L3a:
                long r3 = r8.f14355r
                r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
                int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r0 == 0) goto L56
                int r0 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
                if (r0 <= 0) goto L4a
                r11 = r3
            L4a:
                int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                if (r0 > 0) goto L4f
                goto L56
            L4f:
                com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException r8 = new com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                r9 = 2
                r8.<init>(r9)
                throw r8
            L56:
                r7.f16527d = r9
                r7.f16528e = r11
                int r0 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
                if (r0 != 0) goto L60
                r9 = r5
                goto L62
            L60:
                long r9 = r11 - r9
            L62:
                r7.f16529f = r9
                boolean r9 = r8.f14350m
                if (r9 == 0) goto L75
                if (r0 == 0) goto L74
                long r8 = r8.f14355r
                int r10 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
                if (r10 == 0) goto L75
                int r10 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
                if (r10 != 0) goto L75
            L74:
                r1 = 1
            L75:
                r7.f16530g = r1
                return
            L78:
                com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException r8 = new com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                r8.<init>(r1)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.ClippingMediaSource.ClippingTimeline.<init>(com.google.android.exoplayer2.Timeline, long, long):void");
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.Window mo27151a(int i, Timeline.Window window, long j) {
            this.f16584c.mo27151a(0, window, 0L);
            long j2 = window.f14358u;
            long j3 = this.f16527d;
            window.f14358u = j2 + j3;
            window.f14355r = this.f16529f;
            window.f14350m = this.f16530g;
            long j4 = window.f14354q;
            if (j4 != -9223372036854775807L) {
                window.f14354q = Math.max(j4, j3);
                long j5 = this.f16528e;
                window.f14354q = j5 == -9223372036854775807L ? window.f14354q : Math.min(window.f14354q, j5);
                window.f14354q -= this.f16527d;
            }
            long b = C2980C.m30773b(this.f16527d);
            long j6 = window.f14346i;
            if (j6 != -9223372036854775807L) {
                window.f14346i = j6 + b;
            }
            long j7 = window.f14347j;
            if (j7 != -9223372036854775807L) {
                window.f14347j = j7 + b;
            }
            return window;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.Period mo27152a(int i, Timeline.Period period, boolean z) {
            this.f16584c.mo27152a(0, period, z);
            long f = period.m30064f() - this.f16527d;
            long j = this.f16529f;
            return period.m30075a(period.f14327b, period.f14328c, 0, j == -9223372036854775807L ? -9223372036854775807L : j - f, f);
        }
    }
}

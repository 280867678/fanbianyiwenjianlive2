package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class MaskingMediaSource extends CompositeMediaSource<Void> {

    /* renamed from: j */
    public final MediaSource f16615j;

    /* renamed from: k */
    public final boolean f16616k;

    /* renamed from: l */
    public final Timeline.Window f16617l;

    /* renamed from: m */
    public final Timeline.Period f16618m;

    /* renamed from: n */
    public MaskingTimeline f16619n;
    @Nullable

    /* renamed from: o */
    public MaskingMediaPeriod f16620o;

    /* renamed from: p */
    public boolean f16621p;

    /* renamed from: q */
    public boolean f16622q;

    /* renamed from: r */
    public boolean f16623r;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class MaskingTimeline extends ForwardingTimeline {

        /* renamed from: d */
        public static final Object f16624d = new Object();
        @Nullable

        /* renamed from: e */
        public final Object f16625e;
        @Nullable

        /* renamed from: f */
        public final Object f16626f;

        public MaskingTimeline(Timeline timeline, @Nullable Object obj, @Nullable Object obj2) {
            super(timeline);
            this.f16625e = obj;
            this.f16626f = obj2;
        }

        /* renamed from: a */
        public static MaskingTimeline m28181a(MediaItem mediaItem) {
            return new MaskingTimeline(new PlaceholderTimeline(mediaItem), Timeline.Window.f14338a, f16624d);
        }

        /* renamed from: a */
        public static MaskingTimeline m28179a(Timeline timeline, @Nullable Object obj, @Nullable Object obj2) {
            return new MaskingTimeline(timeline, obj, obj2);
        }

        /* renamed from: a */
        public MaskingTimeline m28180a(Timeline timeline) {
            return new MaskingTimeline(timeline, this.f16625e, this.f16626f);
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.Window mo27151a(int i, Timeline.Window window, long j) {
            this.f16584c.mo27151a(i, window, j);
            if (Util.m25334a(window.f14342e, this.f16625e)) {
                window.f14342e = Timeline.Window.f14338a;
            }
            return window;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.Period mo27152a(int i, Timeline.Period period, boolean z) {
            this.f16584c.mo27152a(i, period, z);
            if (Util.m25334a(period.f14328c, this.f16626f) && z) {
                period.f14328c = f16624d;
            }
            return period;
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo27794a(Object obj) {
            Object obj2;
            Timeline timeline = this.f16584c;
            if (f16624d.equals(obj) && (obj2 = this.f16626f) != null) {
                obj = obj2;
            }
            return timeline.mo27794a(obj);
        }

        @Override // com.google.android.exoplayer2.source.ForwardingTimeline, com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Object mo27797a(int i) {
            Object a = this.f16584c.mo27797a(i);
            return Util.m25334a(a, this.f16626f) ? f16624d : a;
        }
    }

    public MaskingMediaSource(MediaSource mediaSource, boolean z) {
        this.f16615j = mediaSource;
        this.f16616k = z && mediaSource.mo28169c();
        this.f16617l = new Timeline.Window();
        this.f16618m = new Timeline.Period();
        Timeline d = mediaSource.mo28167d();
        if (d != null) {
            this.f16619n = MaskingTimeline.m28179a(d, (Object) null, (Object) null);
            this.f16623r = true;
            return;
        }
        this.f16619n = MaskingTimeline.m28181a(mediaSource.mo12168a());
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.MediaSource
    /* renamed from: b */
    public void mo12161b() {
    }

    /* renamed from: d */
    public final Object m28184d(Object obj) {
        return (this.f16619n.f16626f == null || !this.f16619n.f16626f.equals(obj)) ? obj : MaskingTimeline.f16624d;
    }

    /* renamed from: e */
    public final Object m28183e(Object obj) {
        return (this.f16619n.f16626f == null || !obj.equals(MaskingTimeline.f16624d)) ? obj : this.f16619n.f16626f;
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: h */
    public void mo12158h() {
        this.f16622q = false;
        this.f16621p = false;
        super.mo12158h();
    }

    /* renamed from: i */
    public Timeline m28182i() {
        return this.f16619n;
    }

    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class PlaceholderTimeline extends Timeline {

        /* renamed from: c */
        public final MediaItem f16627c;

        public PlaceholderTimeline(MediaItem mediaItem) {
            this.f16627c = mediaItem;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo27798a() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.Window mo27151a(int i, Timeline.Window window, long j) {
            window.m30062a(Timeline.Window.f14338a, this.f16627c, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            window.f14353p = true;
            return window;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: b */
        public int mo27793b() {
            return 1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Timeline.Period mo27152a(int i, Timeline.Period period, boolean z) {
            Object obj = null;
            Integer num = z ? 0 : null;
            if (z) {
                obj = MaskingTimeline.f16624d;
            }
            period.m30074a(num, obj, 0, -9223372036854775807L, 0L, AdPlaybackState.f16885a, true);
            return period;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public int mo27794a(Object obj) {
            return obj == MaskingTimeline.f16624d ? 0 : -1;
        }

        @Override // com.google.android.exoplayer2.Timeline
        /* renamed from: a */
        public Object mo27797a(int i) {
            return MaskingTimeline.f16624d;
        }
    }

    @Override // com.google.android.exoplayer2.source.CompositeMediaSource, com.google.android.exoplayer2.source.BaseMediaSource
    /* renamed from: a */
    public void mo12162a(@Nullable TransferListener transferListener) {
        super.mo12162a(transferListener);
        if (!this.f16616k) {
            this.f16621p = true;
            m28256a((MaskingMediaSource) null, this.f16615j);
        }
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MediaItem mo12168a() {
        return this.f16615j.mo12168a();
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public MaskingMediaPeriod mo12165a(MediaSource.MediaPeriodId mediaPeriodId, Allocator allocator, long j) {
        MaskingMediaPeriod maskingMediaPeriod = new MaskingMediaPeriod(mediaPeriodId, allocator, j);
        maskingMediaPeriod.m28193a(this.f16615j);
        if (this.f16622q) {
            maskingMediaPeriod.m28194a(mediaPeriodId.mo28166a(m28183e(mediaPeriodId.f16640a)));
        } else {
            this.f16620o = maskingMediaPeriod;
            if (!this.f16621p) {
                this.f16621p = true;
                m28256a((MaskingMediaSource) null, this.f16615j);
            }
        }
        return maskingMediaPeriod;
    }

    @Override // com.google.android.exoplayer2.source.MediaSource
    /* renamed from: a */
    public void mo12166a(MediaPeriod mediaPeriod) {
        ((MaskingMediaPeriod) mediaPeriod).m28188h();
        if (mediaPeriod == this.f16620o) {
            this.f16620o = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo27934b(java.lang.Void r11, com.google.android.exoplayer2.source.MediaSource r12, com.google.android.exoplayer2.Timeline r13) {
        /*
            r10 = this;
            boolean r11 = r10.f16622q
            if (r11 == 0) goto L19
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r11 = r10.f16619n
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r11 = r11.m28180a(r13)
            r10.f16619n = r11
            com.google.android.exoplayer2.source.MaskingMediaPeriod r11 = r10.f16620o
            if (r11 == 0) goto Lae
            long r11 = r11.m28196a()
            r10.m28187a(r11)
            goto Lae
        L19:
            boolean r11 = r13.m30081c()
            if (r11 == 0) goto L36
            boolean r11 = r10.f16623r
            if (r11 == 0) goto L2a
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r11 = r10.f16619n
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r11 = r11.m28180a(r13)
            goto L32
        L2a:
            java.lang.Object r11 = com.google.android.exoplayer2.Timeline.Window.f14338a
            java.lang.Object r12 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.f16624d
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r11 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.m28179a(r13, r11, r12)
        L32:
            r10.f16619n = r11
            goto Lae
        L36:
            com.google.android.exoplayer2.Timeline$Window r11 = r10.f16617l
            r12 = 0
            r13.m30086a(r12, r11)
            com.google.android.exoplayer2.Timeline$Window r11 = r10.f16617l
            long r0 = r11.m30060c()
            com.google.android.exoplayer2.Timeline$Window r11 = r10.f16617l
            java.lang.Object r11 = r11.f14342e
            com.google.android.exoplayer2.source.MaskingMediaPeriod r2 = r10.f16620o
            if (r2 == 0) goto L74
            long r2 = r2.m28192b()
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r4 = r10.f16619n
            com.google.android.exoplayer2.source.MaskingMediaPeriod r5 = r10.f16620o
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r5 = r5.f16606a
            java.lang.Object r5 = r5.f16640a
            com.google.android.exoplayer2.Timeline$Period r6 = r10.f16618m
            r4.mo30083a(r5, r6)
            com.google.android.exoplayer2.Timeline$Period r4 = r10.f16618m
            long r4 = r4.m30064f()
            long r2 = r2 + r4
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r4 = r10.f16619n
            com.google.android.exoplayer2.Timeline$Window r5 = r10.f16617l
            com.google.android.exoplayer2.Timeline$Window r12 = r4.m30086a(r12, r5)
            long r4 = r12.m30060c()
            int r12 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r12 == 0) goto L74
            r8 = r2
            goto L75
        L74:
            r8 = r0
        L75:
            com.google.android.exoplayer2.Timeline$Window r5 = r10.f16617l
            com.google.android.exoplayer2.Timeline$Period r6 = r10.f16618m
            r7 = 0
            r4 = r13
            android.util.Pair r12 = r4.m30085a(r5, r6, r7, r8)
            java.lang.Object r0 = r12.first
            java.lang.Object r12 = r12.second
            java.lang.Long r12 = (java.lang.Long) r12
            long r1 = r12.longValue()
            boolean r12 = r10.f16623r
            if (r12 == 0) goto L94
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r11 = r10.f16619n
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r11 = r11.m28180a(r13)
            goto L98
        L94:
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r11 = com.google.android.exoplayer2.source.MaskingMediaSource.MaskingTimeline.m28179a(r13, r11, r0)
        L98:
            r10.f16619n = r11
            com.google.android.exoplayer2.source.MaskingMediaPeriod r11 = r10.f16620o
            if (r11 == 0) goto Lae
            r10.m28187a(r1)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r11 = r11.f16606a
            java.lang.Object r12 = r11.f16640a
            java.lang.Object r12 = r10.m28183e(r12)
            com.google.android.exoplayer2.source.MediaSource$MediaPeriodId r11 = r11.mo28166a(r12)
            goto Laf
        Lae:
            r11 = 0
        Laf:
            r12 = 1
            r10.f16623r = r12
            r10.f16622q = r12
            com.google.android.exoplayer2.source.MaskingMediaSource$MaskingTimeline r12 = r10.f16619n
            r10.m28272a(r12)
            if (r11 == 0) goto Lc5
            com.google.android.exoplayer2.source.MaskingMediaPeriod r12 = r10.f16620o
            com.google.android.exoplayer2.util.Assertions.m25717a(r12)
            com.google.android.exoplayer2.source.MaskingMediaPeriod r12 = (com.google.android.exoplayer2.source.MaskingMediaPeriod) r12
            r12.m28194a(r11)
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.MaskingMediaSource.mo27934b(java.lang.Void, com.google.android.exoplayer2.source.MediaSource, com.google.android.exoplayer2.Timeline):void");
    }

    @Nullable
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public MediaSource.MediaPeriodId mo27937a(Void r1, MediaSource.MediaPeriodId mediaPeriodId) {
        return mediaPeriodId.mo28166a(m28184d(mediaPeriodId.f16640a));
    }

    /* renamed from: a */
    public final void m28187a(long j) {
        MaskingMediaPeriod maskingMediaPeriod = this.f16620o;
        int a = this.f16619n.mo27794a(maskingMediaPeriod.f16606a.f16640a);
        if (a != -1) {
            long j2 = this.f16619n.m30088a(a, this.f16618m).f14330e;
            if (j2 != -9223372036854775807L && j >= j2) {
                j = Math.max(0L, j2 - 1);
            }
            maskingMediaPeriod.m28189e(j);
        }
    }
}

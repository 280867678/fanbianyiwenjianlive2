package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import android.support.p002v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.SlidingPercentile;

/* renamed from: com.google.android.exoplayer2.upstream.k */
/* loaded from: classes.dex */
public final class DefaultBandwidthMeter implements BandwidthMeter, TransferListener<Object> {

    /* renamed from: a */
    public static final long f20244a = 1000000;

    /* renamed from: b */
    public static final int f20245b = 2000;

    /* renamed from: c */
    private static final int f20246c = 2000;

    /* renamed from: d */
    private static final int f20247d = 524288;
    @Nullable

    /* renamed from: e */
    private final Handler f20248e;
    @Nullable

    /* renamed from: f */
    private final BandwidthMeter.AbstractC2841a f20249f;

    /* renamed from: g */
    private final SlidingPercentile f20250g;

    /* renamed from: h */
    private final Clock f20251h;

    /* renamed from: i */
    private int f20252i;

    /* renamed from: j */
    private long f20253j;

    /* renamed from: k */
    private long f20254k;

    /* renamed from: l */
    private long f20255l;

    /* renamed from: m */
    private long f20256m;

    /* renamed from: n */
    private long f20257n;

    /* compiled from: DefaultBandwidthMeter.java */
    /* renamed from: com.google.android.exoplayer2.upstream.k$a */
    /* loaded from: classes.dex */
    public static final class C2850a {
        @Nullable

        /* renamed from: a */
        private Handler f20262a;
        @Nullable

        /* renamed from: b */
        private BandwidthMeter.AbstractC2841a f20263b;

        /* renamed from: c */
        private long f20264c = 1000000;

        /* renamed from: d */
        private int f20265d = 2000;

        /* renamed from: e */
        private Clock f20266e = Clock.f20376a;

        /* renamed from: a */
        public C2850a m23045a(Handler handler, BandwidthMeter.AbstractC2841a aVar) {
            Assertions.m22987a((handler == null || aVar == null) ? false : true);
            this.f20262a = handler;
            this.f20263b = aVar;
            return this;
        }

        /* renamed from: a */
        public C2850a m23047a(int i) {
            this.f20265d = i;
            return this;
        }

        /* renamed from: a */
        public C2850a m23046a(long j) {
            this.f20264c = j;
            return this;
        }

        /* renamed from: a */
        public C2850a m23044a(Clock cVar) {
            this.f20266e = cVar;
            return this;
        }

        /* renamed from: a */
        public DefaultBandwidthMeter m23048a() {
            return new DefaultBandwidthMeter(this.f20262a, this.f20263b, this.f20264c, this.f20265d, this.f20266e);
        }
    }

    public DefaultBandwidthMeter() {
        this(null, null, 1000000L, 2000, Clock.f20376a);
    }

    @Deprecated
    public DefaultBandwidthMeter(Handler handler, BandwidthMeter.AbstractC2841a aVar) {
        this(handler, aVar, 1000000L, 2000, Clock.f20376a);
    }

    @Deprecated
    public DefaultBandwidthMeter(Handler handler, BandwidthMeter.AbstractC2841a aVar, int i) {
        this(handler, aVar, 1000000L, i, Clock.f20376a);
    }

    private DefaultBandwidthMeter(@Nullable Handler handler, @Nullable BandwidthMeter.AbstractC2841a aVar, long j, int i, Clock cVar) {
        this.f20248e = handler;
        this.f20249f = aVar;
        this.f20250g = new SlidingPercentile(i);
        this.f20251h = cVar;
        this.f20257n = j;
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    /* renamed from: a */
    public synchronized long mo23051a() {
        return this.f20257n;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* renamed from: a */
    public synchronized void mo23011a(Object obj, DataSpec dataSpec) {
        if (this.f20252i == 0) {
            this.f20253j = this.f20251h.mo22722a();
        }
        this.f20252i++;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* renamed from: a */
    public synchronized void mo23012a(Object obj, int i) {
        this.f20254k += i;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* renamed from: a */
    public synchronized void mo23013a(Object obj) {
        Assertions.m22985b(this.f20252i > 0);
        long a = this.f20251h.mo22722a();
        int i = (int) (a - this.f20253j);
        long j = i;
        this.f20255l += j;
        this.f20256m += this.f20254k;
        if (i > 0) {
            this.f20250g.m22732a((int) Math.sqrt(this.f20254k), (float) ((this.f20254k * 8000) / j));
            if (this.f20255l >= AdaptiveTrackSelection.f19676f || this.f20256m >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                this.f20257n = this.f20250g.m22733a(0.5f);
            }
        }
        m23050a(i, this.f20254k, this.f20257n);
        int i2 = this.f20252i - 1;
        this.f20252i = i2;
        if (i2 > 0) {
            this.f20253j = a;
        }
        this.f20254k = 0L;
    }

    /* renamed from: a */
    private void m23050a(final int i, final long j, final long j2) {
        Handler handler = this.f20248e;
        if (handler != null && this.f20249f != null) {
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.upstream.k.1
                @Override // java.lang.Runnable
                public void run() {
                    DefaultBandwidthMeter.this.f20249f.mo23207b(i, j, j2);
                }
            });
        }
    }
}

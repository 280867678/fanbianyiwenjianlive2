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
    public static final long f18218a = 1000000;

    /* renamed from: b */
    public static final int f18219b = 2000;

    /* renamed from: c */
    private static final int f18220c = 2000;

    /* renamed from: d */
    private static final int f18221d = 524288;
    @Nullable

    /* renamed from: e */
    private final Handler f18222e;
    @Nullable

    /* renamed from: f */
    private final BandwidthMeter.AbstractC2479a f18223f;

    /* renamed from: g */
    private final SlidingPercentile f18224g;

    /* renamed from: h */
    private final Clock f18225h;

    /* renamed from: i */
    private int f18226i;

    /* renamed from: j */
    private long f18227j;

    /* renamed from: k */
    private long f18228k;

    /* renamed from: l */
    private long f18229l;

    /* renamed from: m */
    private long f18230m;

    /* renamed from: n */
    private long f18231n;

    /* compiled from: DefaultBandwidthMeter.java */
    /* renamed from: com.google.android.exoplayer2.upstream.k$a */
    /* loaded from: classes.dex */
    public static final class C2488a {
        @Nullable

        /* renamed from: a */
        private Handler f18236a;
        @Nullable

        /* renamed from: b */
        private BandwidthMeter.AbstractC2479a f18237b;

        /* renamed from: c */
        private long f18238c = 1000000;

        /* renamed from: d */
        private int f18239d = 2000;

        /* renamed from: e */
        private Clock f18240e = Clock.f18350a;

        /* renamed from: a */
        public C2488a m20460a(Handler handler, BandwidthMeter.AbstractC2479a aVar) {
            Assertions.m20402a((handler == null || aVar == null) ? false : true);
            this.f18236a = handler;
            this.f18237b = aVar;
            return this;
        }

        /* renamed from: a */
        public C2488a m20462a(int i) {
            this.f18239d = i;
            return this;
        }

        /* renamed from: a */
        public C2488a m20461a(long j) {
            this.f18238c = j;
            return this;
        }

        /* renamed from: a */
        public C2488a m20459a(Clock cVar) {
            this.f18240e = cVar;
            return this;
        }

        /* renamed from: a */
        public DefaultBandwidthMeter m20463a() {
            return new DefaultBandwidthMeter(this.f18236a, this.f18237b, this.f18238c, this.f18239d, this.f18240e);
        }
    }

    public DefaultBandwidthMeter() {
        this(null, null, 1000000L, 2000, Clock.f18350a);
    }

    @Deprecated
    public DefaultBandwidthMeter(Handler handler, BandwidthMeter.AbstractC2479a aVar) {
        this(handler, aVar, 1000000L, 2000, Clock.f18350a);
    }

    @Deprecated
    public DefaultBandwidthMeter(Handler handler, BandwidthMeter.AbstractC2479a aVar, int i) {
        this(handler, aVar, 1000000L, i, Clock.f18350a);
    }

    private DefaultBandwidthMeter(@Nullable Handler handler, @Nullable BandwidthMeter.AbstractC2479a aVar, long j, int i, Clock cVar) {
        this.f18222e = handler;
        this.f18223f = aVar;
        this.f18224g = new SlidingPercentile(i);
        this.f18225h = cVar;
        this.f18231n = j;
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    /* renamed from: a */
    public synchronized long mo20466a() {
        return this.f18231n;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* renamed from: a */
    public synchronized void mo20426a(Object obj, DataSpec dataSpec) {
        if (this.f18226i == 0) {
            this.f18227j = this.f18225h.mo20137a();
        }
        this.f18226i++;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* renamed from: a */
    public synchronized void mo20427a(Object obj, int i) {
        this.f18228k += i;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* renamed from: a */
    public synchronized void mo20428a(Object obj) {
        Assertions.m20400b(this.f18226i > 0);
        long a = this.f18225h.mo20137a();
        int i = (int) (a - this.f18227j);
        long j = i;
        this.f18229l += j;
        this.f18230m += this.f18228k;
        if (i > 0) {
            this.f18224g.m20147a((int) Math.sqrt(this.f18228k), (float) ((this.f18228k * 8000) / j));
            if (this.f18229l >= AdaptiveTrackSelection.f17650f || this.f18230m >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                this.f18231n = this.f18224g.m20148a(0.5f);
            }
        }
        m20465a(i, this.f18228k, this.f18231n);
        int i2 = this.f18226i - 1;
        this.f18226i = i2;
        if (i2 > 0) {
            this.f18227j = a;
        }
        this.f18228k = 0L;
    }

    /* renamed from: a */
    private void m20465a(final int i, final long j, final long j2) {
        Handler handler = this.f18222e;
        if (handler != null && this.f18223f != null) {
            handler.post(new Runnable() { // from class: com.google.android.exoplayer2.upstream.k.1
                @Override // java.lang.Runnable
                public void run() {
                    DefaultBandwidthMeter.this.f18223f.mo20622b(i, j, j2);
                }
            });
        }
    }
}

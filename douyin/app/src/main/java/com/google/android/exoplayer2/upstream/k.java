package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.util.u;

/* compiled from: DefaultBandwidthMeter.java */
/* loaded from: classes.dex */
public final class k implements c, w<Object> {
    public static final long k = 1000000;
    public static final int l = 2000;
    private static final int m = 2000;
    private static final int n = 524288;
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Handler f5573a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final c.a f5574b;

    /* renamed from: c  reason: collision with root package name */
    private final u f5575c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.android.exoplayer2.util.c f5576d;
    private int e;
    private long f;
    private long g;
    private long h;
    private long i;
    private long j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultBandwidthMeter.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        final /* synthetic */ int o0;
        final /* synthetic */ long p0;
        final /* synthetic */ long q0;

        a(int i, long j, long j2) {
            this.o0 = i;
            this.p0 = j;
            this.q0 = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.f5574b.b(this.o0, this.p0, this.q0);
        }
    }

    /* synthetic */ k(Handler handler, c.a aVar, long j, int i, com.google.android.exoplayer2.util.c cVar, a aVar2) {
        this(handler, aVar, j, i, cVar);
    }

    public k() {
        this(null, null, 1000000L, 2000, com.google.android.exoplayer2.util.c.f5641a);
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public synchronized long a() {
        return this.j;
    }

    /* compiled from: DefaultBandwidthMeter.java */
    /* loaded from: classes.dex */
    public static final class b {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private Handler f5577a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private c.a f5578b;

        /* renamed from: c  reason: collision with root package name */
        private long f5579c = 1000000;

        /* renamed from: d  reason: collision with root package name */
        private int f5580d = 2000;
        private com.google.android.exoplayer2.util.c e = com.google.android.exoplayer2.util.c.f5641a;

        public b a(Handler handler, c.a aVar) {
            com.google.android.exoplayer2.util.a.a((handler == null || aVar == null) ? false : true);
            this.f5577a = handler;
            this.f5578b = aVar;
            return this;
        }

        public b a(int i) {
            this.f5580d = i;
            return this;
        }

        public b a(long j) {
            this.f5579c = j;
            return this;
        }

        public b a(com.google.android.exoplayer2.util.c cVar) {
            this.e = cVar;
            return this;
        }

        public k a() {
            return new k(this.f5577a, this.f5578b, this.f5579c, this.f5580d, this.e, null);
        }
    }

    @Deprecated
    public k(Handler handler, c.a aVar) {
        this(handler, aVar, 1000000L, 2000, com.google.android.exoplayer2.util.c.f5641a);
    }

    @Override // com.google.android.exoplayer2.upstream.w
    public synchronized void a(Object obj, DataSpec dataSpec) {
        if (this.e == 0) {
            this.f = this.f5576d.a();
        }
        this.e++;
    }

    @Deprecated
    public k(Handler handler, c.a aVar, int i) {
        this(handler, aVar, 1000000L, i, com.google.android.exoplayer2.util.c.f5641a);
    }

    private k(@Nullable Handler handler, @Nullable c.a aVar, long j, int i, com.google.android.exoplayer2.util.c cVar) {
        this.f5573a = handler;
        this.f5574b = aVar;
        this.f5575c = new u(i);
        this.f5576d = cVar;
        this.j = j;
    }

    @Override // com.google.android.exoplayer2.upstream.w
    public synchronized void a(Object obj, int i) {
        this.g += i;
    }

    @Override // com.google.android.exoplayer2.upstream.w
    public synchronized void a(Object obj) {
        com.google.android.exoplayer2.util.a.b(this.e > 0);
        long a2 = this.f5576d.a();
        int i = (int) (a2 - this.f);
        long j = i;
        this.h += j;
        this.i += this.g;
        if (i > 0) {
            this.f5575c.a((int) Math.sqrt(this.g), (float) ((this.g * 8000) / j));
            if (this.h >= com.google.android.exoplayer2.trackselection.a.x || this.i >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                this.j = this.f5575c.a(0.5f);
            }
        }
        a(i, this.g, this.j);
        int i2 = this.e - 1;
        this.e = i2;
        if (i2 > 0) {
            this.f = a2;
        }
        this.g = 0L;
    }

    private void a(int i, long j, long j2) {
        Handler handler = this.f5573a;
        if (handler != null && this.f5574b != null) {
            handler.post(new a(i, j, j2));
        }
    }
}

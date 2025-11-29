package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import android.support.annotation.Nullable;
import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.util.b;
import com.google.android.exoplayer2.util.t;
import com.tomatolive.library.http.exception.ExceptionEngine;

/* compiled from: DefaultBandwidthMeter.java */
/* loaded from: classes.dex */
public final class i implements c, p<Object> {
    @Nullable
    private final Handler a;
    @Nullable
    private final c.a b;
    private final t c;
    private final b d;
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
        final /* synthetic */ int a;
        final /* synthetic */ long b;
        final /* synthetic */ long c;

        a(int i, long j, long j2) {
            this.a = i;
            this.b = j;
            this.c = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            i.this.b.b(this.a, this.b, this.c);
        }
    }

    public i() {
        this(null, null, 1000000L, ExceptionEngine.SERVER_ERROR, b.a);
    }

    private i(@Nullable Handler handler, @Nullable c.a aVar, long j, int i, b bVar) {
        this.a = handler;
        this.b = aVar;
        this.c = new t(i);
        this.d = bVar;
        this.j = j;
    }

    @Override // com.google.android.exoplayer2.upstream.c
    public synchronized long a() {
        return this.j;
    }

    @Override // com.google.android.exoplayer2.upstream.p
    public synchronized void a(Object obj, g gVar) {
        if (this.e == 0) {
            this.f = this.d.b();
        }
        this.e++;
    }

    @Override // com.google.android.exoplayer2.upstream.p
    public synchronized void a(Object obj, int i) {
        this.g += i;
    }

    @Override // com.google.android.exoplayer2.upstream.p
    public synchronized void a(Object obj) {
        com.google.android.exoplayer2.util.a.b(this.e > 0);
        long b = this.d.b();
        int i = (int) (b - this.f);
        long j = i;
        this.h += j;
        this.i += this.g;
        if (i > 0) {
            this.c.a((int) Math.sqrt(this.g), (float) ((this.g * 8000) / j));
            if (this.h >= 2000 || this.i >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                this.j = this.c.a(0.5f);
            }
        }
        a(i, this.g, this.j);
        int i2 = this.e - 1;
        this.e = i2;
        if (i2 > 0) {
            this.f = b;
        }
        this.g = 0L;
    }

    private void a(int i, long j, long j2) {
        Handler handler = this.a;
        if (handler != null && this.b != null) {
            handler.post(new a(i, j, j2));
        }
    }
}

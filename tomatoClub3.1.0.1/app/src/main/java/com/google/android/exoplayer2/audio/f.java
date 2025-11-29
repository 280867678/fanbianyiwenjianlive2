package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.google.android.exoplayer2.b;
import com.google.android.exoplayer2.util.a0;
import java.lang.reflect.Method;

/* compiled from: AudioTrackPositionTracker.java */
/* loaded from: classes.dex */
final class f {
    private final a a;
    private final long[] b;
    private AudioTrack c;
    private int d;
    private int e;
    private e f;
    private int g;
    private boolean h;
    private long i;
    private long j;
    private long k;
    private Method l;
    private long m;
    private boolean n;
    private boolean o;
    private long p;

    /* renamed from: q  reason: collision with root package name */
    private long f49q;
    private long r;
    private long s;
    private int t;
    private int u;
    private long v;
    private long w;
    private long x;
    private long y;

    /* compiled from: AudioTrackPositionTracker.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(int i, long j);

        void a(long j);

        void a(long j, long j2, long j3, long j4);

        void b(long j, long j2, long j3, long j4);
    }

    public f(a aVar) {
        com.google.android.exoplayer2.util.a.a(aVar);
        this.a = aVar;
        if (a0.a >= 18) {
            try {
                this.l = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.b = new long[10];
    }

    private long f(long j) {
        return (j * 1000000) / this.g;
    }

    private void g(long j) {
        Method method;
        if (this.o && (method = this.l) != null && j - this.p >= 500000) {
            try {
                this.m = (((Integer) method.invoke(this.c, null)).intValue() * 1000) - this.i;
                this.m = Math.max(this.m, 0L);
                if (this.m > 5000000) {
                    this.a.a(this.m);
                    this.m = 0L;
                }
            } catch (Exception unused) {
                this.l = null;
            }
            this.p = j;
        }
    }

    private void h() {
        long g = g();
        if (g != 0) {
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - this.k >= 30000) {
                long[] jArr = this.b;
                int i = this.t;
                jArr[i] = g - nanoTime;
                this.t = (i + 1) % 10;
                int i2 = this.u;
                if (i2 < 10) {
                    this.u = i2 + 1;
                }
                this.k = nanoTime;
                this.j = 0L;
                int i3 = 0;
                while (true) {
                    int i4 = this.u;
                    if (i3 >= i4) {
                        break;
                    }
                    this.j += this.b[i3] / i4;
                    i3++;
                }
            }
            if (!this.h) {
                a(nanoTime, g);
                g(nanoTime);
            }
        }
    }

    private void i() {
        this.j = 0L;
        this.u = 0;
        this.t = 0;
        this.k = 0L;
    }

    public void a(AudioTrack audioTrack, int i, int i2, int i3) {
        this.c = audioTrack;
        this.d = i2;
        this.e = i3;
        this.f = new e(audioTrack);
        this.g = audioTrack.getSampleRate();
        this.h = a(i);
        this.o = a0.e(i);
        this.i = this.o ? f(i3 / i2) : -9223372036854775807L;
        this.f49q = 0L;
        this.r = 0L;
        this.s = 0L;
        this.n = false;
        this.v = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.m = 0L;
    }

    public void b(long j) {
        this.x = f();
        this.v = SystemClock.elapsedRealtime() * 1000;
        this.y = j;
    }

    public boolean c(long j) {
        return j > f() || e();
    }

    public void d() {
        this.f.g();
    }

    public boolean e(long j) {
        a aVar;
        int playState = this.c.getPlayState();
        if (this.h) {
            if (playState == 2) {
                this.n = false;
                return false;
            } else if (playState == 1 && f() == 0) {
                return false;
            }
        }
        boolean z = this.n;
        this.n = c(j);
        if (z && !this.n && playState != 1 && (aVar = this.a) != null) {
            aVar.a(this.e, b.b(this.i));
        }
        return true;
    }

    private long f() {
        if (this.v != -9223372036854775807L) {
            return Math.min(this.y, this.x + ((((SystemClock.elapsedRealtime() * 1000) - this.v) * this.g) / 1000000));
        }
        int playState = this.c.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = 4294967295L & this.c.getPlaybackHeadPosition();
        if (this.h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.s = this.f49q;
            }
            playbackHeadPosition += this.s;
        }
        if (a0.a <= 28) {
            if (playbackHeadPosition == 0 && this.f49q > 0 && playState == 3) {
                if (this.w == -9223372036854775807L) {
                    this.w = SystemClock.elapsedRealtime();
                }
                return this.f49q;
            }
            this.w = -9223372036854775807L;
        }
        if (this.f49q > playbackHeadPosition) {
            this.r++;
        }
        this.f49q = playbackHeadPosition;
        return playbackHeadPosition + (this.r << 32);
    }

    public boolean d(long j) {
        return this.w != -9223372036854775807L && j > 0 && SystemClock.elapsedRealtime() - this.w >= 200;
    }

    public void c() {
        i();
        this.c = null;
        this.f = null;
    }

    public boolean b() {
        i();
        if (this.v != -9223372036854775807L) {
            return false;
        }
        this.f.g();
        return true;
    }

    private boolean e() {
        return this.h && this.c.getPlayState() == 2 && f() == 0;
    }

    private long g() {
        return f(f());
    }

    public long a(boolean z) {
        long j;
        if (this.c.getPlayState() == 3) {
            h();
        }
        long nanoTime = System.nanoTime() / 1000;
        if (this.f.d()) {
            long f = f(this.f.b());
            return !this.f.e() ? f : f + (nanoTime - this.f.c());
        }
        if (this.u == 0) {
            j = g();
        } else {
            j = nanoTime + this.j;
        }
        return !z ? j - this.m : j;
    }

    public boolean a() {
        return this.c.getPlayState() == 3;
    }

    public int a(long j) {
        return this.e - ((int) (j - (f() * this.d)));
    }

    private void a(long j, long j2) {
        if (this.f.a(j)) {
            long c = this.f.c();
            long b = this.f.b();
            if (Math.abs(c - j) > 5000000) {
                this.a.b(b, c, j, j2);
                this.f.f();
            } else if (Math.abs(f(b) - j2) > 5000000) {
                this.a.a(b, c, j, j2);
                this.f.f();
            } else {
                this.f.a();
            }
        }
    }

    private static boolean a(int i) {
        return a0.a < 23 && (i == 5 || i == 6);
    }
}

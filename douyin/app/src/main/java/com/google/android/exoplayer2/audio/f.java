package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.b0;
import java.lang.reflect.Method;

/* compiled from: AudioTrackPositionTracker.java */
/* loaded from: classes.dex */
final class f {
    private static final int A = 2;
    private static final int B = 3;
    private static final long C = 5000000;
    private static final long D = 5000000;
    private static final long E = 200;
    private static final int F = 10;
    private static final int G = 30000;
    private static final int H = 500000;
    private static final int z = 1;

    /* renamed from: a  reason: collision with root package name */
    private final a f4497a;

    /* renamed from: b  reason: collision with root package name */
    private final long[] f4498b;

    /* renamed from: c  reason: collision with root package name */
    private AudioTrack f4499c;

    /* renamed from: d  reason: collision with root package name */
    private int f4500d;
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
    private long q;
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
        this.f4497a = (a) com.google.android.exoplayer2.util.a.a(aVar);
        if (b0.f5637a >= 18) {
            try {
                this.l = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f4498b = new long[10];
    }

    private long f(long j) {
        return (j * 1000000) / this.g;
    }

    private void g(long j) {
        Method method;
        if (this.o && (method = this.l) != null && j - this.p >= 500000) {
            try {
                this.m = (((Integer) method.invoke(this.f4499c, null)).intValue() * 1000) - this.i;
                this.m = Math.max(this.m, 0L);
                if (this.m > 5000000) {
                    this.f4497a.a(this.m);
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
                long[] jArr = this.f4498b;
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
                    this.j += this.f4498b[i3] / i4;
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
        this.f4499c = audioTrack;
        this.f4500d = i2;
        this.e = i3;
        this.f = new e(audioTrack);
        this.g = audioTrack.getSampleRate();
        this.h = a(i);
        this.o = b0.g(i);
        this.i = this.o ? f(i3 / i2) : -9223372036854775807L;
        this.q = 0L;
        this.r = 0L;
        this.s = 0L;
        this.n = false;
        this.v = C.f4435b;
        this.w = C.f4435b;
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
        int playState = this.f4499c.getPlayState();
        if (this.h) {
            if (playState == 2) {
                this.n = false;
                return false;
            } else if (playState == 1 && f() == 0) {
                return false;
            }
        }
        boolean z2 = this.n;
        this.n = c(j);
        if (z2 && !this.n && playState != 1 && (aVar = this.f4497a) != null) {
            aVar.a(this.e, C.b(this.i));
        }
        return true;
    }

    private long f() {
        if (this.v != C.f4435b) {
            return Math.min(this.y, this.x + ((((SystemClock.elapsedRealtime() * 1000) - this.v) * this.g) / 1000000));
        }
        int playState = this.f4499c.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = 4294967295L & this.f4499c.getPlaybackHeadPosition();
        if (this.h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.s = this.q;
            }
            playbackHeadPosition += this.s;
        }
        if (b0.f5637a <= 28) {
            if (playbackHeadPosition == 0 && this.q > 0 && playState == 3) {
                if (this.w == C.f4435b) {
                    this.w = SystemClock.elapsedRealtime();
                }
                return this.q;
            }
            this.w = C.f4435b;
        }
        if (this.q > playbackHeadPosition) {
            this.r++;
        }
        this.q = playbackHeadPosition;
        return playbackHeadPosition + (this.r << 32);
    }

    public boolean d(long j) {
        return this.w != C.f4435b && j > 0 && SystemClock.elapsedRealtime() - this.w >= E;
    }

    public void c() {
        i();
        this.f4499c = null;
        this.f = null;
    }

    public boolean b() {
        i();
        if (this.v != C.f4435b) {
            return false;
        }
        this.f.g();
        return true;
    }

    private boolean e() {
        return this.h && this.f4499c.getPlayState() == 2 && f() == 0;
    }

    private long g() {
        return f(f());
    }

    public long a(boolean z2) {
        long j;
        if (this.f4499c.getPlayState() == 3) {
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
        return !z2 ? j - this.m : j;
    }

    public boolean a() {
        return this.f4499c.getPlayState() == 3;
    }

    public int a(long j) {
        return this.e - ((int) (j - (f() * this.f4500d)));
    }

    private void a(long j, long j2) {
        if (this.f.a(j)) {
            long c2 = this.f.c();
            long b2 = this.f.b();
            if (Math.abs(c2 - j) > 5000000) {
                this.f4497a.b(b2, c2, j, j2);
                this.f.f();
            } else if (Math.abs(f(b2) - j2) > 5000000) {
                this.f4497a.a(b2, c2, j, j2);
                this.f.f();
            } else {
                this.f.a();
            }
        }
    }

    private static boolean a(int i) {
        return b0.f5637a < 23 && (i == 5 || i == 6);
    }
}

package e.j.a.a.i0;

import android.media.AudioTrack;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import e.j.a.a.d;
import e.j.a.a.w0.e;
import e.j.a.a.w0.i0;
import java.lang.reflect.Method;

/* compiled from: AudioTrackPositionTracker.java */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public final a f9002a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f9003b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public AudioTrack f9004c;

    /* renamed from: d  reason: collision with root package name */
    public int f9005d;

    /* renamed from: e  reason: collision with root package name */
    public int f9006e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public m f9007f;

    /* renamed from: g  reason: collision with root package name */
    public int f9008g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f9009h;

    /* renamed from: i  reason: collision with root package name */
    public long f9010i;
    public long j;
    public long k;
    @Nullable
    public Method l;
    public long m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public long r;
    public long s;
    public int t;
    public int u;
    public long v;
    public long w;
    public long x;
    public long y;

    /* compiled from: AudioTrackPositionTracker.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(int i2, long j);

        void a(long j);

        void a(long j, long j2, long j3, long j4);

        void b(long j, long j2, long j3, long j4);
    }

    public n(a aVar) {
        e.a(aVar);
        this.f9002a = aVar;
        if (i0.f10860a >= 18) {
            try {
                this.l = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f9003b = new long[10];
    }

    public void a(AudioTrack audioTrack, int i2, int i3, int i4) {
        this.f9004c = audioTrack;
        this.f9005d = i3;
        this.f9006e = i4;
        this.f9007f = new m(audioTrack);
        this.f9008g = audioTrack.getSampleRate();
        this.f9009h = a(i2);
        this.o = i0.f(i2);
        this.f9010i = this.o ? a(i4 / i3) : -9223372036854775807L;
        this.q = 0L;
        this.r = 0L;
        this.s = 0L;
        this.n = false;
        this.v = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.m = 0L;
    }

    public int b(long j) {
        return this.f9006e - ((int) (j - (b() * this.f9005d)));
    }

    public void c(long j) {
        this.x = b();
        this.v = SystemClock.elapsedRealtime() * 1000;
        this.y = j;
    }

    public boolean d() {
        AudioTrack audioTrack = this.f9004c;
        e.a(audioTrack);
        return audioTrack.getPlayState() == 3;
    }

    public boolean e(long j) {
        return this.w != -9223372036854775807L && j > 0 && SystemClock.elapsedRealtime() - this.w >= 200;
    }

    public boolean f(long j) {
        a aVar;
        AudioTrack audioTrack = this.f9004c;
        e.a(audioTrack);
        int playState = audioTrack.getPlayState();
        if (this.f9009h) {
            if (playState == 2) {
                this.n = false;
                return false;
            } else if (playState == 1 && b() == 0) {
                return false;
            }
        }
        boolean z = this.n;
        this.n = d(j);
        if (z && !this.n && playState != 1 && (aVar = this.f9002a) != null) {
            aVar.a(this.f9006e, d.b(this.f9010i));
        }
        return true;
    }

    public void g() {
        h();
        this.f9004c = null;
        this.f9007f = null;
    }

    public final void h() {
        this.j = 0L;
        this.u = 0;
        this.t = 0;
        this.k = 0L;
    }

    public void i() {
        m mVar = this.f9007f;
        e.a(mVar);
        mVar.g();
    }

    public boolean d(long j) {
        return j > b() || a();
    }

    public final long b() {
        AudioTrack audioTrack = this.f9004c;
        e.a(audioTrack);
        AudioTrack audioTrack2 = audioTrack;
        if (this.v != -9223372036854775807L) {
            return Math.min(this.y, this.x + ((((SystemClock.elapsedRealtime() * 1000) - this.v) * this.f9008g) / 1000000));
        }
        int playState = audioTrack2.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = 4294967295L & audioTrack2.getPlaybackHeadPosition();
        if (this.f9009h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.s = this.q;
            }
            playbackHeadPosition += this.s;
        }
        if (i0.f10860a <= 28) {
            if (playbackHeadPosition == 0 && this.q > 0 && playState == 3) {
                if (this.w == -9223372036854775807L) {
                    this.w = SystemClock.elapsedRealtime();
                }
                return this.q;
            }
            this.w = -9223372036854775807L;
        }
        if (this.q > playbackHeadPosition) {
            this.r++;
        }
        this.q = playbackHeadPosition;
        return playbackHeadPosition + (this.r << 32);
    }

    public final void e() {
        long c2 = c();
        if (c2 != 0) {
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - this.k >= 30000) {
                long[] jArr = this.f9003b;
                int i2 = this.t;
                jArr[i2] = c2 - nanoTime;
                this.t = (i2 + 1) % 10;
                int i3 = this.u;
                if (i3 < 10) {
                    this.u = i3 + 1;
                }
                this.k = nanoTime;
                this.j = 0L;
                int i4 = 0;
                while (true) {
                    int i5 = this.u;
                    if (i4 >= i5) {
                        break;
                    }
                    this.j += this.f9003b[i4] / i5;
                    i4++;
                }
            }
            if (!this.f9009h) {
                a(nanoTime, c2);
                g(nanoTime);
            }
        }
    }

    public final long c() {
        return a(b());
    }

    public final void g(long j) {
        Method method;
        if (this.o && (method = this.l) != null && j - this.p >= 500000) {
            try {
                AudioTrack audioTrack = this.f9004c;
                e.a(audioTrack);
                Integer num = (Integer) method.invoke(audioTrack, new Object[0]);
                i0.a(num);
                this.m = (num.intValue() * 1000) - this.f9010i;
                this.m = Math.max(this.m, 0L);
                if (this.m > 5000000) {
                    this.f9002a.a(this.m);
                    this.m = 0L;
                }
            } catch (Exception unused) {
                this.l = null;
            }
            this.p = j;
        }
    }

    public boolean f() {
        h();
        if (this.v != -9223372036854775807L) {
            return false;
        }
        m mVar = this.f9007f;
        e.a(mVar);
        mVar.g();
        return true;
    }

    public long a(boolean z) {
        long j;
        AudioTrack audioTrack = this.f9004c;
        e.a(audioTrack);
        if (audioTrack.getPlayState() == 3) {
            e();
        }
        long nanoTime = System.nanoTime() / 1000;
        m mVar = this.f9007f;
        e.a(mVar);
        m mVar2 = mVar;
        if (mVar2.d()) {
            long a2 = a(mVar2.b());
            return !mVar2.e() ? a2 : a2 + (nanoTime - mVar2.c());
        }
        if (this.u == 0) {
            j = c();
        } else {
            j = nanoTime + this.j;
        }
        return !z ? j - this.m : j;
    }

    public final void a(long j, long j2) {
        m mVar = this.f9007f;
        e.a(mVar);
        m mVar2 = mVar;
        if (mVar2.a(j)) {
            long c2 = mVar2.c();
            long b2 = mVar2.b();
            if (Math.abs(c2 - j) > 5000000) {
                this.f9002a.b(b2, c2, j, j2);
                mVar2.f();
            } else if (Math.abs(a(b2) - j2) > 5000000) {
                this.f9002a.a(b2, c2, j, j2);
                mVar2.f();
            } else {
                mVar2.a();
            }
        }
    }

    public final long a(long j) {
        return (j * 1000000) / this.f9008g;
    }

    public final boolean a() {
        if (this.f9009h) {
            AudioTrack audioTrack = this.f9004c;
            e.a(audioTrack);
            if (audioTrack.getPlayState() == 2 && b() == 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean a(int i2) {
        return i0.f10860a < 23 && (i2 == 5 || i2 == 6);
    }
}

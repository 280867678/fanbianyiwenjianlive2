package p063c.p120j.p121a.p122a.p124c2;

import android.media.AudioTrack;
import android.os.SystemClock;
import java.lang.reflect.Method;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;

/* renamed from: c.j.a.a.c2.v */
/* loaded from: classes.dex */
final class C1756v {

    /* renamed from: A */
    private long f7577A;

    /* renamed from: B */
    private long f7578B;

    /* renamed from: C */
    private long f7579C;

    /* renamed from: D */
    private boolean f7580D;

    /* renamed from: E */
    private long f7581E;

    /* renamed from: F */
    private long f7582F;

    /* renamed from: a */
    private final AbstractC1757a f7583a;

    /* renamed from: b */
    private final long[] f7584b;

    /* renamed from: c */
    private AudioTrack f7585c;

    /* renamed from: d */
    private int f7586d;

    /* renamed from: e */
    private int f7587e;

    /* renamed from: f */
    private C1754u f7588f;

    /* renamed from: g */
    private int f7589g;

    /* renamed from: h */
    private boolean f7590h;

    /* renamed from: i */
    private long f7591i;

    /* renamed from: j */
    private float f7592j;

    /* renamed from: k */
    private boolean f7593k;

    /* renamed from: l */
    private long f7594l;

    /* renamed from: m */
    private long f7595m;

    /* renamed from: n */
    private Method f7596n;

    /* renamed from: o */
    private long f7597o;

    /* renamed from: p */
    private boolean f7598p;

    /* renamed from: q */
    private boolean f7599q;

    /* renamed from: r */
    private long f7600r;

    /* renamed from: s */
    private long f7601s;

    /* renamed from: t */
    private long f7602t;

    /* renamed from: u */
    private long f7603u;

    /* renamed from: v */
    private int f7604v;

    /* renamed from: w */
    private int f7605w;

    /* renamed from: x */
    private long f7606x;

    /* renamed from: y */
    private long f7607y;

    /* renamed from: z */
    private long f7608z;

    /* renamed from: c.j.a.a.c2.v$a */
    /* loaded from: classes.dex */
    public interface AbstractC1757a {
        /* renamed from: a */
        void mo20910a(long j);

        /* renamed from: b */
        void mo20909b(int i, long j);

        /* renamed from: c */
        void mo20908c(long j);

        /* renamed from: d */
        void mo20907d(long j, long j2, long j3, long j4);

        /* renamed from: e */
        void mo20906e(long j, long j2, long j3, long j4);
    }

    public C1756v(AbstractC1757a abstractC1757a) {
        this.f7583a = (AbstractC1757a) C2469f.m18567e(abstractC1757a);
        if (C2500p0.f10500a >= 18) {
            try {
                this.f7596n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f7584b = new long[10];
    }

    /* renamed from: a */
    private boolean m21037a() {
        return this.f7590h && ((AudioTrack) C2469f.m18567e(this.f7585c)).getPlayState() == 2 && m21032f() == 0;
    }

    /* renamed from: b */
    private long m21036b(long j) {
        return (j * 1000000) / this.f7589g;
    }

    /* renamed from: f */
    private long m21032f() {
        AudioTrack audioTrack = (AudioTrack) C2469f.m18567e(this.f7585c);
        if (this.f7606x != -9223372036854775807L) {
            return Math.min(this.f7577A, this.f7608z + ((((SystemClock.elapsedRealtime() * 1000) - this.f7606x) * this.f7589g) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = 4294967295L & audioTrack.getPlaybackHeadPosition();
        if (this.f7590h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f7603u = this.f7601s;
            }
            playbackHeadPosition += this.f7603u;
        }
        if (C2500p0.f10500a <= 29) {
            if (playbackHeadPosition == 0 && this.f7601s > 0 && playState == 3) {
                if (this.f7607y == -9223372036854775807L) {
                    this.f7607y = SystemClock.elapsedRealtime();
                }
                return this.f7601s;
            }
            this.f7607y = -9223372036854775807L;
        }
        if (this.f7601s > playbackHeadPosition) {
            this.f7602t++;
        }
        this.f7601s = playbackHeadPosition;
        return playbackHeadPosition + (this.f7602t << 32);
    }

    /* renamed from: g */
    private long m21031g() {
        return m21036b(m21032f());
    }

    /* renamed from: m */
    private void m21025m(long j, long j2) {
        C1754u c1754u = (C1754u) C2469f.m18567e(this.f7588f);
        if (!c1754u.m21044e(j)) {
            return;
        }
        long m21046c = c1754u.m21046c();
        long m21047b = c1754u.m21047b();
        if (Math.abs(m21046c - j) > 5000000) {
            this.f7583a.mo20906e(m21047b, m21046c, j, j2);
        } else if (Math.abs(m21036b(m21047b) - j2) <= 5000000) {
            c1754u.m21048a();
            return;
        } else {
            this.f7583a.mo20907d(m21047b, m21046c, j, j2);
        }
        c1754u.m21043f();
    }

    /* renamed from: n */
    private void m21024n() {
        long m21031g = m21031g();
        if (m21031g == 0) {
            return;
        }
        long nanoTime = System.nanoTime() / 1000;
        if (nanoTime - this.f7595m >= 30000) {
            long[] jArr = this.f7584b;
            int i = this.f7604v;
            jArr[i] = m21031g - nanoTime;
            this.f7604v = (i + 1) % 10;
            int i2 = this.f7605w;
            if (i2 < 10) {
                this.f7605w = i2 + 1;
            }
            this.f7595m = nanoTime;
            this.f7594l = 0L;
            int i3 = 0;
            while (true) {
                int i4 = this.f7605w;
                if (i3 >= i4) {
                    break;
                }
                this.f7594l += this.f7584b[i3] / i4;
                i3++;
            }
        }
        if (this.f7590h) {
            return;
        }
        m21025m(nanoTime, m21031g);
        m21023o(nanoTime);
    }

    /* renamed from: o */
    private void m21023o(long j) {
        Method method;
        if (!this.f7599q || (method = this.f7596n) == null || j - this.f7600r < 500000) {
            return;
        }
        try {
            long intValue = (((Integer) C2500p0.m18394i((Integer) method.invoke(C2469f.m18567e(this.f7585c), new Object[0]))).intValue() * 1000) - this.f7591i;
            this.f7597o = intValue;
            long max = Math.max(intValue, 0L);
            this.f7597o = max;
            if (max > 5000000) {
                this.f7583a.mo20908c(max);
                this.f7597o = 0L;
            }
        } catch (Exception unused) {
            this.f7596n = null;
        }
        this.f7600r = j;
    }

    /* renamed from: p */
    private static boolean m21022p(int i) {
        return C2500p0.f10500a < 23 && (i == 5 || i == 6);
    }

    /* renamed from: s */
    private void m21019s() {
        this.f7594l = 0L;
        this.f7605w = 0;
        this.f7604v = 0;
        this.f7595m = 0L;
        this.f7579C = 0L;
        this.f7582F = 0L;
        this.f7593k = false;
    }

    /* renamed from: c */
    public int m21035c(long j) {
        return this.f7587e - ((int) (j - (m21032f() * this.f7586d)));
    }

    /* renamed from: d */
    public long m21034d(boolean z) {
        long m21031g;
        if (((AudioTrack) C2469f.m18567e(this.f7585c)).getPlayState() == 3) {
            m21024n();
        }
        long nanoTime = System.nanoTime() / 1000;
        C1754u c1754u = (C1754u) C2469f.m18567e(this.f7588f);
        boolean m21045d = c1754u.m21045d();
        if (m21045d) {
            m21031g = m21036b(c1754u.m21047b()) + C2500p0.m18422U(nanoTime - c1754u.m21046c(), this.f7592j);
        } else {
            m21031g = this.f7605w == 0 ? m21031g() : this.f7594l + nanoTime;
            if (!z) {
                m21031g = Math.max(0L, m21031g - this.f7597o);
            }
        }
        if (this.f7580D != m21045d) {
            this.f7582F = this.f7579C;
            this.f7581E = this.f7578B;
        }
        long j = nanoTime - this.f7582F;
        if (j < 1000000) {
            long j2 = (j * 1000) / 1000000;
            m21031g = ((m21031g * j2) + ((1000 - j2) * (this.f7581E + C2500p0.m18422U(j, this.f7592j)))) / 1000;
        }
        if (!this.f7593k) {
            long j3 = this.f7578B;
            if (m21031g > j3) {
                this.f7593k = true;
                this.f7583a.mo20910a(System.currentTimeMillis() - C1880i0.m20605d(C2500p0.m18407b0(C1880i0.m20605d(m21031g - j3), this.f7592j)));
            }
        }
        this.f7579C = nanoTime;
        this.f7578B = m21031g;
        this.f7580D = m21045d;
        return m21031g;
    }

    /* renamed from: e */
    public long m21033e(long j) {
        return C1880i0.m20605d(m21036b(j - m21032f()));
    }

    /* renamed from: h */
    public void m21030h(long j) {
        this.f7608z = m21032f();
        this.f7606x = SystemClock.elapsedRealtime() * 1000;
        this.f7577A = j;
    }

    /* renamed from: i */
    public boolean m21029i(long j) {
        return j > m21032f() || m21037a();
    }

    /* renamed from: j */
    public boolean m21028j() {
        return ((AudioTrack) C2469f.m18567e(this.f7585c)).getPlayState() == 3;
    }

    /* renamed from: k */
    public boolean m21027k(long j) {
        return this.f7607y != -9223372036854775807L && j > 0 && SystemClock.elapsedRealtime() - this.f7607y >= 200;
    }

    /* renamed from: l */
    public boolean m21026l(long j) {
        int playState = ((AudioTrack) C2469f.m18567e(this.f7585c)).getPlayState();
        if (this.f7590h) {
            if (playState == 2) {
                this.f7598p = false;
                return false;
            } else if (playState == 1 && m21032f() == 0) {
                return false;
            }
        }
        boolean z = this.f7598p;
        boolean m21029i = m21029i(j);
        this.f7598p = m21029i;
        if (z && !m21029i && playState != 1) {
            this.f7583a.mo20909b(this.f7587e, C1880i0.m20605d(this.f7591i));
        }
        return true;
    }

    /* renamed from: q */
    public boolean m21021q() {
        m21019s();
        if (this.f7606x == -9223372036854775807L) {
            ((C1754u) C2469f.m18567e(this.f7588f)).m21042g();
            return true;
        }
        return false;
    }

    /* renamed from: r */
    public void m21020r() {
        m21019s();
        this.f7585c = null;
        this.f7588f = null;
    }

    /* renamed from: t */
    public void m21018t(AudioTrack audioTrack, boolean z, int i, int i2, int i3) {
        this.f7585c = audioTrack;
        this.f7586d = i2;
        this.f7587e = i3;
        this.f7588f = new C1754u(audioTrack);
        this.f7589g = audioTrack.getSampleRate();
        this.f7590h = z && m21022p(i);
        boolean m18379p0 = C2500p0.m18379p0(i);
        this.f7599q = m18379p0;
        this.f7591i = m18379p0 ? m21036b(i3 / i2) : -9223372036854775807L;
        this.f7601s = 0L;
        this.f7602t = 0L;
        this.f7603u = 0L;
        this.f7598p = false;
        this.f7606x = -9223372036854775807L;
        this.f7607y = -9223372036854775807L;
        this.f7600r = 0L;
        this.f7597o = 0L;
        this.f7592j = 1.0f;
    }

    /* renamed from: u */
    public void m21017u(float f) {
        this.f7592j = f;
        C1754u c1754u = this.f7588f;
        if (c1754u != null) {
            c1754u.m21042g();
        }
    }

    /* renamed from: v */
    public void m21016v() {
        ((C1754u) C2469f.m18567e(this.f7588f)).m21042g();
    }
}

package p063c.p118i.p119a.p120a.p122c2;

import android.media.AudioTrack;
import android.os.SystemClock;
import java.lang.reflect.Method;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;

/* renamed from: c.i.a.a.c2.v */
/* loaded from: classes.dex */
final class C1732v {

    /* renamed from: A */
    private long f7549A;

    /* renamed from: B */
    private long f7550B;

    /* renamed from: C */
    private long f7551C;

    /* renamed from: D */
    private boolean f7552D;

    /* renamed from: E */
    private long f7553E;

    /* renamed from: F */
    private long f7554F;

    /* renamed from: a */
    private final AbstractC1733a f7555a;

    /* renamed from: b */
    private final long[] f7556b;

    /* renamed from: c */
    private AudioTrack f7557c;

    /* renamed from: d */
    private int f7558d;

    /* renamed from: e */
    private int f7559e;

    /* renamed from: f */
    private C1730u f7560f;

    /* renamed from: g */
    private int f7561g;

    /* renamed from: h */
    private boolean f7562h;

    /* renamed from: i */
    private long f7563i;

    /* renamed from: j */
    private float f7564j;

    /* renamed from: k */
    private boolean f7565k;

    /* renamed from: l */
    private long f7566l;

    /* renamed from: m */
    private long f7567m;

    /* renamed from: n */
    private Method f7568n;

    /* renamed from: o */
    private long f7569o;

    /* renamed from: p */
    private boolean f7570p;

    /* renamed from: q */
    private boolean f7571q;

    /* renamed from: r */
    private long f7572r;

    /* renamed from: s */
    private long f7573s;

    /* renamed from: t */
    private long f7574t;

    /* renamed from: u */
    private long f7575u;

    /* renamed from: v */
    private int f7576v;

    /* renamed from: w */
    private int f7577w;

    /* renamed from: x */
    private long f7578x;

    /* renamed from: y */
    private long f7579y;

    /* renamed from: z */
    private long f7580z;

    /* renamed from: c.i.a.a.c2.v$a */
    /* loaded from: classes.dex */
    public interface AbstractC1733a {
        /* renamed from: a */
        void mo19903a(long j);

        /* renamed from: b */
        void mo19902b(int i, long j);

        /* renamed from: c */
        void mo19901c(long j);

        /* renamed from: d */
        void mo19900d(long j, long j2, long j3, long j4);

        /* renamed from: e */
        void mo19899e(long j, long j2, long j3, long j4);
    }

    public C1732v(AbstractC1733a abstractC1733a) {
        this.f7555a = (AbstractC1733a) C2445f.m17560e(abstractC1733a);
        if (C2476p0.f10472a >= 18) {
            try {
                this.f7568n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f7556b = new long[10];
    }

    /* renamed from: a */
    private boolean m20030a() {
        return this.f7562h && ((AudioTrack) C2445f.m17560e(this.f7557c)).getPlayState() == 2 && m20025f() == 0;
    }

    /* renamed from: b */
    private long m20029b(long j) {
        return (j * 1000000) / this.f7561g;
    }

    /* renamed from: f */
    private long m20025f() {
        AudioTrack audioTrack = (AudioTrack) C2445f.m17560e(this.f7557c);
        if (this.f7578x != -9223372036854775807L) {
            return Math.min(this.f7549A, this.f7580z + ((((SystemClock.elapsedRealtime() * 1000) - this.f7578x) * this.f7561g) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = 4294967295L & audioTrack.getPlaybackHeadPosition();
        if (this.f7562h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f7575u = this.f7573s;
            }
            playbackHeadPosition += this.f7575u;
        }
        if (C2476p0.f10472a <= 29) {
            if (playbackHeadPosition == 0 && this.f7573s > 0 && playState == 3) {
                if (this.f7579y == -9223372036854775807L) {
                    this.f7579y = SystemClock.elapsedRealtime();
                }
                return this.f7573s;
            }
            this.f7579y = -9223372036854775807L;
        }
        if (this.f7573s > playbackHeadPosition) {
            this.f7574t++;
        }
        this.f7573s = playbackHeadPosition;
        return playbackHeadPosition + (this.f7574t << 32);
    }

    /* renamed from: g */
    private long m20024g() {
        return m20029b(m20025f());
    }

    /* renamed from: m */
    private void m20018m(long j, long j2) {
        C1730u c1730u = (C1730u) C2445f.m17560e(this.f7560f);
        if (!c1730u.m20037e(j)) {
            return;
        }
        long m20039c = c1730u.m20039c();
        long m20040b = c1730u.m20040b();
        if (Math.abs(m20039c - j) > 5000000) {
            this.f7555a.mo19899e(m20040b, m20039c, j, j2);
        } else if (Math.abs(m20029b(m20040b) - j2) <= 5000000) {
            c1730u.m20041a();
            return;
        } else {
            this.f7555a.mo19900d(m20040b, m20039c, j, j2);
        }
        c1730u.m20036f();
    }

    /* renamed from: n */
    private void m20017n() {
        long m20024g = m20024g();
        if (m20024g == 0) {
            return;
        }
        long nanoTime = System.nanoTime() / 1000;
        if (nanoTime - this.f7567m >= 30000) {
            long[] jArr = this.f7556b;
            int i = this.f7576v;
            jArr[i] = m20024g - nanoTime;
            this.f7576v = (i + 1) % 10;
            int i2 = this.f7577w;
            if (i2 < 10) {
                this.f7577w = i2 + 1;
            }
            this.f7567m = nanoTime;
            this.f7566l = 0L;
            int i3 = 0;
            while (true) {
                int i4 = this.f7577w;
                if (i3 >= i4) {
                    break;
                }
                this.f7566l += this.f7556b[i3] / i4;
                i3++;
            }
        }
        if (this.f7562h) {
            return;
        }
        m20018m(nanoTime, m20024g);
        m20016o(nanoTime);
    }

    /* renamed from: o */
    private void m20016o(long j) {
        Method method;
        if (!this.f7571q || (method = this.f7568n) == null || j - this.f7572r < 500000) {
            return;
        }
        try {
            long intValue = (((Integer) C2476p0.m17387i((Integer) method.invoke(C2445f.m17560e(this.f7557c), new Object[0]))).intValue() * 1000) - this.f7563i;
            this.f7569o = intValue;
            long max = Math.max(intValue, 0L);
            this.f7569o = max;
            if (max > 5000000) {
                this.f7555a.mo19901c(max);
                this.f7569o = 0L;
            }
        } catch (Exception unused) {
            this.f7568n = null;
        }
        this.f7572r = j;
    }

    /* renamed from: p */
    private static boolean m20015p(int i) {
        return C2476p0.f10472a < 23 && (i == 5 || i == 6);
    }

    /* renamed from: s */
    private void m20012s() {
        this.f7566l = 0L;
        this.f7577w = 0;
        this.f7576v = 0;
        this.f7567m = 0L;
        this.f7551C = 0L;
        this.f7554F = 0L;
        this.f7565k = false;
    }

    /* renamed from: c */
    public int m20028c(long j) {
        return this.f7559e - ((int) (j - (m20025f() * this.f7558d)));
    }

    /* renamed from: d */
    public long m20027d(boolean z) {
        long m20024g;
        if (((AudioTrack) C2445f.m17560e(this.f7557c)).getPlayState() == 3) {
            m20017n();
        }
        long nanoTime = System.nanoTime() / 1000;
        C1730u c1730u = (C1730u) C2445f.m17560e(this.f7560f);
        boolean m20038d = c1730u.m20038d();
        if (m20038d) {
            m20024g = m20029b(c1730u.m20040b()) + C2476p0.m17415U(nanoTime - c1730u.m20039c(), this.f7564j);
        } else {
            m20024g = this.f7577w == 0 ? m20024g() : this.f7566l + nanoTime;
            if (!z) {
                m20024g = Math.max(0L, m20024g - this.f7569o);
            }
        }
        if (this.f7552D != m20038d) {
            this.f7554F = this.f7551C;
            this.f7553E = this.f7550B;
        }
        long j = nanoTime - this.f7554F;
        if (j < 1000000) {
            long j2 = (j * 1000) / 1000000;
            m20024g = ((m20024g * j2) + ((1000 - j2) * (this.f7553E + C2476p0.m17415U(j, this.f7564j)))) / 1000;
        }
        if (!this.f7565k) {
            long j3 = this.f7550B;
            if (m20024g > j3) {
                this.f7565k = true;
                this.f7555a.mo19903a(System.currentTimeMillis() - C1856i0.m19598d(C2476p0.m17400b0(C1856i0.m19598d(m20024g - j3), this.f7564j)));
            }
        }
        this.f7551C = nanoTime;
        this.f7550B = m20024g;
        this.f7552D = m20038d;
        return m20024g;
    }

    /* renamed from: e */
    public long m20026e(long j) {
        return C1856i0.m19598d(m20029b(j - m20025f()));
    }

    /* renamed from: h */
    public void m20023h(long j) {
        this.f7580z = m20025f();
        this.f7578x = SystemClock.elapsedRealtime() * 1000;
        this.f7549A = j;
    }

    /* renamed from: i */
    public boolean m20022i(long j) {
        return j > m20025f() || m20030a();
    }

    /* renamed from: j */
    public boolean m20021j() {
        return ((AudioTrack) C2445f.m17560e(this.f7557c)).getPlayState() == 3;
    }

    /* renamed from: k */
    public boolean m20020k(long j) {
        return this.f7579y != -9223372036854775807L && j > 0 && SystemClock.elapsedRealtime() - this.f7579y >= 200;
    }

    /* renamed from: l */
    public boolean m20019l(long j) {
        int playState = ((AudioTrack) C2445f.m17560e(this.f7557c)).getPlayState();
        if (this.f7562h) {
            if (playState == 2) {
                this.f7570p = false;
                return false;
            } else if (playState == 1 && m20025f() == 0) {
                return false;
            }
        }
        boolean z = this.f7570p;
        boolean m20022i = m20022i(j);
        this.f7570p = m20022i;
        if (z && !m20022i && playState != 1) {
            this.f7555a.mo19902b(this.f7559e, C1856i0.m19598d(this.f7563i));
        }
        return true;
    }

    /* renamed from: q */
    public boolean m20014q() {
        m20012s();
        if (this.f7578x == -9223372036854775807L) {
            ((C1730u) C2445f.m17560e(this.f7560f)).m20035g();
            return true;
        }
        return false;
    }

    /* renamed from: r */
    public void m20013r() {
        m20012s();
        this.f7557c = null;
        this.f7560f = null;
    }

    /* renamed from: t */
    public void m20011t(AudioTrack audioTrack, boolean z, int i, int i2, int i3) {
        this.f7557c = audioTrack;
        this.f7558d = i2;
        this.f7559e = i3;
        this.f7560f = new C1730u(audioTrack);
        this.f7561g = audioTrack.getSampleRate();
        this.f7562h = z && m20015p(i);
        boolean m17372p0 = C2476p0.m17372p0(i);
        this.f7571q = m17372p0;
        this.f7563i = m17372p0 ? m20029b(i3 / i2) : -9223372036854775807L;
        this.f7573s = 0L;
        this.f7574t = 0L;
        this.f7575u = 0L;
        this.f7570p = false;
        this.f7578x = -9223372036854775807L;
        this.f7579y = -9223372036854775807L;
        this.f7572r = 0L;
        this.f7569o = 0L;
        this.f7564j = 1.0f;
    }

    /* renamed from: u */
    public void m20010u(float f) {
        this.f7564j = f;
        C1730u c1730u = this.f7560f;
        if (c1730u != null) {
            c1730u.m20035g();
        }
    }

    /* renamed from: v */
    public void m20009v() {
        ((C1730u) C2445f.m17560e(this.f7560f)).m20035g();
    }
}

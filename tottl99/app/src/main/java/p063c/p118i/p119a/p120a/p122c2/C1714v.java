package p063c.p118i.p119a.p120a.p122c2;

import android.media.AudioTrack;
import android.os.SystemClock;
import java.lang.reflect.Method;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;

/* renamed from: c.i.a.a.c2.v */
/* loaded from: classes.dex */
final class C1714v {

    /* renamed from: A */
    private long f7543A;

    /* renamed from: B */
    private long f7544B;

    /* renamed from: C */
    private long f7545C;

    /* renamed from: D */
    private boolean f7546D;

    /* renamed from: E */
    private long f7547E;

    /* renamed from: F */
    private long f7548F;

    /* renamed from: a */
    private final AbstractC1715a f7549a;

    /* renamed from: b */
    private final long[] f7550b;

    /* renamed from: c */
    private AudioTrack f7551c;

    /* renamed from: d */
    private int f7552d;

    /* renamed from: e */
    private int f7553e;

    /* renamed from: f */
    private C1712u f7554f;

    /* renamed from: g */
    private int f7555g;

    /* renamed from: h */
    private boolean f7556h;

    /* renamed from: i */
    private long f7557i;

    /* renamed from: j */
    private float f7558j;

    /* renamed from: k */
    private boolean f7559k;

    /* renamed from: l */
    private long f7560l;

    /* renamed from: m */
    private long f7561m;

    /* renamed from: n */
    private Method f7562n;

    /* renamed from: o */
    private long f7563o;

    /* renamed from: p */
    private boolean f7564p;

    /* renamed from: q */
    private boolean f7565q;

    /* renamed from: r */
    private long f7566r;

    /* renamed from: s */
    private long f7567s;

    /* renamed from: t */
    private long f7568t;

    /* renamed from: u */
    private long f7569u;

    /* renamed from: v */
    private int f7570v;

    /* renamed from: w */
    private int f7571w;

    /* renamed from: x */
    private long f7572x;

    /* renamed from: y */
    private long f7573y;

    /* renamed from: z */
    private long f7574z;

    /* renamed from: c.i.a.a.c2.v$a */
    /* loaded from: classes.dex */
    public interface AbstractC1715a {
        /* renamed from: a */
        void mo7303a(long j);

        /* renamed from: b */
        void mo7304b(int i, long j);

        /* renamed from: c */
        void mo7305c(long j);

        /* renamed from: d */
        void mo7306d(long j, long j2, long j3, long j4);

        /* renamed from: e */
        void mo7307e(long j, long j2, long j3, long j4);
    }

    public C1714v(AbstractC1715a abstractC1715a) {
        this.f7549a = (AbstractC1715a) C2427f.m11766e(abstractC1715a);
        if (C2458p0.f10466a >= 18) {
            try {
                this.f7562n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f7550b = new long[10];
    }

    /* renamed from: a */
    private boolean m8231a() {
        return this.f7556h && ((AudioTrack) C2427f.m11766e(this.f7551c)).getPlayState() == 2 && m8233f() == 0;
    }

    /* renamed from: b */
    private long m8232b(long j) {
        return (j * 1000000) / this.f7555g;
    }

    /* renamed from: f */
    private long m8233f() {
        AudioTrack audioTrack = (AudioTrack) C2427f.m11766e(this.f7551c);
        if (this.f7572x != -9223372036854775807L) {
            return Math.min(this.f7543A, this.f7574z + ((((SystemClock.elapsedRealtime() * 1000) - this.f7572x) * this.f7555g) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = 4294967295L & audioTrack.getPlaybackHeadPosition();
        if (this.f7556h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f7569u = this.f7567s;
            }
            playbackHeadPosition += this.f7569u;
        }
        if (C2458p0.f10466a <= 29) {
            if (playbackHeadPosition == 0 && this.f7567s > 0 && playState == 3) {
                if (this.f7573y == -9223372036854775807L) {
                    this.f7573y = SystemClock.elapsedRealtime();
                }
                return this.f7567s;
            }
            this.f7573y = -9223372036854775807L;
        }
        if (this.f7567s > playbackHeadPosition) {
            this.f7568t++;
        }
        this.f7567s = playbackHeadPosition;
        return playbackHeadPosition + (this.f7568t << 32);
    }

    /* renamed from: g */
    private long m8234g() {
        return m8232b(m8233f());
    }

    /* renamed from: m */
    private void m8235m(long j, long j2) {
        C1712u c1712u = (C1712u) C2427f.m11766e(this.f7554f);
        if (!c1712u.mo7284e(j)) {
            return;
        }
        long mo7282c = c1712u.mo7282c();
        long mo7281b = c1712u.mo7281b();
        if (Math.abs(mo7282c - j) > 5000000) {
            this.f7549a.mo7307e(mo7281b, mo7282c, j, j2);
        } else if (Math.abs(m8232b(mo7281b) - j2) <= 5000000) {
            c1712u.mo7280a();
            return;
        } else {
            this.f7549a.mo7306d(mo7281b, mo7282c, j, j2);
        }
        c1712u.mo7285f();
    }

    /* renamed from: n */
    private void m8236n() {
        long m8234g = m8234g();
        if (m8234g == 0) {
            return;
        }
        long nanoTime = System.nanoTime() / 1000;
        if (nanoTime - this.f7561m >= 30000) {
            long[] jArr = this.f7550b;
            int i = this.f7570v;
            jArr[i] = m8234g - nanoTime;
            this.f7570v = (i + 1) % 10;
            int i2 = this.f7571w;
            if (i2 < 10) {
                this.f7571w = i2 + 1;
            }
            this.f7561m = nanoTime;
            this.f7560l = 0L;
            int i3 = 0;
            while (true) {
                int i4 = this.f7571w;
                if (i3 >= i4) {
                    break;
                }
                this.f7560l += this.f7550b[i3] / i4;
                i3++;
            }
        }
        if (this.f7556h) {
            return;
        }
        m8235m(nanoTime, m8234g);
        m8237o(nanoTime);
    }

    /* renamed from: o */
    private void m8237o(long j) {
        Method method;
        if (!this.f7565q || (method = this.f7562n) == null || j - this.f7566r < 500000) {
            return;
        }
        try {
            long intValue = (((Integer) C2458p0.m11962i((Integer) method.invoke(C2427f.m11766e(this.f7551c), new Object[0]))).intValue() * 1000) - this.f7557i;
            this.f7563o = intValue;
            long max = Math.max(intValue, 0L);
            this.f7563o = max;
            if (max > 5000000) {
                this.f7549a.mo7305c(max);
                this.f7563o = 0L;
            }
        } catch (Exception unused) {
            this.f7562n = null;
        }
        this.f7566r = j;
    }

    /* renamed from: p */
    private static boolean m8238p(int i) {
        return C2458p0.f10466a < 23 && (i == 5 || i == 6);
    }

    /* renamed from: s */
    private void m8239s() {
        this.f7560l = 0L;
        this.f7571w = 0;
        this.f7570v = 0;
        this.f7561m = 0L;
        this.f7545C = 0L;
        this.f7548F = 0L;
        this.f7559k = false;
    }

    /* renamed from: c */
    public int mo7290c(long j) {
        return this.f7553e - ((int) (j - (m8233f() * this.f7552d)));
    }

    /* renamed from: d */
    public long mo7291d(boolean z) {
        long m8234g;
        if (((AudioTrack) C2427f.m11766e(this.f7551c)).getPlayState() == 3) {
            m8236n();
        }
        long nanoTime = System.nanoTime() / 1000;
        C1712u c1712u = (C1712u) C2427f.m11766e(this.f7554f);
        boolean mo7283d = c1712u.mo7283d();
        if (mo7283d) {
            m8234g = m8232b(c1712u.mo7281b()) + C2458p0.m11934U(nanoTime - c1712u.mo7282c(), this.f7558j);
        } else {
            m8234g = this.f7571w == 0 ? m8234g() : this.f7560l + nanoTime;
            if (!z) {
                m8234g = Math.max(0L, m8234g - this.f7563o);
            }
        }
        if (this.f7546D != mo7283d) {
            this.f7548F = this.f7545C;
            this.f7547E = this.f7544B;
        }
        long j = nanoTime - this.f7548F;
        if (j < 1000000) {
            long j2 = (j * 1000) / 1000000;
            m8234g = ((m8234g * j2) + ((1000 - j2) * (this.f7547E + C2458p0.m11934U(j, this.f7558j)))) / 1000;
        }
        if (!this.f7559k) {
            long j3 = this.f7544B;
            if (m8234g > j3) {
                this.f7559k = true;
                this.f7549a.mo7303a(System.currentTimeMillis() - C1838i0.m8818d(C2458p0.m11949b0(C1838i0.m8818d(m8234g - j3), this.f7558j)));
            }
        }
        this.f7545C = nanoTime;
        this.f7544B = m8234g;
        this.f7546D = mo7283d;
        return m8234g;
    }

    /* renamed from: e */
    public long mo7292e(long j) {
        return C1838i0.m8818d(m8232b(j - m8233f()));
    }

    /* renamed from: h */
    public void mo7293h(long j) {
        this.f7574z = m8233f();
        this.f7572x = SystemClock.elapsedRealtime() * 1000;
        this.f7543A = j;
    }

    /* renamed from: i */
    public boolean mo7294i(long j) {
        return j > m8233f() || m8231a();
    }

    /* renamed from: j */
    public boolean mo7295j() {
        return ((AudioTrack) C2427f.m11766e(this.f7551c)).getPlayState() == 3;
    }

    /* renamed from: k */
    public boolean mo7296k(long j) {
        return this.f7573y != -9223372036854775807L && j > 0 && SystemClock.elapsedRealtime() - this.f7573y >= 200;
    }

    /* renamed from: l */
    public boolean mo7297l(long j) {
        int playState = ((AudioTrack) C2427f.m11766e(this.f7551c)).getPlayState();
        if (this.f7556h) {
            if (playState == 2) {
                this.f7564p = false;
                return false;
            } else if (playState == 1 && m8233f() == 0) {
                return false;
            }
        }
        boolean z = this.f7564p;
        boolean mo7294i = mo7294i(j);
        this.f7564p = mo7294i;
        if (z && !mo7294i && playState != 1) {
            this.f7549a.mo7304b(this.f7553e, C1838i0.m8818d(this.f7557i));
        }
        return true;
    }

    /* renamed from: q */
    public boolean mo7298q() {
        m8239s();
        if (this.f7572x == -9223372036854775807L) {
            ((C1712u) C2427f.m11766e(this.f7554f)).mo7286g();
            return true;
        }
        return false;
    }

    /* renamed from: r */
    public void mo7299r() {
        m8239s();
        this.f7551c = null;
        this.f7554f = null;
    }

    /* renamed from: t */
    public void mo7300t(AudioTrack audioTrack, boolean z, int i, int i2, int i3) {
        this.f7551c = audioTrack;
        this.f7552d = i2;
        this.f7553e = i3;
        this.f7554f = new C1712u(audioTrack);
        this.f7555g = audioTrack.getSampleRate();
        this.f7556h = z && m8238p(i);
        boolean m11977p0 = C2458p0.m11977p0(i);
        this.f7565q = m11977p0;
        this.f7557i = m11977p0 ? m8232b(i3 / i2) : -9223372036854775807L;
        this.f7567s = 0L;
        this.f7568t = 0L;
        this.f7569u = 0L;
        this.f7564p = false;
        this.f7572x = -9223372036854775807L;
        this.f7573y = -9223372036854775807L;
        this.f7566r = 0L;
        this.f7563o = 0L;
        this.f7558j = 1.0f;
    }

    /* renamed from: u */
    public void mo7301u(float f) {
        this.f7558j = f;
        C1712u c1712u = this.f7554f;
        if (c1712u != null) {
            c1712u.mo7286g();
        }
    }

    /* renamed from: v */
    public void mo7302v() {
        ((C1712u) C2427f.m11766e(this.f7554f)).mo7286g();
    }
}

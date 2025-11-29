package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import java.lang.reflect.Method;

/* renamed from: com.google.android.exoplayer2.audio.g */
/* loaded from: classes4.dex */
final class C5992g {

    /* renamed from: a */
    private static final int f17465a = 1;

    /* renamed from: b */
    private static final int f17466b = 2;

    /* renamed from: c */
    private static final int f17467c = 3;

    /* renamed from: d */
    private static final long f17468d = 5000000;

    /* renamed from: e */
    private static final long f17469e = 5000000;

    /* renamed from: f */
    private static final long f17470f = 200;

    /* renamed from: g */
    private static final int f17471g = 10;

    /* renamed from: h */
    private static final int f17472h = 30000;

    /* renamed from: i */
    private static final int f17473i = 500000;

    /* renamed from: A */
    private long f17474A;

    /* renamed from: B */
    private long f17475B;

    /* renamed from: C */
    private int f17476C;

    /* renamed from: D */
    private int f17477D;

    /* renamed from: E */
    private long f17478E;

    /* renamed from: F */
    private long f17479F;

    /* renamed from: G */
    private long f17480G;

    /* renamed from: H */
    private long f17481H;

    /* renamed from: j */
    private final AbstractC5993a f17482j;

    /* renamed from: k */
    private final long[] f17483k;

    /* renamed from: l */
    private AudioTrack f17484l;

    /* renamed from: m */
    private int f17485m;

    /* renamed from: n */
    private int f17486n;

    /* renamed from: o */
    private C5990f f17487o;

    /* renamed from: p */
    private int f17488p;

    /* renamed from: q */
    private boolean f17489q;

    /* renamed from: r */
    private long f17490r;

    /* renamed from: s */
    private long f17491s;

    /* renamed from: t */
    private long f17492t;

    /* renamed from: u */
    private Method f17493u;

    /* renamed from: v */
    private long f17494v;

    /* renamed from: w */
    private boolean f17495w;

    /* renamed from: x */
    private boolean f17496x;

    /* renamed from: y */
    private long f17497y;

    /* renamed from: z */
    private long f17498z;

    /* renamed from: com.google.android.exoplayer2.audio.g$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5993a {
        /* renamed from: a */
        void mo50880a(int i, long j);

        /* renamed from: a */
        void mo50879a(long j);

        /* renamed from: a */
        void mo50878a(long j, long j2, long j3, long j4);

        /* renamed from: b */
        void mo50877b(long j, long j2, long j3, long j4);
    }

    public C5992g(AbstractC5993a aVar) {
        this.f17482j = (AbstractC5993a) C6808a.m47828a(aVar);
        if (C6812ad.f22479a >= 18) {
            try {
                this.f17493u = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f17483k = new long[10];
    }

    /* renamed from: a */
    public void m50896a(AudioTrack audioTrack, int i, int i2, int i3) {
        this.f17484l = audioTrack;
        this.f17485m = i2;
        this.f17486n = i3;
        this.f17487o = new C5990f(audioTrack);
        this.f17488p = audioTrack.getSampleRate();
        this.f17489q = m50899a(i);
        this.f17496x = C6812ad.m47745c(i);
        this.f17490r = this.f17496x ? m50883g(i3 / i2) : -9223372036854775807L;
        this.f17498z = 0L;
        this.f17474A = 0L;
        this.f17475B = 0L;
        this.f17495w = false;
        this.f17478E = C6011c.f17743b;
        this.f17479F = C6011c.f17743b;
        this.f17494v = 0L;
    }

    /* renamed from: a */
    public long m50895a(boolean z) {
        long j;
        if (this.f17484l.getPlayState() == 3) {
            m50888e();
        }
        long nanoTime = System.nanoTime() / 1000;
        if (this.f17487o.m50908c()) {
            long g = m50883g(this.f17487o.m50904g());
            return !this.f17487o.m50907d() ? g : g + (nanoTime - this.f17487o.m50905f());
        }
        if (this.f17477D == 0) {
            j = m50882h();
        } else {
            j = nanoTime + this.f17491s;
        }
        return !z ? j - this.f17494v : j;
    }

    /* renamed from: a */
    public void m50900a() {
        this.f17487o.m50906e();
    }

    /* renamed from: b */
    public boolean m50894b() {
        return this.f17484l.getPlayState() == 3;
    }

    /* renamed from: a */
    public boolean m50898a(long j) {
        AbstractC5993a aVar;
        int playState = this.f17484l.getPlayState();
        if (this.f17489q) {
            if (playState == 2) {
                this.f17495w = false;
                return false;
            } else if (playState == 1 && m50881i() == 0) {
                return false;
            }
        }
        boolean z = this.f17495w;
        this.f17495w = m50887e(j);
        if (z && !this.f17495w && playState != 1 && (aVar = this.f17482j) != null) {
            aVar.mo50880a(this.f17486n, C6011c.m50783a(this.f17490r));
        }
        return true;
    }

    /* renamed from: b */
    public int m50893b(long j) {
        return this.f17486n - ((int) (j - (m50881i() * this.f17485m)));
    }

    /* renamed from: c */
    public boolean m50891c(long j) {
        return this.f17479F != C6011c.f17743b && j > 0 && SystemClock.elapsedRealtime() - this.f17479F >= f17470f;
    }

    /* renamed from: d */
    public void m50889d(long j) {
        this.f17480G = m50881i();
        this.f17478E = SystemClock.elapsedRealtime() * 1000;
        this.f17481H = j;
    }

    /* renamed from: e */
    public boolean m50887e(long j) {
        return j > m50881i() || m50884g();
    }

    /* renamed from: c */
    public boolean m50892c() {
        m50886f();
        if (this.f17478E != C6011c.f17743b) {
            return false;
        }
        this.f17487o.m50906e();
        return true;
    }

    /* renamed from: d */
    public void m50890d() {
        m50886f();
        this.f17484l = null;
        this.f17487o = null;
    }

    /* renamed from: e */
    private void m50888e() {
        long h = m50882h();
        if (h != 0) {
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - this.f17492t >= 30000) {
                long[] jArr = this.f17483k;
                int i = this.f17476C;
                jArr[i] = h - nanoTime;
                this.f17476C = (i + 1) % 10;
                int i2 = this.f17477D;
                if (i2 < 10) {
                    this.f17477D = i2 + 1;
                }
                this.f17492t = nanoTime;
                this.f17491s = 0L;
                int i3 = 0;
                while (true) {
                    int i4 = this.f17477D;
                    if (i3 >= i4) {
                        break;
                    }
                    this.f17491s += this.f17483k[i3] / i4;
                    i3++;
                }
            }
            if (!this.f17489q) {
                m50897a(nanoTime, h);
                m50885f(nanoTime);
            }
        }
    }

    /* renamed from: a */
    private void m50897a(long j, long j2) {
        if (this.f17487o.m50910a(j)) {
            long f = this.f17487o.m50905f();
            long g = this.f17487o.m50904g();
            if (Math.abs(f - j) > 5000000) {
                this.f17482j.mo50877b(g, f, j, j2);
                this.f17487o.m50912a();
            } else if (Math.abs(m50883g(g) - j2) > 5000000) {
                this.f17482j.mo50878a(g, f, j, j2);
                this.f17487o.m50912a();
            } else {
                this.f17487o.m50909b();
            }
        }
    }

    /* renamed from: f */
    private void m50885f(long j) {
        Method method;
        if (this.f17496x && (method = this.f17493u) != null && j - this.f17497y >= 500000) {
            try {
                this.f17494v = (((Integer) method.invoke(this.f17484l, null)).intValue() * 1000) - this.f17490r;
                this.f17494v = Math.max(this.f17494v, 0L);
                if (this.f17494v > 5000000) {
                    this.f17482j.mo50879a(this.f17494v);
                    this.f17494v = 0L;
                }
            } catch (Exception unused) {
                this.f17493u = null;
            }
            this.f17497y = j;
        }
    }

    /* renamed from: g */
    private long m50883g(long j) {
        return (j * 1000000) / this.f17488p;
    }

    /* renamed from: f */
    private void m50886f() {
        this.f17491s = 0L;
        this.f17477D = 0;
        this.f17476C = 0;
        this.f17492t = 0L;
    }

    /* renamed from: g */
    private boolean m50884g() {
        return this.f17489q && this.f17484l.getPlayState() == 2 && m50881i() == 0;
    }

    /* renamed from: a */
    private static boolean m50899a(int i) {
        return C6812ad.f22479a < 23 && (i == 5 || i == 6);
    }

    /* renamed from: h */
    private long m50882h() {
        return m50883g(m50881i());
    }

    /* renamed from: i */
    private long m50881i() {
        if (this.f17478E != C6011c.f17743b) {
            return Math.min(this.f17481H, this.f17480G + ((((SystemClock.elapsedRealtime() * 1000) - this.f17478E) * this.f17488p) / 1000000));
        }
        int playState = this.f17484l.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = 4294967295L & this.f17484l.getPlaybackHeadPosition();
        if (this.f17489q) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f17475B = this.f17498z;
            }
            playbackHeadPosition += this.f17475B;
        }
        if (C6812ad.f22479a <= 28) {
            if (playbackHeadPosition == 0 && this.f17498z > 0 && playState == 3) {
                if (this.f17479F == C6011c.f17743b) {
                    this.f17479F = SystemClock.elapsedRealtime();
                }
                return this.f17498z;
            }
            this.f17479F = C6011c.f17743b;
        }
        if (this.f17498z > playbackHeadPosition) {
            this.f17474A++;
        }
        this.f17498z = playbackHeadPosition;
        return playbackHeadPosition + (this.f17474A << 32);
    }
}

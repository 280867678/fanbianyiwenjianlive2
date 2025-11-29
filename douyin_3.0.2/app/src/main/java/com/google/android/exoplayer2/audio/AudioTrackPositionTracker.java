package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import java.lang.reflect.Method;

/* renamed from: com.google.android.exoplayer2.audio.f */
/* loaded from: classes.dex */
final class AudioTrackPositionTracker {

    /* renamed from: a */
    private static final int f13456a = 1;

    /* renamed from: b */
    private static final int f13457b = 2;

    /* renamed from: c */
    private static final int f13458c = 3;

    /* renamed from: d */
    private static final long f13459d = 5000000;

    /* renamed from: e */
    private static final long f13460e = 5000000;

    /* renamed from: f */
    private static final long f13461f = 200;

    /* renamed from: g */
    private static final int f13462g = 10;

    /* renamed from: h */
    private static final int f13463h = 30000;

    /* renamed from: i */
    private static final int f13464i = 500000;

    /* renamed from: A */
    private long f13465A;

    /* renamed from: B */
    private long f13466B;

    /* renamed from: C */
    private int f13467C;

    /* renamed from: D */
    private int f13468D;

    /* renamed from: E */
    private long f13469E;

    /* renamed from: F */
    private long f13470F;

    /* renamed from: G */
    private long f13471G;

    /* renamed from: H */
    private long f13472H;

    /* renamed from: j */
    private final AbstractC2102a f13473j;

    /* renamed from: k */
    private final long[] f13474k;

    /* renamed from: l */
    private AudioTrack f13475l;

    /* renamed from: m */
    private int f13476m;

    /* renamed from: n */
    private int f13477n;

    /* renamed from: o */
    private AudioTimestampPoller f13478o;

    /* renamed from: p */
    private int f13479p;

    /* renamed from: q */
    private boolean f13480q;

    /* renamed from: r */
    private long f13481r;

    /* renamed from: s */
    private long f13482s;

    /* renamed from: t */
    private long f13483t;

    /* renamed from: u */
    private Method f13484u;

    /* renamed from: v */
    private long f13485v;

    /* renamed from: w */
    private boolean f13486w;

    /* renamed from: x */
    private boolean f13487x;

    /* renamed from: y */
    private long f13488y;

    /* renamed from: z */
    private long f13489z;

    /* compiled from: AudioTrackPositionTracker.java */
    /* renamed from: com.google.android.exoplayer2.audio.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC2102a {
        /* renamed from: a */
        void mo23514a(int i, long j);

        /* renamed from: a */
        void mo23513a(long j);

        /* renamed from: a */
        void mo23512a(long j, long j2, long j3, long j4);

        /* renamed from: b */
        void mo23511b(long j, long j2, long j3, long j4);
    }

    public AudioTrackPositionTracker(AbstractC2102a aVar) {
        this.f13473j = (AbstractC2102a) Assertions.m20406a(aVar);
        if (C2493ab.f18334a >= 18) {
            try {
                this.f13484u = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f13474k = new long[10];
    }

    /* renamed from: a */
    public void m23530a(AudioTrack audioTrack, int i, int i2, int i3) {
        this.f13475l = audioTrack;
        this.f13476m = i2;
        this.f13477n = i3;
        this.f13478o = new AudioTimestampPoller(audioTrack);
        this.f13479p = audioTrack.getSampleRate();
        this.f13480q = m23533a(i);
        this.f13487x = C2493ab.m20337c(i);
        this.f13481r = this.f13487x ? m23517g(i3 / i2) : -9223372036854775807L;
        this.f13489z = 0L;
        this.f13465A = 0L;
        this.f13466B = 0L;
        this.f13486w = false;
        this.f13469E = C2061C.f13111b;
        this.f13470F = C2061C.f13111b;
        this.f13485v = 0L;
    }

    /* renamed from: a */
    public long m23529a(boolean z) {
        long j;
        if (this.f13475l.getPlayState() == 3) {
            m23522e();
        }
        long nanoTime = System.nanoTime() / 1000;
        if (this.f13478o.m23542c()) {
            long g = m23517g(this.f13478o.m23538g());
            return !this.f13478o.m23541d() ? g : g + (nanoTime - this.f13478o.m23539f());
        }
        if (this.f13468D == 0) {
            j = m23516h();
        } else {
            j = nanoTime + this.f13482s;
        }
        return !z ? j - this.f13485v : j;
    }

    /* renamed from: a */
    public void m23534a() {
        this.f13478o.m23540e();
    }

    /* renamed from: b */
    public boolean m23528b() {
        return this.f13475l.getPlayState() == 3;
    }

    /* renamed from: a */
    public boolean m23532a(long j) {
        AbstractC2102a aVar;
        int playState = this.f13475l.getPlayState();
        if (this.f13480q) {
            if (playState == 2) {
                this.f13486w = false;
                return false;
            } else if (playState == 1 && m23515i() == 0) {
                return false;
            }
        }
        boolean z = this.f13486w;
        this.f13486w = m23521e(j);
        if (z && !this.f13486w && playState != 1 && (aVar = this.f13473j) != null) {
            aVar.mo23514a(this.f13477n, C2061C.m23806a(this.f13481r));
        }
        return true;
    }

    /* renamed from: b */
    public int m23527b(long j) {
        return this.f13477n - ((int) (j - (m23515i() * this.f13476m)));
    }

    /* renamed from: c */
    public boolean m23525c(long j) {
        return this.f13470F != C2061C.f13111b && j > 0 && SystemClock.elapsedRealtime() - this.f13470F >= f13461f;
    }

    /* renamed from: d */
    public void m23523d(long j) {
        this.f13471G = m23515i();
        this.f13469E = SystemClock.elapsedRealtime() * 1000;
        this.f13472H = j;
    }

    /* renamed from: e */
    public boolean m23521e(long j) {
        return j > m23515i() || m23518g();
    }

    /* renamed from: c */
    public boolean m23526c() {
        m23520f();
        if (this.f13469E != C2061C.f13111b) {
            return false;
        }
        this.f13478o.m23540e();
        return true;
    }

    /* renamed from: d */
    public void m23524d() {
        m23520f();
        this.f13475l = null;
        this.f13478o = null;
    }

    /* renamed from: e */
    private void m23522e() {
        long h = m23516h();
        if (h != 0) {
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - this.f13483t >= 30000) {
                long[] jArr = this.f13474k;
                int i = this.f13467C;
                jArr[i] = h - nanoTime;
                this.f13467C = (i + 1) % 10;
                int i2 = this.f13468D;
                if (i2 < 10) {
                    this.f13468D = i2 + 1;
                }
                this.f13483t = nanoTime;
                this.f13482s = 0L;
                int i3 = 0;
                while (true) {
                    int i4 = this.f13468D;
                    if (i3 >= i4) {
                        break;
                    }
                    this.f13482s += this.f13474k[i3] / i4;
                    i3++;
                }
            }
            if (!this.f13480q) {
                m23531a(nanoTime, h);
                m23519f(nanoTime);
            }
        }
    }

    /* renamed from: a */
    private void m23531a(long j, long j2) {
        if (this.f13478o.m23544a(j)) {
            long f = this.f13478o.m23539f();
            long g = this.f13478o.m23538g();
            if (Math.abs(f - j) > 5000000) {
                this.f13473j.mo23511b(g, f, j, j2);
                this.f13478o.m23546a();
            } else if (Math.abs(m23517g(g) - j2) > 5000000) {
                this.f13473j.mo23512a(g, f, j, j2);
                this.f13478o.m23546a();
            } else {
                this.f13478o.m23543b();
            }
        }
    }

    /* renamed from: f */
    private void m23519f(long j) {
        Method method;
        if (this.f13487x && (method = this.f13484u) != null && j - this.f13488y >= 500000) {
            try {
                this.f13485v = (((Integer) method.invoke(this.f13475l, null)).intValue() * 1000) - this.f13481r;
                this.f13485v = Math.max(this.f13485v, 0L);
                if (this.f13485v > 5000000) {
                    this.f13473j.mo23513a(this.f13485v);
                    this.f13485v = 0L;
                }
            } catch (Exception unused) {
                this.f13484u = null;
            }
            this.f13488y = j;
        }
    }

    /* renamed from: g */
    private long m23517g(long j) {
        return (j * 1000000) / this.f13479p;
    }

    /* renamed from: f */
    private void m23520f() {
        this.f13482s = 0L;
        this.f13468D = 0;
        this.f13467C = 0;
        this.f13483t = 0L;
    }

    /* renamed from: g */
    private boolean m23518g() {
        return this.f13480q && this.f13475l.getPlayState() == 2 && m23515i() == 0;
    }

    /* renamed from: a */
    private static boolean m23533a(int i) {
        return C2493ab.f18334a < 23 && (i == 5 || i == 6);
    }

    /* renamed from: h */
    private long m23516h() {
        return m23517g(m23515i());
    }

    /* renamed from: i */
    private long m23515i() {
        if (this.f13469E != C2061C.f13111b) {
            return Math.min(this.f13472H, this.f13471G + ((((SystemClock.elapsedRealtime() * 1000) - this.f13469E) * this.f13479p) / 1000000));
        }
        int playState = this.f13475l.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = 4294967295L & this.f13475l.getPlaybackHeadPosition();
        if (this.f13480q) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f13466B = this.f13489z;
            }
            playbackHeadPosition += this.f13466B;
        }
        if (C2493ab.f18334a <= 28) {
            if (playbackHeadPosition == 0 && this.f13489z > 0 && playState == 3) {
                if (this.f13470F == C2061C.f13111b) {
                    this.f13470F = SystemClock.elapsedRealtime();
                }
                return this.f13489z;
            }
            this.f13470F = C2061C.f13111b;
        }
        if (this.f13489z > playbackHeadPosition) {
            this.f13465A++;
        }
        this.f13489z = playbackHeadPosition;
        return playbackHeadPosition + (this.f13465A << 32);
    }
}

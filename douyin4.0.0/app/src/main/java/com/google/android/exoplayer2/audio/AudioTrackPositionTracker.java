package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import java.lang.reflect.Method;

/* renamed from: com.google.android.exoplayer2.audio.f */
/* loaded from: classes.dex */
final class AudioTrackPositionTracker {

    /* renamed from: a */
    private static final int f15482a = 1;

    /* renamed from: b */
    private static final int f15483b = 2;

    /* renamed from: c */
    private static final int f15484c = 3;

    /* renamed from: d */
    private static final long f15485d = 5000000;

    /* renamed from: e */
    private static final long f15486e = 5000000;

    /* renamed from: f */
    private static final long f15487f = 200;

    /* renamed from: g */
    private static final int f15488g = 10;

    /* renamed from: h */
    private static final int f15489h = 30000;

    /* renamed from: i */
    private static final int f15490i = 500000;

    /* renamed from: A */
    private long f15491A;

    /* renamed from: B */
    private long f15492B;

    /* renamed from: C */
    private int f15493C;

    /* renamed from: D */
    private int f15494D;

    /* renamed from: E */
    private long f15495E;

    /* renamed from: F */
    private long f15496F;

    /* renamed from: G */
    private long f15497G;

    /* renamed from: H */
    private long f15498H;

    /* renamed from: j */
    private final AbstractC2464a f15499j;

    /* renamed from: k */
    private final long[] f15500k;

    /* renamed from: l */
    private AudioTrack f15501l;

    /* renamed from: m */
    private int f15502m;

    /* renamed from: n */
    private int f15503n;

    /* renamed from: o */
    private AudioTimestampPoller f15504o;

    /* renamed from: p */
    private int f15505p;

    /* renamed from: q */
    private boolean f15506q;

    /* renamed from: r */
    private long f15507r;

    /* renamed from: s */
    private long f15508s;

    /* renamed from: t */
    private long f15509t;

    /* renamed from: u */
    private Method f15510u;

    /* renamed from: v */
    private long f15511v;

    /* renamed from: w */
    private boolean f15512w;

    /* renamed from: x */
    private boolean f15513x;

    /* renamed from: y */
    private long f15514y;

    /* renamed from: z */
    private long f15515z;

    /* compiled from: AudioTrackPositionTracker.java */
    /* renamed from: com.google.android.exoplayer2.audio.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC2464a {
        /* renamed from: a */
        void mo26099a(int i, long j);

        /* renamed from: a */
        void mo26098a(long j);

        /* renamed from: a */
        void mo26097a(long j, long j2, long j3, long j4);

        /* renamed from: b */
        void mo26096b(long j, long j2, long j3, long j4);
    }

    public AudioTrackPositionTracker(AbstractC2464a aVar) {
        this.f15499j = (AbstractC2464a) Assertions.m22991a(aVar);
        if (C2855ab.f20360a >= 18) {
            try {
                this.f15510u = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f15500k = new long[10];
    }

    /* renamed from: a */
    public void m26115a(AudioTrack audioTrack, int i, int i2, int i3) {
        this.f15501l = audioTrack;
        this.f15502m = i2;
        this.f15503n = i3;
        this.f15504o = new AudioTimestampPoller(audioTrack);
        this.f15505p = audioTrack.getSampleRate();
        this.f15506q = m26118a(i);
        this.f15513x = C2855ab.m22922c(i);
        this.f15507r = this.f15513x ? m26102g(i3 / i2) : -9223372036854775807L;
        this.f15515z = 0L;
        this.f15491A = 0L;
        this.f15492B = 0L;
        this.f15512w = false;
        this.f15495E = C2423C.f15137b;
        this.f15496F = C2423C.f15137b;
        this.f15511v = 0L;
    }

    /* renamed from: a */
    public long m26114a(boolean z) {
        long j;
        if (this.f15501l.getPlayState() == 3) {
            m26107e();
        }
        long nanoTime = System.nanoTime() / 1000;
        if (this.f15504o.m26127c()) {
            long g = m26102g(this.f15504o.m26123g());
            return !this.f15504o.m26126d() ? g : g + (nanoTime - this.f15504o.m26124f());
        }
        if (this.f15494D == 0) {
            j = m26101h();
        } else {
            j = nanoTime + this.f15508s;
        }
        return !z ? j - this.f15511v : j;
    }

    /* renamed from: a */
    public void m26119a() {
        this.f15504o.m26125e();
    }

    /* renamed from: b */
    public boolean m26113b() {
        return this.f15501l.getPlayState() == 3;
    }

    /* renamed from: a */
    public boolean m26117a(long j) {
        AbstractC2464a aVar;
        int playState = this.f15501l.getPlayState();
        if (this.f15506q) {
            if (playState == 2) {
                this.f15512w = false;
                return false;
            } else if (playState == 1 && m26100i() == 0) {
                return false;
            }
        }
        boolean z = this.f15512w;
        this.f15512w = m26106e(j);
        if (z && !this.f15512w && playState != 1 && (aVar = this.f15499j) != null) {
            aVar.mo26099a(this.f15503n, C2423C.m26391a(this.f15507r));
        }
        return true;
    }

    /* renamed from: b */
    public int m26112b(long j) {
        return this.f15503n - ((int) (j - (m26100i() * this.f15502m)));
    }

    /* renamed from: c */
    public boolean m26110c(long j) {
        return this.f15496F != C2423C.f15137b && j > 0 && SystemClock.elapsedRealtime() - this.f15496F >= f15487f;
    }

    /* renamed from: d */
    public void m26108d(long j) {
        this.f15497G = m26100i();
        this.f15495E = SystemClock.elapsedRealtime() * 1000;
        this.f15498H = j;
    }

    /* renamed from: e */
    public boolean m26106e(long j) {
        return j > m26100i() || m26103g();
    }

    /* renamed from: c */
    public boolean m26111c() {
        m26105f();
        if (this.f15495E != C2423C.f15137b) {
            return false;
        }
        this.f15504o.m26125e();
        return true;
    }

    /* renamed from: d */
    public void m26109d() {
        m26105f();
        this.f15501l = null;
        this.f15504o = null;
    }

    /* renamed from: e */
    private void m26107e() {
        long h = m26101h();
        if (h != 0) {
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - this.f15509t >= 30000) {
                long[] jArr = this.f15500k;
                int i = this.f15493C;
                jArr[i] = h - nanoTime;
                this.f15493C = (i + 1) % 10;
                int i2 = this.f15494D;
                if (i2 < 10) {
                    this.f15494D = i2 + 1;
                }
                this.f15509t = nanoTime;
                this.f15508s = 0L;
                int i3 = 0;
                while (true) {
                    int i4 = this.f15494D;
                    if (i3 >= i4) {
                        break;
                    }
                    this.f15508s += this.f15500k[i3] / i4;
                    i3++;
                }
            }
            if (!this.f15506q) {
                m26116a(nanoTime, h);
                m26104f(nanoTime);
            }
        }
    }

    /* renamed from: a */
    private void m26116a(long j, long j2) {
        if (this.f15504o.m26129a(j)) {
            long f = this.f15504o.m26124f();
            long g = this.f15504o.m26123g();
            if (Math.abs(f - j) > 5000000) {
                this.f15499j.mo26096b(g, f, j, j2);
                this.f15504o.m26131a();
            } else if (Math.abs(m26102g(g) - j2) > 5000000) {
                this.f15499j.mo26097a(g, f, j, j2);
                this.f15504o.m26131a();
            } else {
                this.f15504o.m26128b();
            }
        }
    }

    /* renamed from: f */
    private void m26104f(long j) {
        Method method;
        if (this.f15513x && (method = this.f15510u) != null && j - this.f15514y >= 500000) {
            try {
                this.f15511v = (((Integer) method.invoke(this.f15501l, null)).intValue() * 1000) - this.f15507r;
                this.f15511v = Math.max(this.f15511v, 0L);
                if (this.f15511v > 5000000) {
                    this.f15499j.mo26098a(this.f15511v);
                    this.f15511v = 0L;
                }
            } catch (Exception unused) {
                this.f15510u = null;
            }
            this.f15514y = j;
        }
    }

    /* renamed from: g */
    private long m26102g(long j) {
        return (j * 1000000) / this.f15505p;
    }

    /* renamed from: f */
    private void m26105f() {
        this.f15508s = 0L;
        this.f15494D = 0;
        this.f15493C = 0;
        this.f15509t = 0L;
    }

    /* renamed from: g */
    private boolean m26103g() {
        return this.f15506q && this.f15501l.getPlayState() == 2 && m26100i() == 0;
    }

    /* renamed from: a */
    private static boolean m26118a(int i) {
        return C2855ab.f20360a < 23 && (i == 5 || i == 6);
    }

    /* renamed from: h */
    private long m26101h() {
        return m26102g(m26100i());
    }

    /* renamed from: i */
    private long m26100i() {
        if (this.f15495E != C2423C.f15137b) {
            return Math.min(this.f15498H, this.f15497G + ((((SystemClock.elapsedRealtime() * 1000) - this.f15495E) * this.f15505p) / 1000000));
        }
        int playState = this.f15501l.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = 4294967295L & this.f15501l.getPlaybackHeadPosition();
        if (this.f15506q) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f15492B = this.f15515z;
            }
            playbackHeadPosition += this.f15492B;
        }
        if (C2855ab.f20360a <= 28) {
            if (playbackHeadPosition == 0 && this.f15515z > 0 && playState == 3) {
                if (this.f15496F == C2423C.f15137b) {
                    this.f15496F = SystemClock.elapsedRealtime();
                }
                return this.f15515z;
            }
            this.f15496F = C2423C.f15137b;
        }
        if (this.f15515z > playbackHeadPosition) {
            this.f15491A++;
        }
        this.f15515z = playbackHeadPosition;
        return playbackHeadPosition + (this.f15491A << 32);
    }
}

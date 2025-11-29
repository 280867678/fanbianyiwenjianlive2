package p067e.p170j.p171a.p172a.p174i0;

import android.media.AudioTrack;
import android.os.SystemClock;
import android.support.annotation.Nullable;
import java.lang.reflect.Method;
import p067e.p170j.p171a.p172a.C;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.i0.n */
/* loaded from: classes.dex */
public final class AudioTrackPositionTracker {

    /* renamed from: a */
    public final AbstractC4375a f13509a;

    /* renamed from: b */
    public final long[] f13510b;
    @Nullable

    /* renamed from: c */
    public AudioTrack f13511c;

    /* renamed from: d */
    public int f13512d;

    /* renamed from: e */
    public int f13513e;
    @Nullable

    /* renamed from: f */
    public AudioTimestampPoller f13514f;

    /* renamed from: g */
    public int f13515g;

    /* renamed from: h */
    public boolean f13516h;

    /* renamed from: i */
    public long f13517i;

    /* renamed from: j */
    public long f13518j;

    /* renamed from: k */
    public long f13519k;
    @Nullable

    /* renamed from: l */
    public Method f13520l;

    /* renamed from: m */
    public long f13521m;

    /* renamed from: n */
    public boolean f13522n;

    /* renamed from: o */
    public boolean f13523o;

    /* renamed from: p */
    public long f13524p;

    /* renamed from: q */
    public long f13525q;

    /* renamed from: r */
    public long f13526r;

    /* renamed from: s */
    public long f13527s;

    /* renamed from: t */
    public int f13528t;

    /* renamed from: u */
    public int f13529u;

    /* renamed from: v */
    public long f13530v;

    /* renamed from: w */
    public long f13531w;

    /* renamed from: x */
    public long f13532x;

    /* renamed from: y */
    public long f13533y;

    /* compiled from: AudioTrackPositionTracker.java */
    /* renamed from: e.j.a.a.i0.n$a */
    /* loaded from: classes.dex */
    public interface AbstractC4375a {
        /* renamed from: a */
        void mo8603a(int i, long j);

        /* renamed from: a */
        void mo8602a(long j);

        /* renamed from: a */
        void mo8601a(long j, long j2, long j3, long j4);

        /* renamed from: b */
        void mo8600b(long j, long j2, long j3, long j4);
    }

    public AudioTrackPositionTracker(AbstractC4375a aVar) {
        Assertions.m6345a(aVar);
        this.f13509a = aVar;
        if (C4643i0.f16423a >= 18) {
            try {
                this.f13520l = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f13510b = new long[10];
    }

    /* renamed from: a */
    public void m8619a(AudioTrack audioTrack, int i, int i2, int i3) {
        this.f13511c = audioTrack;
        this.f13512d = i2;
        this.f13513e = i3;
        this.f13514f = new AudioTimestampPoller(audioTrack);
        this.f13515g = audioTrack.getSampleRate();
        this.f13516h = m8622a(i);
        this.f13523o = C4643i0.m6225f(i);
        this.f13517i = this.f13523o ? m8621a(i3 / i2) : -9223372036854775807L;
        this.f13525q = 0L;
        this.f13526r = 0L;
        this.f13527s = 0L;
        this.f13522n = false;
        this.f13530v = -9223372036854775807L;
        this.f13531w = -9223372036854775807L;
        this.f13521m = 0L;
    }

    /* renamed from: b */
    public int m8616b(long j) {
        return this.f13513e - ((int) (j - (m8617b() * this.f13512d)));
    }

    /* renamed from: c */
    public void m8614c(long j) {
        this.f13532x = m8617b();
        this.f13530v = SystemClock.elapsedRealtime() * 1000;
        this.f13533y = j;
    }

    /* renamed from: d */
    public boolean m8613d() {
        AudioTrack audioTrack = this.f13511c;
        Assertions.m6345a(audioTrack);
        return audioTrack.getPlayState() == 3;
    }

    /* renamed from: e */
    public boolean m8610e(long j) {
        return this.f13531w != -9223372036854775807L && j > 0 && SystemClock.elapsedRealtime() - this.f13531w >= 200;
    }

    /* renamed from: f */
    public boolean m8608f(long j) {
        AbstractC4375a aVar;
        AudioTrack audioTrack = this.f13511c;
        Assertions.m6345a(audioTrack);
        int playState = audioTrack.getPlayState();
        if (this.f13516h) {
            if (playState == 2) {
                this.f13522n = false;
                return false;
            } else if (playState == 1 && m8617b() == 0) {
                return false;
            }
        }
        boolean z = this.f13522n;
        this.f13522n = m8612d(j);
        if (z && !this.f13522n && playState != 1 && (aVar = this.f13509a) != null) {
            aVar.mo8603a(this.f13513e, C.m8806b(this.f13517i));
        }
        return true;
    }

    /* renamed from: g */
    public void m8607g() {
        m8605h();
        this.f13511c = null;
        this.f13514f = null;
    }

    /* renamed from: h */
    public final void m8605h() {
        this.f13518j = 0L;
        this.f13529u = 0;
        this.f13528t = 0;
        this.f13519k = 0L;
    }

    /* renamed from: i */
    public void m8604i() {
        AudioTimestampPoller mVar = this.f13514f;
        Assertions.m6345a(mVar);
        mVar.m8627g();
    }

    /* renamed from: d */
    public boolean m8612d(long j) {
        return j > m8617b() || m8623a();
    }

    /* renamed from: b */
    public final long m8617b() {
        AudioTrack audioTrack = this.f13511c;
        Assertions.m6345a(audioTrack);
        AudioTrack audioTrack2 = audioTrack;
        if (this.f13530v != -9223372036854775807L) {
            return Math.min(this.f13533y, this.f13532x + ((((SystemClock.elapsedRealtime() * 1000) - this.f13530v) * this.f13515g) / 1000000));
        }
        int playState = audioTrack2.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = 4294967295L & audioTrack2.getPlaybackHeadPosition();
        if (this.f13516h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f13527s = this.f13525q;
            }
            playbackHeadPosition += this.f13527s;
        }
        if (C4643i0.f16423a <= 28) {
            if (playbackHeadPosition == 0 && this.f13525q > 0 && playState == 3) {
                if (this.f13531w == -9223372036854775807L) {
                    this.f13531w = SystemClock.elapsedRealtime();
                }
                return this.f13525q;
            }
            this.f13531w = -9223372036854775807L;
        }
        if (this.f13525q > playbackHeadPosition) {
            this.f13526r++;
        }
        this.f13525q = playbackHeadPosition;
        return playbackHeadPosition + (this.f13526r << 32);
    }

    /* renamed from: e */
    public final void m8611e() {
        long c = m8615c();
        if (c != 0) {
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - this.f13519k >= 30000) {
                long[] jArr = this.f13510b;
                int i = this.f13528t;
                jArr[i] = c - nanoTime;
                this.f13528t = (i + 1) % 10;
                int i2 = this.f13529u;
                if (i2 < 10) {
                    this.f13529u = i2 + 1;
                }
                this.f13519k = nanoTime;
                this.f13518j = 0L;
                int i3 = 0;
                while (true) {
                    int i4 = this.f13529u;
                    if (i3 >= i4) {
                        break;
                    }
                    this.f13518j += this.f13510b[i3] / i4;
                    i3++;
                }
            }
            if (!this.f13516h) {
                m8620a(nanoTime, c);
                m8606g(nanoTime);
            }
        }
    }

    /* renamed from: c */
    public final long m8615c() {
        return m8621a(m8617b());
    }

    /* renamed from: g */
    public final void m8606g(long j) {
        Method method;
        if (this.f13523o && (method = this.f13520l) != null && j - this.f13524p >= 500000) {
            try {
                AudioTrack audioTrack = this.f13511c;
                Assertions.m6345a(audioTrack);
                Integer num = (Integer) method.invoke(audioTrack, new Object[0]);
                C4643i0.m6265a(num);
                this.f13521m = (num.intValue() * 1000) - this.f13517i;
                this.f13521m = Math.max(this.f13521m, 0L);
                if (this.f13521m > 5000000) {
                    this.f13509a.mo8602a(this.f13521m);
                    this.f13521m = 0L;
                }
            } catch (Exception unused) {
                this.f13520l = null;
            }
            this.f13524p = j;
        }
    }

    /* renamed from: f */
    public boolean m8609f() {
        m8605h();
        if (this.f13530v != -9223372036854775807L) {
            return false;
        }
        AudioTimestampPoller mVar = this.f13514f;
        Assertions.m6345a(mVar);
        mVar.m8627g();
        return true;
    }

    /* renamed from: a */
    public long m8618a(boolean z) {
        long j;
        AudioTrack audioTrack = this.f13511c;
        Assertions.m6345a(audioTrack);
        if (audioTrack.getPlayState() == 3) {
            m8611e();
        }
        long nanoTime = System.nanoTime() / 1000;
        AudioTimestampPoller mVar = this.f13514f;
        Assertions.m6345a(mVar);
        AudioTimestampPoller mVar2 = mVar;
        if (mVar2.m8630d()) {
            long a = m8621a(mVar2.m8632b());
            return !mVar2.m8629e() ? a : a + (nanoTime - mVar2.m8631c());
        }
        if (this.f13529u == 0) {
            j = m8615c();
        } else {
            j = nanoTime + this.f13518j;
        }
        return !z ? j - this.f13521m : j;
    }

    /* renamed from: a */
    public final void m8620a(long j, long j2) {
        AudioTimestampPoller mVar = this.f13514f;
        Assertions.m6345a(mVar);
        AudioTimestampPoller mVar2 = mVar;
        if (mVar2.m8633a(j)) {
            long c = mVar2.m8631c();
            long b = mVar2.m8632b();
            if (Math.abs(c - j) > 5000000) {
                this.f13509a.mo8600b(b, c, j, j2);
                mVar2.m8628f();
            } else if (Math.abs(m8621a(b) - j2) > 5000000) {
                this.f13509a.mo8601a(b, c, j, j2);
                mVar2.m8628f();
            } else {
                mVar2.m8635a();
            }
        }
    }

    /* renamed from: a */
    public final long m8621a(long j) {
        return (j * 1000000) / this.f13515g;
    }

    /* renamed from: a */
    public final boolean m8623a() {
        if (this.f13516h) {
            AudioTrack audioTrack = this.f13511c;
            Assertions.m6345a(audioTrack);
            if (audioTrack.getPlayState() == 2 && m8617b() == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m8622a(int i) {
        return C4643i0.f16423a < 23 && (i == 5 || i == 6);
    }
}

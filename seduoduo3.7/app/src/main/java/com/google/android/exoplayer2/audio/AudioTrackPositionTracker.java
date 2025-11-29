package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class AudioTrackPositionTracker {

    /* renamed from: A */
    public long f14589A;

    /* renamed from: B */
    public long f14590B;

    /* renamed from: C */
    public long f14591C;

    /* renamed from: D */
    public boolean f14592D;

    /* renamed from: E */
    public long f14593E;

    /* renamed from: F */
    public long f14594F;

    /* renamed from: a */
    public final Listener f14595a;

    /* renamed from: b */
    public final long[] f14596b;
    @Nullable

    /* renamed from: c */
    public AudioTrack f14597c;

    /* renamed from: d */
    public int f14598d;

    /* renamed from: e */
    public int f14599e;
    @Nullable

    /* renamed from: f */
    public AudioTimestampPoller f14600f;

    /* renamed from: g */
    public int f14601g;

    /* renamed from: h */
    public boolean f14602h;

    /* renamed from: i */
    public long f14603i;

    /* renamed from: j */
    public float f14604j;

    /* renamed from: k */
    public boolean f14605k;

    /* renamed from: l */
    public long f14606l;

    /* renamed from: m */
    public long f14607m;
    @Nullable

    /* renamed from: n */
    public Method f14608n;

    /* renamed from: o */
    public long f14609o;

    /* renamed from: p */
    public boolean f14610p;

    /* renamed from: q */
    public boolean f14611q;

    /* renamed from: r */
    public long f14612r;

    /* renamed from: s */
    public long f14613s;

    /* renamed from: t */
    public long f14614t;

    /* renamed from: u */
    public long f14615u;

    /* renamed from: v */
    public int f14616v;

    /* renamed from: w */
    public int f14617w;

    /* renamed from: x */
    public long f14618x;

    /* renamed from: y */
    public long f14619y;

    /* renamed from: z */
    public long f14620z;

    /* loaded from: classes.dex */
    public interface Listener {
        /* renamed from: a */
        void mo29732a(int i, long j);

        /* renamed from: a */
        void mo29731a(long j);

        /* renamed from: a */
        void mo29730a(long j, long j2, long j3, long j4);

        /* renamed from: b */
        void mo29729b(long j);

        /* renamed from: b */
        void mo29728b(long j, long j2, long j3, long j4);
    }

    public AudioTrackPositionTracker(Listener listener) {
        Assertions.m25717a(listener);
        this.f14595a = listener;
        if (Util.f19577a >= 18) {
            try {
                this.f14608n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f14596b = new long[10];
    }

    /* renamed from: a */
    public void m29840a(AudioTrack audioTrack, boolean z, int i, int i2, int i3) {
        this.f14597c = audioTrack;
        this.f14598d = i2;
        this.f14599e = i3;
        this.f14600f = new AudioTimestampPoller(audioTrack);
        this.f14601g = audioTrack.getSampleRate();
        this.f14602h = z && m29843a(i);
        this.f14611q = Util.m25272e(i);
        this.f14603i = this.f14611q ? m29842a(i3 / i2) : -9223372036854775807L;
        this.f14613s = 0L;
        this.f14614t = 0L;
        this.f14615u = 0L;
        this.f14610p = false;
        this.f14618x = -9223372036854775807L;
        this.f14619y = -9223372036854775807L;
        this.f14612r = 0L;
        this.f14609o = 0L;
        this.f14604j = 1.0f;
    }

    /* renamed from: b */
    public int m29837b(long j) {
        return this.f14599e - ((int) (j - (m29838b() * this.f14598d)));
    }

    /* renamed from: c */
    public long m29835c(long j) {
        return C2980C.m30773b(m29842a(j - m29838b()));
    }

    /* renamed from: d */
    public boolean m29834d() {
        AudioTrack audioTrack = this.f14597c;
        Assertions.m25717a(audioTrack);
        return audioTrack.getPlayState() == 3;
    }

    /* renamed from: e */
    public boolean m29831e(long j) {
        return j > m29838b() || m29845a();
    }

    /* renamed from: f */
    public boolean m29829f(long j) {
        return this.f14619y != -9223372036854775807L && j > 0 && SystemClock.elapsedRealtime() - this.f14619y >= 200;
    }

    /* renamed from: g */
    public boolean m29827g(long j) {
        AudioTrack audioTrack = this.f14597c;
        Assertions.m25717a(audioTrack);
        int playState = audioTrack.getPlayState();
        if (this.f14602h) {
            if (playState == 2) {
                this.f14610p = false;
                return false;
            } else if (playState == 1 && m29838b() == 0) {
                return false;
            }
        }
        boolean z = this.f14610p;
        this.f14610p = m29831e(j);
        if (z && !this.f14610p && playState != 1) {
            this.f14595a.mo29732a(this.f14599e, C2980C.m30773b(this.f14603i));
        }
        return true;
    }

    /* renamed from: h */
    public final void m29825h(long j) {
        Method method;
        if (this.f14611q && (method = this.f14608n) != null && j - this.f14612r >= 500000) {
            try {
                AudioTrack audioTrack = this.f14597c;
                Assertions.m25717a(audioTrack);
                Integer num = (Integer) method.invoke(audioTrack, new Object[0]);
                Util.m25335a(num);
                this.f14609o = (num.intValue() * 1000) - this.f14603i;
                this.f14609o = Math.max(this.f14609o, 0L);
                if (this.f14609o > 5000000) {
                    this.f14595a.mo29729b(this.f14609o);
                    this.f14609o = 0L;
                }
            } catch (Exception unused) {
                this.f14608n = null;
            }
            this.f14612r = j;
        }
    }

    /* renamed from: i */
    public void m29824i() {
        AudioTimestampPoller audioTimestampPoller = this.f14600f;
        Assertions.m25717a(audioTimestampPoller);
        audioTimestampPoller.m29849f();
    }

    /* renamed from: c */
    public final long m29836c() {
        return m29842a(m29838b());
    }

    /* renamed from: d */
    public void m29833d(long j) {
        this.f14620z = m29838b();
        this.f14618x = SystemClock.elapsedRealtime() * 1000;
        this.f14589A = j;
    }

    /* renamed from: b */
    public final long m29838b() {
        AudioTrack audioTrack = this.f14597c;
        Assertions.m25717a(audioTrack);
        AudioTrack audioTrack2 = audioTrack;
        if (this.f14618x != -9223372036854775807L) {
            return Math.min(this.f14589A, this.f14620z + ((((SystemClock.elapsedRealtime() * 1000) - this.f14618x) * this.f14601g) / 1000000));
        }
        int playState = audioTrack2.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = 4294967295L & audioTrack2.getPlaybackHeadPosition();
        if (this.f14602h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f14615u = this.f14613s;
            }
            playbackHeadPosition += this.f14615u;
        }
        if (Util.f19577a <= 29) {
            if (playbackHeadPosition == 0 && this.f14613s > 0 && playState == 3) {
                if (this.f14619y == -9223372036854775807L) {
                    this.f14619y = SystemClock.elapsedRealtime();
                }
                return this.f14613s;
            }
            this.f14619y = -9223372036854775807L;
        }
        if (this.f14613s > playbackHeadPosition) {
            this.f14614t++;
        }
        this.f14613s = playbackHeadPosition;
        return playbackHeadPosition + (this.f14614t << 32);
    }

    /* renamed from: e */
    public final void m29832e() {
        long c = m29836c();
        if (c != 0) {
            long nanoTime = System.nanoTime() / 1000;
            if (nanoTime - this.f14607m >= 30000) {
                long[] jArr = this.f14596b;
                int i = this.f14616v;
                jArr[i] = c - nanoTime;
                this.f14616v = (i + 1) % 10;
                int i2 = this.f14617w;
                if (i2 < 10) {
                    this.f14617w = i2 + 1;
                }
                this.f14607m = nanoTime;
                this.f14606l = 0L;
                int i3 = 0;
                while (true) {
                    int i4 = this.f14617w;
                    if (i3 >= i4) {
                        break;
                    }
                    this.f14606l += this.f14596b[i3] / i4;
                    i3++;
                }
            }
            if (!this.f14602h) {
                m29841a(nanoTime, c);
                m29825h(nanoTime);
            }
        }
    }

    /* renamed from: f */
    public boolean m29830f() {
        m29826h();
        if (this.f14618x != -9223372036854775807L) {
            return false;
        }
        AudioTimestampPoller audioTimestampPoller = this.f14600f;
        Assertions.m25717a(audioTimestampPoller);
        audioTimestampPoller.m29849f();
        return true;
    }

    /* renamed from: g */
    public void m29828g() {
        m29826h();
        this.f14597c = null;
        this.f14600f = null;
    }

    /* renamed from: h */
    public final void m29826h() {
        this.f14606l = 0L;
        this.f14617w = 0;
        this.f14616v = 0;
        this.f14607m = 0L;
        this.f14591C = 0L;
        this.f14594F = 0L;
        this.f14605k = false;
    }

    /* renamed from: a */
    public void m29844a(float f) {
        this.f14604j = f;
        AudioTimestampPoller audioTimestampPoller = this.f14600f;
        if (audioTimestampPoller != null) {
            audioTimestampPoller.m29849f();
        }
    }

    /* renamed from: a */
    public long m29839a(boolean z) {
        long j;
        AudioTrack audioTrack = this.f14597c;
        Assertions.m25717a(audioTrack);
        if (audioTrack.getPlayState() == 3) {
            m29832e();
        }
        long nanoTime = System.nanoTime() / 1000;
        AudioTimestampPoller audioTimestampPoller = this.f14600f;
        Assertions.m25717a(audioTimestampPoller);
        AudioTimestampPoller audioTimestampPoller2 = audioTimestampPoller;
        boolean d = audioTimestampPoller2.m29851d();
        if (d) {
            j = m29842a(audioTimestampPoller2.m29853b()) + Util.m25359a(nanoTime - audioTimestampPoller2.m29852c(), this.f14604j);
        } else {
            if (this.f14617w == 0) {
                j = m29836c();
            } else {
                j = this.f14606l + nanoTime;
            }
            if (!z) {
                j = Math.max(0L, j - this.f14609o);
            }
        }
        if (this.f14592D != d) {
            this.f14594F = this.f14591C;
            this.f14593E = this.f14590B;
        }
        long j2 = nanoTime - this.f14594F;
        if (j2 < 1000000) {
            long j3 = (j2 * 1000) / 1000000;
            j = ((j * j3) + ((1000 - j3) * (this.f14593E + Util.m25359a(j2, this.f14604j)))) / 1000;
        }
        if (!this.f14605k) {
            long j4 = this.f14590B;
            if (j > j4) {
                this.f14605k = true;
                this.f14595a.mo29731a(System.currentTimeMillis() - C2980C.m30773b(Util.m25304b(C2980C.m30773b(j - j4), this.f14604j)));
            }
        }
        this.f14591C = nanoTime;
        this.f14590B = j;
        this.f14592D = d;
        return j;
    }

    /* renamed from: a */
    public final void m29841a(long j, long j2) {
        AudioTimestampPoller audioTimestampPoller = this.f14600f;
        Assertions.m25717a(audioTimestampPoller);
        AudioTimestampPoller audioTimestampPoller2 = audioTimestampPoller;
        if (audioTimestampPoller2.m29854a(j)) {
            long c = audioTimestampPoller2.m29852c();
            long b = audioTimestampPoller2.m29853b();
            if (Math.abs(c - j) > 5000000) {
                this.f14595a.mo29728b(b, c, j, j2);
                audioTimestampPoller2.m29850e();
            } else if (Math.abs(m29842a(b) - j2) > 5000000) {
                this.f14595a.mo29730a(b, c, j, j2);
                audioTimestampPoller2.m29850e();
            } else {
                audioTimestampPoller2.m29856a();
            }
        }
    }

    /* renamed from: a */
    public final long m29842a(long j) {
        return (j * 1000000) / this.f14601g;
    }

    /* renamed from: a */
    public final boolean m29845a() {
        if (this.f14602h) {
            AudioTrack audioTrack = this.f14597c;
            Assertions.m25717a(audioTrack);
            if (audioTrack.getPlayState() == 2 && m29838b() == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m29843a(int i) {
        return Util.f19577a < 23 && (i == 5 || i == 6);
    }
}

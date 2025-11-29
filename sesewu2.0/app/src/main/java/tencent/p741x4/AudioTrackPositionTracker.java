package tencent.p741x4;

import android.media.AudioTrack;
import android.os.SystemClock;
import java.lang.reflect.Method;
import java.util.Objects;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.x4.v */
/* loaded from: classes.dex */
public final class AudioTrackPositionTracker {

    /* renamed from: A */
    public long f25068A;

    /* renamed from: B */
    public long f25069B;

    /* renamed from: C */
    public long f25070C;

    /* renamed from: D */
    public boolean f25071D;

    /* renamed from: E */
    public long f25072E;

    /* renamed from: F */
    public long f25073F;

    /* renamed from: a */
    public final AbstractC6714a f25074a;

    /* renamed from: b */
    public final long[] f25075b;

    /* renamed from: c */
    public AudioTrack f25076c;

    /* renamed from: d */
    public int f25077d;

    /* renamed from: e */
    public int f25078e;

    /* renamed from: f */
    public AudioTimestampPoller f25079f;

    /* renamed from: g */
    public int f25080g;

    /* renamed from: h */
    public boolean f25081h;

    /* renamed from: i */
    public long f25082i;

    /* renamed from: j */
    public float f25083j;

    /* renamed from: k */
    public boolean f25084k;

    /* renamed from: l */
    public long f25085l;

    /* renamed from: m */
    public long f25086m;

    /* renamed from: n */
    public Method f25087n;

    /* renamed from: o */
    public long f25088o;

    /* renamed from: p */
    public boolean f25089p;

    /* renamed from: q */
    public boolean f25090q;

    /* renamed from: r */
    public long f25091r;

    /* renamed from: s */
    public long f25092s;

    /* renamed from: t */
    public long f25093t;

    /* renamed from: u */
    public long f25094u;

    /* renamed from: v */
    public int f25095v;

    /* renamed from: w */
    public int f25096w;

    /* renamed from: x */
    public long f25097x;

    /* renamed from: y */
    public long f25098y;

    /* renamed from: z */
    public long f25099z;

    /* compiled from: AudioTrackPositionTracker.java */
    /* renamed from: tencent.x4.v$a */
    /* loaded from: classes.dex */
    public interface AbstractC6714a {
        /* renamed from: a */
        void mo1354a(long j);

        /* renamed from: b */
        void mo1353b(int i, long j);

        /* renamed from: c */
        void mo1352c(long j, long j2, long j3, long j4);

        /* renamed from: d */
        void mo1351d(long j, long j2, long j3, long j4);

        /* renamed from: e */
        void mo1350e(long j);
    }

    public AudioTrackPositionTracker(AbstractC6714a aVar) {
        this.f25074a = aVar;
        if (C6958m0.f26345a >= 18) {
            try {
                this.f25087n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f25075b = new long[10];
    }

    /* renamed from: a */
    public final long m1422a(long j) {
        return (j * 1000000) / this.f25080g;
    }

    /* renamed from: b */
    public final long m1421b() {
        AudioTrack audioTrack = this.f25076c;
        Objects.requireNonNull(audioTrack);
        if (this.f25097x != -9223372036854775807L) {
            return Math.min(this.f25068A, this.f25099z + ((((SystemClock.elapsedRealtime() * 1000) - this.f25097x) * this.f25080g) / 1000000));
        }
        int playState = audioTrack.getPlayState();
        if (playState == 1) {
            return 0L;
        }
        long playbackHeadPosition = 4294967295L & audioTrack.getPlaybackHeadPosition();
        if (this.f25081h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f25094u = this.f25092s;
            }
            playbackHeadPosition += this.f25094u;
        }
        if (C6958m0.f26345a <= 29) {
            if (playbackHeadPosition == 0 && this.f25092s > 0 && playState == 3) {
                if (this.f25098y == -9223372036854775807L) {
                    this.f25098y = SystemClock.elapsedRealtime();
                }
                return this.f25092s;
            }
            this.f25098y = -9223372036854775807L;
        }
        if (this.f25092s > playbackHeadPosition) {
            this.f25093t++;
        }
        this.f25092s = playbackHeadPosition;
        return playbackHeadPosition + (this.f25093t << 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m1420c(long r6) {
        /*
            r5 = this;
            long r0 = r5.m1421b()
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r7 = 0
            r0 = 1
            if (r6 > 0) goto L29
            boolean r6 = r5.f25081h
            if (r6 == 0) goto L26
            android.media.AudioTrack r6 = r5.f25076c
            java.util.Objects.requireNonNull(r6)
            int r6 = r6.getPlayState()
            r1 = 2
            if (r6 != r1) goto L26
            long r1 = r5.m1421b()
            r3 = 0
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 != 0) goto L26
            r6 = r0
            goto L27
        L26:
            r6 = r7
        L27:
            if (r6 == 0) goto L2a
        L29:
            r7 = r0
        L2a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p741x4.AudioTrackPositionTracker.m1420c(long):boolean");
    }

    /* renamed from: d */
    public void m1419d() {
        this.f25085l = 0L;
        this.f25096w = 0;
        this.f25095v = 0;
        this.f25086m = 0L;
        this.f25070C = 0L;
        this.f25073F = 0L;
        this.f25084k = false;
        this.f25076c = null;
        this.f25079f = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
        if ((tencent.p774y6.C6958m0.f26345a < 23 && (r5 == 5 || r5 == 6)) != false) goto L14;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1418e(android.media.AudioTrack r3, boolean r4, int r5, int r6, int r7) {
        /*
            r2 = this;
            r2.f25076c = r3
            r2.f25077d = r6
            r2.f25078e = r7
            tencent.x4.u r0 = new tencent.x4.u
            r0.<init>(r3)
            r2.f25079f = r0
            int r3 = r3.getSampleRate()
            r2.f25080g = r3
            r3 = 1
            r0 = 0
            if (r4 == 0) goto L29
            int r4 = tencent.p774y6.C6958m0.f26345a
            r1 = 23
            if (r4 >= r1) goto L25
            r4 = 5
            if (r5 == r4) goto L23
            r4 = 6
            if (r5 != r4) goto L25
        L23:
            r4 = r3
            goto L26
        L25:
            r4 = r0
        L26:
            if (r4 == 0) goto L29
            goto L2a
        L29:
            r3 = r0
        L2a:
            r2.f25081h = r3
            boolean r3 = tencent.p774y6.C6958m0.m645H(r5)
            r2.f25090q = r3
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r3 == 0) goto L40
            int r7 = r7 / r6
            long r6 = (long) r7
            long r6 = r2.m1422a(r6)
            goto L41
        L40:
            r6 = r4
        L41:
            r2.f25082i = r6
            r6 = 0
            r2.f25092s = r6
            r2.f25093t = r6
            r2.f25094u = r6
            r2.f25089p = r0
            r2.f25097x = r4
            r2.f25098y = r4
            r2.f25091r = r6
            r2.f25088o = r6
            r3 = 1065353216(0x3f800000, float:1.0)
            r2.f25083j = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p741x4.AudioTrackPositionTracker.m1418e(android.media.AudioTrack, boolean, int, int, int):void");
    }
}

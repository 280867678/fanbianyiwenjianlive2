package tencent.p741x4;

import java.nio.ByteBuffer;
import tencent.p583s1.outline;
import tencent.p679v4.Format;
import tencent.p679v4.PlaybackParameters;

/* renamed from: tencent.x4.t */
/* loaded from: classes.dex */
public interface AudioSink {

    /* compiled from: AudioSink.java */
    /* renamed from: tencent.x4.t$b */
    /* loaded from: classes.dex */
    public static final class C6709b extends Exception {
        public final int audioTrackState;
        public final Format format;
        public final boolean isRecoverable;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C6709b(int r4, int r5, int r6, int r7, tencent.p679v4.Format r8, boolean r9, java.lang.Exception r10) {
            /*
                r3 = this;
                if (r9 == 0) goto L5
                java.lang.String r0 = " (recoverable)"
                goto L7
            L5:
                java.lang.String r0 = ""
            L7:
                int r1 = r0.length()
                int r1 = r1 + 80
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>(r1)
                java.lang.String r1 = "AudioTrack init failed "
                r2.append(r1)
                r2.append(r4)
                java.lang.String r1 = " "
                r2.append(r1)
                java.lang.String r1 = "Config("
                r2.append(r1)
                r2.append(r5)
                java.lang.String r5 = ", "
                r2.append(r5)
                r2.append(r6)
                r2.append(r5)
                r2.append(r7)
                java.lang.String r5 = ")"
                r2.append(r5)
                r2.append(r0)
                java.lang.String r5 = r2.toString()
                r3.<init>(r5, r10)
                r3.audioTrackState = r4
                r3.isRecoverable = r9
                r3.format = r8
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p741x4.AudioSink.C6709b.<init>(int, int, int, int, tencent.v4.y0, boolean, java.lang.Exception):void");
        }
    }

    /* compiled from: AudioSink.java */
    /* renamed from: tencent.x4.t$c */
    /* loaded from: classes.dex */
    public interface AbstractC6710c {
    }

    /* compiled from: AudioSink.java */
    /* renamed from: tencent.x4.t$d */
    /* loaded from: classes.dex */
    public static final class C6711d extends Exception {
        public final long actualPresentationTimeUs;
        public final long expectedPresentationTimeUs;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public C6711d(long r4, long r6) {
            /*
                r3 = this;
                r0 = 103(0x67, float:1.44E-43)
                java.lang.String r1 = "Unexpected audio track timestamp discontinuity: expected "
                java.lang.String r2 = ", got "
                java.lang.StringBuilder r0 = tencent.p583s1.outline.m3649Q(r0, r1, r6, r2)
                r0.append(r4)
                java.lang.String r0 = r0.toString()
                r3.<init>(r0)
                r3.actualPresentationTimeUs = r4
                r3.expectedPresentationTimeUs = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p741x4.AudioSink.C6711d.<init>(long, long):void");
        }
    }

    /* compiled from: AudioSink.java */
    /* renamed from: tencent.x4.t$e */
    /* loaded from: classes.dex */
    public static final class C6712e extends Exception {
        public final int errorCode;
        public final Format format;
        public final boolean isRecoverable;

        public C6712e(int i, Format y0Var, boolean z) {
            super(outline.m3609p(36, "AudioTrack write failed: ", i));
            this.isRecoverable = z;
            this.errorCode = i;
            this.format = y0Var;
        }
    }

    /* renamed from: a */
    boolean mo1391a();

    /* renamed from: b */
    PlaybackParameters mo1390b();

    /* renamed from: c */
    boolean mo1389c(Format y0Var);

    /* renamed from: d */
    void mo1388d(PlaybackParameters m1Var);

    /* renamed from: e */
    void mo1387e();

    /* renamed from: f */
    void mo1386f();

    void flush();

    /* renamed from: g */
    boolean mo1385g();

    /* renamed from: h */
    void mo1384h(int i);

    /* renamed from: i */
    void mo1383i();

    /* renamed from: j */
    boolean mo1382j(ByteBuffer byteBuffer, long j, int i);

    /* renamed from: k */
    long mo1381k(boolean z);

    /* renamed from: l */
    void mo1380l();

    /* renamed from: m */
    void mo1379m(AbstractC6710c cVar);

    /* renamed from: n */
    void mo1378n(AudioAttributes oVar);

    /* renamed from: o */
    int mo1377o(Format y0Var);

    /* renamed from: p */
    void mo1376p(Format y0Var, int i, int[] iArr);

    void pause();

    /* renamed from: q */
    void mo1375q(boolean z);

    /* renamed from: r */
    void mo1374r(AuxEffectInfo wVar);

    void reset();

    /* renamed from: s */
    void mo1373s();

    /* renamed from: t */
    void mo1372t(float f);

    /* compiled from: AudioSink.java */
    /* renamed from: tencent.x4.t$a */
    /* loaded from: classes.dex */
    public static final class C6708a extends Exception {
        public final Format format;

        public C6708a(Throwable th, Format y0Var) {
            super(th);
            this.format = y0Var;
        }

        public C6708a(String str, Format y0Var) {
            super(str);
            this.format = y0Var;
        }
    }
}

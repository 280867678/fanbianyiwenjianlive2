package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.Id3Peeker;
import com.google.android.exoplayer2.extractor.MpegAudioHeader;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* loaded from: classes.dex */
public final class Mp3Extractor implements Extractor {

    /* renamed from: e */
    public static final int f14387e = 1;

    /* renamed from: f */
    public static final int f14388f = 2;

    /* renamed from: g */
    private static final int f14389g = 131072;

    /* renamed from: h */
    private static final int f14390h = 16384;

    /* renamed from: i */
    private static final int f14391i = 10;

    /* renamed from: j */
    private static final int f14392j = -128000;

    /* renamed from: n */
    private static final int f14396n = 0;

    /* renamed from: A */
    private long f14397A;

    /* renamed from: B */
    private int f14398B;

    /* renamed from: o */
    private final int f14399o;

    /* renamed from: p */
    private final long f14400p;

    /* renamed from: q */
    private final ParsableByteArray f14401q;

    /* renamed from: r */
    private final MpegAudioHeader f14402r;

    /* renamed from: s */
    private final GaplessInfoHolder f14403s;

    /* renamed from: t */
    private final Id3Peeker f14404t;

    /* renamed from: u */
    private ExtractorOutput f14405u;

    /* renamed from: v */
    private TrackOutput f14406v;

    /* renamed from: w */
    private int f14407w;

    /* renamed from: x */
    private Metadata f14408x;

    /* renamed from: y */
    private AbstractC2167a f14409y;

    /* renamed from: z */
    private long f14410z;

    /* renamed from: d */
    public static final ExtractorsFactory f14386d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo22803a() {
            return new Extractor[]{new Mp3Extractor()};
        }
    };

    /* renamed from: k */
    private static final int f14393k = C2493ab.m20321h("Xing");

    /* renamed from: l */
    private static final int f14394l = C2493ab.m20321h("Info");

    /* renamed from: m */
    private static final int f14395m = C2493ab.m20321h("VBRI");

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp3.Mp3Extractor$a */
    /* loaded from: classes.dex */
    public interface AbstractC2167a extends SeekMap {
        /* renamed from: a */
        long mo23030a(long j);
    }

    /* renamed from: a */
    private static boolean m23038a(int i, long j) {
        return ((long) (i & f14392j)) == (j & (-128000));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo21704c() {
    }

    public Mp3Extractor() {
        this(0);
    }

    public Mp3Extractor(int i) {
        this(i, C2061C.f13111b);
    }

    public Mp3Extractor(int i, long j) {
        this.f14399o = i;
        this.f14400p = j;
        this.f14401q = new ParsableByteArray(10);
        this.f14402r = new MpegAudioHeader();
        this.f14403s = new GaplessInfoHolder();
        this.f14410z = C2061C.f13111b;
        this.f14404t = new Id3Peeker();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo21707a(ExtractorInput fVar) throws IOException, InterruptedException {
        return m23037a(fVar, true);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21705a(ExtractorOutput gVar) {
        this.f14405u = gVar;
        this.f14406v = this.f14405u.mo21615a(0, 1);
        this.f14405u.mo21617a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo21708a(long j, long j2) {
        this.f14407w = 0;
        this.f14410z = C2061C.f13111b;
        this.f14397A = 0L;
        this.f14398B = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo21706a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        if (this.f14407w == 0) {
            try {
                m23037a(fVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f14409y == null) {
            this.f14409y = m23034c(fVar);
            AbstractC2167a aVar = this.f14409y;
            if (aVar == null || (!aVar.mo22955a() && (this.f14399o & 1) != 0)) {
                this.f14409y = m23033d(fVar);
            }
            this.f14405u.mo21612a(this.f14409y);
            this.f14406v.mo21383a(Format.m23783a((String) null, this.f14402r.f14095c, (String) null, -1, 4096, this.f14402r.f14098f, this.f14402r.f14097e, -1, this.f14403s.f14083b, this.f14403s.f14084c, (List<byte[]>) null, (DrmInitData) null, 0, (String) null, (this.f14399o & 2) != 0 ? null : this.f14408x));
        }
        return m23035b(fVar);
    }

    /* renamed from: b */
    private int m23035b(ExtractorInput fVar) throws IOException, InterruptedException {
        if (this.f14398B == 0) {
            fVar.mo23139a();
            if (!fVar.mo23129b(this.f14401q.f18482a, 0, 4, true)) {
                return -1;
            }
            this.f14401q.m20190c(0);
            int s = this.f14401q.m20171s();
            if (!m23038a(s, this.f14407w) || MpegAudioHeader.m23099a(s) == -1) {
                fVar.mo23132b(1);
                this.f14407w = 0;
                return 0;
            }
            MpegAudioHeader.m23098a(s, this.f14402r);
            if (this.f14410z == C2061C.f13111b) {
                this.f14410z = this.f14409y.mo23030a(fVar.mo23128c());
                if (this.f14400p != C2061C.f13111b) {
                    this.f14410z += this.f14400p - this.f14409y.mo23030a(0L);
                }
            }
            this.f14398B = this.f14402r.f14096d;
        }
        int a = this.f14406v.mo21380a(fVar, this.f14398B, true);
        if (a == -1) {
            return -1;
        }
        this.f14398B -= a;
        if (this.f14398B > 0) {
            return 0;
        }
        this.f14406v.mo21387a(this.f14410z + ((this.f14397A * 1000000) / this.f14402r.f14097e), 1, this.f14402r.f14096d, 0, null);
        this.f14397A += this.f14402r.f14100h;
        this.f14398B = 0;
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a3, code lost:
        if (r14 == false) goto L_0x00aa;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a5, code lost:
        r13.mo23132b(r4 + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00aa, code lost:
        r13.mo23139a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ad, code lost:
        r12.f14407w = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00af, code lost:
        return true;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m23037a(com.google.android.exoplayer2.extractor.ExtractorInput r13, boolean r14) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r12 = this;
            if (r14 == 0) goto L_0x0005
            r0 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0007
        L_0x0005:
            r0 = 131072(0x20000, float:1.83671E-40)
        L_0x0007:
            r13.mo23139a()
            long r1 = r13.mo23128c()
            r3 = 0
            r5 = 1
            r6 = 0
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r7 != 0) goto L_0x0045
            int r1 = r12.f14399o
            r1 = r1 & 2
            if (r1 == 0) goto L_0x001e
            r1 = 1
            goto L_0x001f
        L_0x001e:
            r1 = 0
        L_0x001f:
            if (r1 == 0) goto L_0x0024
            com.google.android.exoplayer2.metadata.id3.a$a r1 = com.google.android.exoplayer2.extractor.GaplessInfoHolder.f14079a
            goto L_0x0025
        L_0x0024:
            r1 = 0
        L_0x0025:
            com.google.android.exoplayer2.extractor.j r2 = r12.f14404t
            com.google.android.exoplayer2.metadata.Metadata r1 = r2.m23100a(r13, r1)
            r12.f14408x = r1
            com.google.android.exoplayer2.metadata.Metadata r1 = r12.f14408x
            if (r1 == 0) goto L_0x0036
            com.google.android.exoplayer2.extractor.i r2 = r12.f14403s
            r2.m23102a(r1)
        L_0x0036:
            long r1 = r13.mo23133b()
            int r2 = (int) r1
            if (r14 != 0) goto L_0x0040
            r13.mo23132b(r2)
        L_0x0040:
            r4 = r2
            r1 = 0
            r2 = 0
            r3 = 0
            goto L_0x0049
        L_0x0045:
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
        L_0x0049:
            com.google.android.exoplayer2.util.q r7 = r12.f14401q
            byte[] r7 = r7.f18482a
            if (r1 <= 0) goto L_0x0051
            r8 = 1
            goto L_0x0052
        L_0x0051:
            r8 = 0
        L_0x0052:
            r9 = 4
            boolean r7 = r13.mo23129b(r7, r6, r9, r8)
            if (r7 != 0) goto L_0x005a
            goto L_0x00a3
        L_0x005a:
            com.google.android.exoplayer2.util.q r7 = r12.f14401q
            r7.m20190c(r6)
            com.google.android.exoplayer2.util.q r7 = r12.f14401q
            int r7 = r7.m20171s()
            if (r2 == 0) goto L_0x006e
            long r10 = (long) r2
            boolean r8 = m23038a(r7, r10)
            if (r8 == 0) goto L_0x0075
        L_0x006e:
            int r8 = com.google.android.exoplayer2.extractor.MpegAudioHeader.m23099a(r7)
            r10 = -1
            if (r8 != r10) goto L_0x0096
        L_0x0075:
            int r1 = r3 + 1
            if (r3 != r0) goto L_0x0084
            if (r14 == 0) goto L_0x007c
            return r6
        L_0x007c:
            com.google.android.exoplayer2.ParserException r13 = new com.google.android.exoplayer2.ParserException
            java.lang.String r14 = "Searched too many bytes."
            r13.<init>(r14)
            throw r13
        L_0x0084:
            if (r14 == 0) goto L_0x008f
            r13.mo23139a()
            int r2 = r4 + r1
            r13.mo23127c(r2)
            goto L_0x0092
        L_0x008f:
            r13.mo23132b(r5)
        L_0x0092:
            r3 = r1
            r1 = 0
            r2 = 0
            goto L_0x0049
        L_0x0096:
            int r1 = r1 + 1
            if (r1 != r5) goto L_0x00a1
            com.google.android.exoplayer2.extractor.k r2 = r12.f14402r
            com.google.android.exoplayer2.extractor.MpegAudioHeader.m23098a(r7, r2)
            r2 = r7
            goto L_0x00b0
        L_0x00a1:
            if (r1 != r9) goto L_0x00b0
        L_0x00a3:
            if (r14 == 0) goto L_0x00aa
            int r4 = r4 + r3
            r13.mo23132b(r4)
            goto L_0x00ad
        L_0x00aa:
            r13.mo23139a()
        L_0x00ad:
            r12.f14407w = r2
            return r5
        L_0x00b0:
            int r8 = r8 + (-4)
            r13.mo23127c(r8)
            goto L_0x0049
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.m23037a(com.google.android.exoplayer2.extractor.f, boolean):boolean");
    }

    /* renamed from: c */
    private AbstractC2167a m23034c(ExtractorInput fVar) throws IOException, InterruptedException {
        int i;
        ParsableByteArray qVar = new ParsableByteArray(this.f14402r.f14096d);
        fVar.mo23126c(qVar.f18482a, 0, this.f14402r.f14096d);
        if ((this.f14402r.f14094b & 1) != 0) {
            if (this.f14402r.f14098f != 1) {
                i = 36;
            }
            i = 21;
        } else {
            if (this.f14402r.f14098f == 1) {
                i = 13;
            }
            i = 21;
        }
        int a = m23036a(qVar, i);
        if (a == f14393k || a == f14394l) {
            XingSeeker a2 = XingSeeker.m23029a(fVar.mo23125d(), fVar.mo23128c(), this.f14402r, qVar);
            if (a2 != null && !this.f14403s.m23104a()) {
                fVar.mo23139a();
                fVar.mo23127c(i + 141);
                fVar.mo23126c(this.f14401q.f18482a, 0, 3);
                this.f14401q.m20190c(0);
                this.f14403s.m23103a(this.f14401q.m20177m());
            }
            fVar.mo23132b(this.f14402r.f14096d);
            return (a2 == null || a2.mo22955a() || a != f14394l) ? a2 : m23033d(fVar);
        } else if (a == f14395m) {
            VbriSeeker a3 = VbriSeeker.m23032a(fVar.mo23125d(), fVar.mo23128c(), this.f14402r, qVar);
            fVar.mo23132b(this.f14402r.f14096d);
            return a3;
        } else {
            fVar.mo23139a();
            return null;
        }
    }

    /* renamed from: d */
    private AbstractC2167a m23033d(ExtractorInput fVar) throws IOException, InterruptedException {
        fVar.mo23126c(this.f14401q.f18482a, 0, 4);
        this.f14401q.m20190c(0);
        MpegAudioHeader.m23098a(this.f14401q.m20171s(), this.f14402r);
        return new ConstantBitrateSeeker(fVar.mo23125d(), fVar.mo23128c(), this.f14402r);
    }

    /* renamed from: a */
    private static int m23036a(ParsableByteArray qVar, int i) {
        if (qVar.m20191c() >= i + 4) {
            qVar.m20190c(i);
            int s = qVar.m20171s();
            if (s == f14393k || s == f14394l) {
                return s;
            }
        }
        if (qVar.m20191c() < 40) {
            return 0;
        }
        qVar.m20190c(36);
        int s2 = qVar.m20171s();
        int i2 = f14395m;
        if (s2 == i2) {
            return i2;
        }
        return 0;
    }
}

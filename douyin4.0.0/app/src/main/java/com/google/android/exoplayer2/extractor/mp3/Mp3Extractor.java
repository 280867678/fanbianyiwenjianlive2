package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.C2423C;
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
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* loaded from: classes.dex */
public final class Mp3Extractor implements Extractor {

    /* renamed from: e */
    public static final int f16413e = 1;

    /* renamed from: f */
    public static final int f16414f = 2;

    /* renamed from: g */
    private static final int f16415g = 131072;

    /* renamed from: h */
    private static final int f16416h = 16384;

    /* renamed from: i */
    private static final int f16417i = 10;

    /* renamed from: j */
    private static final int f16418j = -128000;

    /* renamed from: n */
    private static final int f16422n = 0;

    /* renamed from: A */
    private long f16423A;

    /* renamed from: B */
    private int f16424B;

    /* renamed from: o */
    private final int f16425o;

    /* renamed from: p */
    private final long f16426p;

    /* renamed from: q */
    private final ParsableByteArray f16427q;

    /* renamed from: r */
    private final MpegAudioHeader f16428r;

    /* renamed from: s */
    private final GaplessInfoHolder f16429s;

    /* renamed from: t */
    private final Id3Peeker f16430t;

    /* renamed from: u */
    private ExtractorOutput f16431u;

    /* renamed from: v */
    private TrackOutput f16432v;

    /* renamed from: w */
    private int f16433w;

    /* renamed from: x */
    private Metadata f16434x;

    /* renamed from: y */
    private AbstractC2529a f16435y;

    /* renamed from: z */
    private long f16436z;

    /* renamed from: d */
    public static final ExtractorsFactory f16412d = new ExtractorsFactory() { // from class: com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.1
        @Override // com.google.android.exoplayer2.extractor.ExtractorsFactory
        /* renamed from: a */
        public Extractor[] mo25388a() {
            return new Extractor[]{new Mp3Extractor()};
        }
    };

    /* renamed from: k */
    private static final int f16419k = C2855ab.m22906h("Xing");

    /* renamed from: l */
    private static final int f16420l = C2855ab.m22906h("Info");

    /* renamed from: m */
    private static final int f16421m = C2855ab.m22906h("VBRI");

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp3.Mp3Extractor$a */
    /* loaded from: classes.dex */
    public interface AbstractC2529a extends SeekMap {
        /* renamed from: a */
        long mo25615a(long j);
    }

    /* renamed from: a */
    private static boolean m25623a(int i, long j) {
        return ((long) (i & f16418j)) == (j & (-128000));
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: c */
    public void mo24289c() {
    }

    public Mp3Extractor() {
        this(0);
    }

    public Mp3Extractor(int i) {
        this(i, C2423C.f15137b);
    }

    public Mp3Extractor(int i, long j) {
        this.f16425o = i;
        this.f16426p = j;
        this.f16427q = new ParsableByteArray(10);
        this.f16428r = new MpegAudioHeader();
        this.f16429s = new GaplessInfoHolder();
        this.f16436z = C2423C.f15137b;
        this.f16430t = new Id3Peeker();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo24292a(ExtractorInput fVar) throws IOException, InterruptedException {
        return m25622a(fVar, true);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24290a(ExtractorOutput gVar) {
        this.f16431u = gVar;
        this.f16432v = this.f16431u.mo24200a(0, 1);
        this.f16431u.mo24202a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo24293a(long j, long j2) {
        this.f16433w = 0;
        this.f16436z = C2423C.f15137b;
        this.f16423A = 0L;
        this.f16424B = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo24291a(ExtractorInput fVar, PositionHolder lVar) throws IOException, InterruptedException {
        if (this.f16433w == 0) {
            try {
                m25622a(fVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f16435y == null) {
            this.f16435y = m25619c(fVar);
            AbstractC2529a aVar = this.f16435y;
            if (aVar == null || (!aVar.mo25540a() && (this.f16425o & 1) != 0)) {
                this.f16435y = m25618d(fVar);
            }
            this.f16431u.mo24197a(this.f16435y);
            this.f16432v.mo23968a(Format.m26368a((String) null, this.f16428r.f16121c, (String) null, -1, 4096, this.f16428r.f16124f, this.f16428r.f16123e, -1, this.f16429s.f16109b, this.f16429s.f16110c, (List<byte[]>) null, (DrmInitData) null, 0, (String) null, (this.f16425o & 2) != 0 ? null : this.f16434x));
        }
        return m25620b(fVar);
    }

    /* renamed from: b */
    private int m25620b(ExtractorInput fVar) throws IOException, InterruptedException {
        if (this.f16424B == 0) {
            fVar.mo25724a();
            if (!fVar.mo25714b(this.f16427q.f20508a, 0, 4, true)) {
                return -1;
            }
            this.f16427q.m22775c(0);
            int s = this.f16427q.m22756s();
            if (!m25623a(s, this.f16433w) || MpegAudioHeader.m25684a(s) == -1) {
                fVar.mo25717b(1);
                this.f16433w = 0;
                return 0;
            }
            MpegAudioHeader.m25683a(s, this.f16428r);
            if (this.f16436z == C2423C.f15137b) {
                this.f16436z = this.f16435y.mo25615a(fVar.mo25713c());
                if (this.f16426p != C2423C.f15137b) {
                    this.f16436z += this.f16426p - this.f16435y.mo25615a(0L);
                }
            }
            this.f16424B = this.f16428r.f16122d;
        }
        int a = this.f16432v.mo23965a(fVar, this.f16424B, true);
        if (a == -1) {
            return -1;
        }
        this.f16424B -= a;
        if (this.f16424B > 0) {
            return 0;
        }
        this.f16432v.mo23972a(this.f16436z + ((this.f16423A * 1000000) / this.f16428r.f16123e), 1, this.f16428r.f16122d, 0, null);
        this.f16423A += this.f16428r.f16126h;
        this.f16424B = 0;
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a3, code lost:
        if (r14 == false) goto L_0x00aa;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a5, code lost:
        r13.mo25717b(r4 + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00aa, code lost:
        r13.mo25724a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ad, code lost:
        r12.f16433w = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00af, code lost:
        return true;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean m25622a(com.google.android.exoplayer2.extractor.ExtractorInput r13, boolean r14) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r12 = this;
            if (r14 == 0) goto L_0x0005
            r0 = 16384(0x4000, float:2.2959E-41)
            goto L_0x0007
        L_0x0005:
            r0 = 131072(0x20000, float:1.83671E-40)
        L_0x0007:
            r13.mo25724a()
            long r1 = r13.mo25713c()
            r3 = 0
            r5 = 1
            r6 = 0
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r7 != 0) goto L_0x0045
            int r1 = r12.f16425o
            r1 = r1 & 2
            if (r1 == 0) goto L_0x001e
            r1 = 1
            goto L_0x001f
        L_0x001e:
            r1 = 0
        L_0x001f:
            if (r1 == 0) goto L_0x0024
            com.google.android.exoplayer2.metadata.id3.a$a r1 = com.google.android.exoplayer2.extractor.GaplessInfoHolder.f16105a
            goto L_0x0025
        L_0x0024:
            r1 = 0
        L_0x0025:
            com.google.android.exoplayer2.extractor.j r2 = r12.f16430t
            com.google.android.exoplayer2.metadata.Metadata r1 = r2.m25685a(r13, r1)
            r12.f16434x = r1
            com.google.android.exoplayer2.metadata.Metadata r1 = r12.f16434x
            if (r1 == 0) goto L_0x0036
            com.google.android.exoplayer2.extractor.i r2 = r12.f16429s
            r2.m25687a(r1)
        L_0x0036:
            long r1 = r13.mo25718b()
            int r2 = (int) r1
            if (r14 != 0) goto L_0x0040
            r13.mo25717b(r2)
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
            com.google.android.exoplayer2.util.q r7 = r12.f16427q
            byte[] r7 = r7.f20508a
            if (r1 <= 0) goto L_0x0051
            r8 = 1
            goto L_0x0052
        L_0x0051:
            r8 = 0
        L_0x0052:
            r9 = 4
            boolean r7 = r13.mo25714b(r7, r6, r9, r8)
            if (r7 != 0) goto L_0x005a
            goto L_0x00a3
        L_0x005a:
            com.google.android.exoplayer2.util.q r7 = r12.f16427q
            r7.m22775c(r6)
            com.google.android.exoplayer2.util.q r7 = r12.f16427q
            int r7 = r7.m22756s()
            if (r2 == 0) goto L_0x006e
            long r10 = (long) r2
            boolean r8 = m25623a(r7, r10)
            if (r8 == 0) goto L_0x0075
        L_0x006e:
            int r8 = com.google.android.exoplayer2.extractor.MpegAudioHeader.m25684a(r7)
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
            r13.mo25724a()
            int r2 = r4 + r1
            r13.mo25712c(r2)
            goto L_0x0092
        L_0x008f:
            r13.mo25717b(r5)
        L_0x0092:
            r3 = r1
            r1 = 0
            r2 = 0
            goto L_0x0049
        L_0x0096:
            int r1 = r1 + 1
            if (r1 != r5) goto L_0x00a1
            com.google.android.exoplayer2.extractor.k r2 = r12.f16428r
            com.google.android.exoplayer2.extractor.MpegAudioHeader.m25683a(r7, r2)
            r2 = r7
            goto L_0x00b0
        L_0x00a1:
            if (r1 != r9) goto L_0x00b0
        L_0x00a3:
            if (r14 == 0) goto L_0x00aa
            int r4 = r4 + r3
            r13.mo25717b(r4)
            goto L_0x00ad
        L_0x00aa:
            r13.mo25724a()
        L_0x00ad:
            r12.f16433w = r2
            return r5
        L_0x00b0:
            int r8 = r8 + (-4)
            r13.mo25712c(r8)
            goto L_0x0049
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp3.Mp3Extractor.m25622a(com.google.android.exoplayer2.extractor.f, boolean):boolean");
    }

    /* renamed from: c */
    private AbstractC2529a m25619c(ExtractorInput fVar) throws IOException, InterruptedException {
        int i;
        ParsableByteArray qVar = new ParsableByteArray(this.f16428r.f16122d);
        fVar.mo25711c(qVar.f20508a, 0, this.f16428r.f16122d);
        if ((this.f16428r.f16120b & 1) != 0) {
            if (this.f16428r.f16124f != 1) {
                i = 36;
            }
            i = 21;
        } else {
            if (this.f16428r.f16124f == 1) {
                i = 13;
            }
            i = 21;
        }
        int a = m25621a(qVar, i);
        if (a == f16419k || a == f16420l) {
            XingSeeker a2 = XingSeeker.m25614a(fVar.mo25710d(), fVar.mo25713c(), this.f16428r, qVar);
            if (a2 != null && !this.f16429s.m25689a()) {
                fVar.mo25724a();
                fVar.mo25712c(i + 141);
                fVar.mo25711c(this.f16427q.f20508a, 0, 3);
                this.f16427q.m22775c(0);
                this.f16429s.m25688a(this.f16427q.m22762m());
            }
            fVar.mo25717b(this.f16428r.f16122d);
            return (a2 == null || a2.mo25540a() || a != f16420l) ? a2 : m25618d(fVar);
        } else if (a == f16421m) {
            VbriSeeker a3 = VbriSeeker.m25617a(fVar.mo25710d(), fVar.mo25713c(), this.f16428r, qVar);
            fVar.mo25717b(this.f16428r.f16122d);
            return a3;
        } else {
            fVar.mo25724a();
            return null;
        }
    }

    /* renamed from: d */
    private AbstractC2529a m25618d(ExtractorInput fVar) throws IOException, InterruptedException {
        fVar.mo25711c(this.f16427q.f20508a, 0, 4);
        this.f16427q.m22775c(0);
        MpegAudioHeader.m25683a(this.f16427q.m22756s(), this.f16428r);
        return new ConstantBitrateSeeker(fVar.mo25710d(), fVar.mo25713c(), this.f16428r);
    }

    /* renamed from: a */
    private static int m25621a(ParsableByteArray qVar, int i) {
        if (qVar.m22776c() >= i + 4) {
            qVar.m22775c(i);
            int s = qVar.m22756s();
            if (s == f16419k || s == f16420l) {
                return s;
            }
        }
        if (qVar.m22776c() < 40) {
            return 0;
        }
        qVar.m22775c(36);
        int s2 = qVar.m22756s();
        int i2 = f16421m;
        if (s2 == i2) {
            return i2;
        }
        return 0;
    }
}

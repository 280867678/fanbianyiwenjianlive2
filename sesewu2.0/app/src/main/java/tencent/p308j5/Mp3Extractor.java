package tencent.p308j5;

import java.io.EOFException;
import tencent.p120d5.DummyTrackOutput;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.GaplessInfoHolder;
import tencent.p120d5.Id3Peeker;
import tencent.p120d5.TrackOutput;
import tencent.p525q5.Metadata;
import tencent.p679v4.C;
import tencent.p680v5.Id3Decoder;
import tencent.p680v5.TextInformationFrame;
import tencent.p741x4.MpegAudioUtil;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.j5.f */
/* loaded from: classes.dex */
public final class Mp3Extractor implements Extractor {

    /* renamed from: u */
    public static final Id3Decoder.AbstractC5799a f11506u = C2590b.f11498a;

    /* renamed from: a */
    public final int f11507a;

    /* renamed from: b */
    public final long f11508b;

    /* renamed from: c */
    public final ParsableByteArray f11509c;

    /* renamed from: d */
    public final MpegAudioUtil.C6689a f11510d;

    /* renamed from: e */
    public final GaplessInfoHolder f11511e;

    /* renamed from: f */
    public final Id3Peeker f11512f;

    /* renamed from: g */
    public final TrackOutput f11513g;

    /* renamed from: h */
    public ExtractorOutput f11514h;

    /* renamed from: i */
    public TrackOutput f11515i;

    /* renamed from: j */
    public TrackOutput f11516j;

    /* renamed from: k */
    public int f11517k;

    /* renamed from: l */
    public Metadata f11518l;

    /* renamed from: m */
    public long f11519m;

    /* renamed from: n */
    public long f11520n;

    /* renamed from: o */
    public long f11521o;

    /* renamed from: p */
    public int f11522p;

    /* renamed from: q */
    public Seeker f11523q;

    /* renamed from: r */
    public boolean f11524r;

    /* renamed from: s */
    public boolean f11525s;

    /* renamed from: t */
    public long f11526t;

    static {
        C2589a aVar = C2589a.f11497a;
    }

    public Mp3Extractor() {
        this(0, -9223372036854775807L);
    }

    /* renamed from: f */
    public static long m7827f(Metadata aVar) {
        if (aVar == null) {
            return -9223372036854775807L;
        }
        int length = aVar.f17734a.length;
        for (int i = 0; i < length; i++) {
            Metadata.AbstractC4477b bVar = aVar.f17734a[i];
            if (bVar instanceof TextInformationFrame) {
                TextInformationFrame mVar = (TextInformationFrame) bVar;
                if (mVar.f22319a.equals("TLEN")) {
                    return C.m2788b(Long.parseLong(mVar.f22331c));
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: g */
    public static boolean m7826g(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        this.f11517k = 0;
        this.f11519m = -9223372036854775807L;
        this.f11520n = 0L;
        this.f11522p = 0;
        this.f11526t = j2;
        Seeker gVar = this.f11523q;
        if ((gVar instanceof IndexSeeker) && !((IndexSeeker) gVar).m7831a(j2)) {
            this.f11525s = true;
            this.f11516j = this.f11513g;
        }
    }

    /* renamed from: b */
    public final long m7829b(long j) {
        return ((j * 1000000) / this.f11510d.f24940d) + this.f11519m;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        this.f11514h = iVar;
        TrackOutput q = iVar.mo328q(0, 1);
        this.f11515i = q;
        this.f11516j = q;
        this.f11514h.mo332g();
    }

    /* renamed from: d */
    public final Seeker m7828d(ExtractorInput hVar) {
        hVar.mo8335r(this.f11509c.f26283a, 0, 4);
        this.f11509c.m732E(0);
        this.f11510d.m1448a(this.f11509c.m725f());
        return new ConstantBitrateSeeker(hVar.mo8343b(), hVar.mo8333t(), this.f11510d);
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public boolean mo6423e(ExtractorInput hVar) {
        return m7824j(hVar, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01ea  */
    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo6422h(tencent.p120d5.ExtractorInput r34, tencent.p120d5.PositionHolder r35) {
        /*
            Method dump skipped, instructions count: 1106
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p308j5.Mp3Extractor.mo6422h(tencent.d5.h, tencent.d5.q):int");
    }

    /* renamed from: i */
    public final boolean m7825i(ExtractorInput hVar) {
        Seeker gVar = this.f11523q;
        if (gVar != null) {
            long d = gVar.mo7822d();
            if (d != -1 && hVar.mo8336p() > d - 4) {
                return true;
            }
        }
        try {
            return !hVar.mo8337o(this.f11509c.f26283a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x009d, code lost:
        if (r13 == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x009f, code lost:
        r12.mo8338k(r1 + r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a4, code lost:
        r12.mo8339j();
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a7, code lost:
        r11.f11517k = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a9, code lost:
        return true;
     */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m7824j(tencent.p120d5.ExtractorInput r12, boolean r13) {
        /*
            r11 = this;
            if (r13 == 0) goto L6
            r0 = 32768(0x8000, float:4.5918E-41)
            goto L8
        L6:
            r0 = 131072(0x20000, float:1.83671E-40)
        L8:
            r12.mo8339j()
            long r1 = r12.mo8333t()
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 4
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L41
            int r1 = r11.f11507a
            r1 = r1 & r2
            if (r1 != 0) goto L1f
            r1 = r3
            goto L20
        L1f:
            r1 = r4
        L20:
            if (r1 == 0) goto L24
            r1 = 0
            goto L26
        L24:
            tencent.v5.h$a r1 = tencent.p308j5.Mp3Extractor.f11506u
        L26:
            tencent.d5.o r5 = r11.f11512f
            tencent.q5.a r1 = r5.m9213a(r12, r1)
            r11.f11518l = r1
            if (r1 == 0) goto L35
            tencent.d5.n r5 = r11.f11511e
            r5.m9214b(r1)
        L35:
            long r5 = r12.mo8336p()
            int r1 = (int) r5
            if (r13 != 0) goto L3f
            r12.mo8338k(r1)
        L3f:
            r5 = r4
            goto L43
        L41:
            r1 = r4
            r5 = r1
        L43:
            r6 = r5
            r7 = r6
        L45:
            boolean r8 = r11.m7825i(r12)
            if (r8 == 0) goto L54
            if (r6 <= 0) goto L4e
            goto L9d
        L4e:
            java.io.EOFException r12 = new java.io.EOFException
            r12.<init>()
            throw r12
        L54:
            tencent.y6.b0 r8 = r11.f11509c
            r8.m732E(r4)
            tencent.y6.b0 r8 = r11.f11509c
            int r8 = r8.m725f()
            if (r5 == 0) goto L68
            long r9 = (long) r5
            boolean r9 = m7826g(r8, r9)
            if (r9 == 0) goto L6f
        L68:
            int r9 = tencent.p741x4.MpegAudioUtil.m1452a(r8)
            r10 = -1
            if (r9 != r10) goto L90
        L6f:
            int r5 = r7 + 1
            if (r7 != r0) goto L7e
            if (r13 == 0) goto L76
            return r4
        L76:
            tencent.v4.k1 r12 = new tencent.v4.k1
            java.lang.String r13 = "Searched too many bytes."
            r12.<init>(r13)
            throw r12
        L7e:
            if (r13 == 0) goto L89
            r12.mo8339j()
            int r6 = r1 + r5
            r12.mo8334s(r6)
            goto L8c
        L89:
            r12.mo8338k(r3)
        L8c:
            r6 = r4
            r7 = r5
            r5 = r6
            goto L45
        L90:
            int r6 = r6 + 1
            if (r6 != r3) goto L9b
            tencent.x4.d0$a r5 = r11.f11510d
            r5.m1448a(r8)
            r5 = r8
            goto Laa
        L9b:
            if (r6 != r2) goto Laa
        L9d:
            if (r13 == 0) goto La4
            int r1 = r1 + r7
            r12.mo8338k(r1)
            goto La7
        La4:
            r12.mo8339j()
        La7:
            r11.f11517k = r5
            return r3
        Laa:
            int r9 = r9 + (-4)
            r12.mo8334s(r9)
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p308j5.Mp3Extractor.m7824j(tencent.d5.h, boolean):boolean");
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }

    public Mp3Extractor(int i, long j) {
        this.f11507a = i;
        this.f11508b = j;
        this.f11509c = new ParsableByteArray(10);
        this.f11510d = new MpegAudioUtil.C6689a();
        this.f11511e = new GaplessInfoHolder();
        this.f11519m = -9223372036854775807L;
        this.f11512f = new Id3Peeker();
        DummyTrackOutput fVar = new DummyTrackOutput();
        this.f11513g = fVar;
        this.f11516j = fVar;
    }
}

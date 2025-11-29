package tencent.p432n5;

import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.PositionHolder;
import tencent.p120d5.SeekMap;
import tencent.p432n5.TsPayloadReader;
import tencent.p681v6.C5817h0;
import tencent.p774y6.ParsableBitArray;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n5.j */
/* loaded from: classes.dex */
public final class AdtsExtractor implements Extractor {

    /* renamed from: c */
    public final ParsableByteArray f14418c;

    /* renamed from: d */
    public final ParsableBitArray f14419d;

    /* renamed from: e */
    public ExtractorOutput f14420e;

    /* renamed from: f */
    public long f14421f;

    /* renamed from: i */
    public boolean f14424i;

    /* renamed from: j */
    public boolean f14425j;

    /* renamed from: a */
    public final AdtsReader f14416a = new AdtsReader(true, null);

    /* renamed from: b */
    public final ParsableByteArray f14417b = new ParsableByteArray(2048);

    /* renamed from: h */
    public int f14423h = -1;

    /* renamed from: g */
    public long f14422g = -1;

    static {
        C3391c cVar = C3391c.f14326a;
    }

    public AdtsExtractor(int i) {
        ParsableByteArray b0Var = new ParsableByteArray(10);
        this.f14418c = b0Var;
        this.f14419d = new ParsableBitArray(b0Var.f26283a);
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        this.f14424i = false;
        this.f14416a.mo6846a();
        this.f14421f = j2;
    }

    /* renamed from: b */
    public final int m6867b(ExtractorInput hVar) {
        int i = 0;
        while (true) {
            hVar.mo8335r(this.f14418c.f26283a, 0, 10);
            this.f14418c.m732E(0);
            if (this.f14418c.m709v() != 4801587) {
                break;
            }
            this.f14418c.m731F(3);
            int s = this.f14418c.m712s();
            i += s + 10;
            hVar.mo8334s(s);
        }
        hVar.mo8339j();
        hVar.mo8334s(i);
        if (this.f14422g == -1) {
            this.f14422g = i;
        }
        return i;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        this.f14420e = iVar;
        this.f14416a.mo6842f(iVar, new TsPayloadReader.C3400d(Integer.MIN_VALUE, 0, 1));
        iVar.mo332g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
        r9.mo8339j();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x002a, code lost:
        if ((r3 - r0) < 8192) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002c, code lost:
        return false;
     */
    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo6423e(tencent.p120d5.ExtractorInput r9) {
        /*
            r8 = this;
            int r0 = r8.m6867b(r9)
            r1 = 0
            r3 = r0
        L6:
            r2 = r1
            r4 = r2
        L8:
            tencent.y6.b0 r5 = r8.f14418c
            byte[] r5 = r5.f26283a
            r6 = 2
            r9.mo8335r(r5, r1, r6)
            tencent.y6.b0 r5 = r8.f14418c
            r5.m732E(r1)
            tencent.y6.b0 r5 = r8.f14418c
            int r5 = r5.m706y()
            boolean r5 = tencent.p432n5.AdtsReader.m6863g(r5)
            if (r5 != 0) goto L31
            r9.mo8339j()
            int r3 = r3 + 1
            int r2 = r3 - r0
            r4 = 8192(0x2000, float:1.14794E-41)
            if (r2 < r4) goto L2d
            return r1
        L2d:
            r9.mo8334s(r3)
            goto L6
        L31:
            r5 = 1
            int r2 = r2 + r5
            r6 = 4
            if (r2 < r6) goto L3b
            r7 = 188(0xbc, float:2.63E-43)
            if (r4 <= r7) goto L3b
            return r5
        L3b:
            tencent.y6.b0 r5 = r8.f14418c
            byte[] r5 = r5.f26283a
            r9.mo8335r(r5, r1, r6)
            tencent.y6.a0 r5 = r8.f14419d
            r6 = 14
            r5.m740l(r6)
            tencent.y6.a0 r5 = r8.f14419d
            r6 = 13
            int r5 = r5.m745g(r6)
            r6 = 6
            if (r5 > r6) goto L55
            return r1
        L55:
            int r6 = r5 + (-6)
            r9.mo8334s(r6)
            int r4 = r4 + r5
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p432n5.AdtsExtractor.mo6423e(tencent.d5.h):boolean");
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    public int mo6422h(ExtractorInput hVar, PositionHolder qVar) {
        C5817h0.m2418v(this.f14420e);
        hVar.mo8343b();
        int c = hVar.mo225c(this.f14417b.f26283a, 0, 2048);
        boolean z = c == -1;
        if (!this.f14425j) {
            this.f14420e.mo333a(new SeekMap.C1491b(-9223372036854775807L, 0L));
            this.f14425j = true;
        }
        if (z) {
            return -1;
        }
        this.f14417b.m732E(0);
        this.f14417b.m733D(c);
        if (!this.f14424i) {
            this.f14416a.f14447s = this.f14421f;
            this.f14424i = true;
        }
        this.f14416a.mo6845c(this.f14417b);
        return 0;
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }
}

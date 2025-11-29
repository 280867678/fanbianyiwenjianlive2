package tencent.p432n5;

import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p679v4.Format;
import tencent.p741x4.AacUtil;
import tencent.p774y6.ParsableBitArray;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n5.u */
/* loaded from: classes.dex */
public final class LatmReader implements ElementaryStreamReader {

    /* renamed from: a */
    public final String f14599a;

    /* renamed from: b */
    public final ParsableByteArray f14600b;

    /* renamed from: c */
    public final ParsableBitArray f14601c;

    /* renamed from: d */
    public TrackOutput f14602d;

    /* renamed from: e */
    public String f14603e;

    /* renamed from: f */
    public Format f14604f;

    /* renamed from: g */
    public int f14605g;

    /* renamed from: h */
    public int f14606h;

    /* renamed from: i */
    public int f14607i;

    /* renamed from: j */
    public int f14608j;

    /* renamed from: k */
    public long f14609k;

    /* renamed from: l */
    public boolean f14610l;

    /* renamed from: m */
    public int f14611m;

    /* renamed from: n */
    public int f14612n;

    /* renamed from: o */
    public int f14613o;

    /* renamed from: p */
    public boolean f14614p;

    /* renamed from: q */
    public long f14615q;

    /* renamed from: r */
    public int f14616r;

    /* renamed from: s */
    public long f14617s;

    /* renamed from: t */
    public int f14618t;

    /* renamed from: u */
    public String f14619u;

    public LatmReader(String str) {
        this.f14599a = str;
        ParsableByteArray b0Var = new ParsableByteArray(1024);
        this.f14600b = b0Var;
        this.f14601c = new ParsableBitArray(b0Var.f26283a);
    }

    /* renamed from: b */
    public static long m6848b(ParsableBitArray a0Var) {
        return a0Var.m745g((a0Var.m745g(2) + 1) * 8);
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: a */
    public void mo6846a() {
        this.f14605g = 0;
        this.f14610l = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x014e, code lost:
        if (r13.f14610l == false) goto L83;
     */
    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6845c(tencent.p774y6.ParsableByteArray r14) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p432n5.LatmReader.mo6845c(tencent.y6.b0):void");
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: d */
    public void mo6844d() {
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: e */
    public void mo6843e(long j, int i) {
        this.f14609k = j;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: f */
    public void mo6842f(ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        dVar.m6870a();
        this.f14602d = iVar.mo328q(dVar.m6868c(), 1);
        this.f14603e = dVar.m6869b();
    }

    /* renamed from: g */
    public final int m6847g(ParsableBitArray a0Var) {
        int b = a0Var.m750b();
        AacUtil.C6698b e = AacUtil.m1434e(a0Var, true);
        this.f14619u = e.f25022c;
        this.f14616r = e.f25020a;
        this.f14618t = e.f25021b;
        return b - a0Var.m750b();
    }
}

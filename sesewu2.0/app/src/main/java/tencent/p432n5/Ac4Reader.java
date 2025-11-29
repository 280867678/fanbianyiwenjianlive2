package tencent.p432n5;

import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p679v4.Format;
import tencent.p774y6.ParsableBitArray;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n5.i */
/* loaded from: classes.dex */
public final class Ac4Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public final ParsableBitArray f14392a;

    /* renamed from: b */
    public final ParsableByteArray f14393b;

    /* renamed from: c */
    public final String f14394c;

    /* renamed from: d */
    public String f14395d;

    /* renamed from: e */
    public TrackOutput f14396e;

    /* renamed from: f */
    public int f14397f = 0;

    /* renamed from: g */
    public int f14398g = 0;

    /* renamed from: h */
    public boolean f14399h = false;

    /* renamed from: i */
    public boolean f14400i = false;

    /* renamed from: j */
    public long f14401j;

    /* renamed from: k */
    public Format f14402k;

    /* renamed from: l */
    public int f14403l;

    /* renamed from: m */
    public long f14404m;

    public Ac4Reader(String str) {
        ParsableBitArray a0Var = new ParsableBitArray(new byte[16]);
        this.f14392a = a0Var;
        this.f14393b = new ParsableByteArray(a0Var.f26278a);
        this.f14394c = str;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: a */
    public void mo6846a() {
        this.f14397f = 0;
        this.f14398g = 0;
        this.f14399h = false;
        this.f14400i = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0102, code lost:
        if (r0 != 65) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0104, code lost:
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0106, code lost:
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0107, code lost:
        r11.f14400i = r0;
        r0 = true;
     */
    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6845c(tencent.p774y6.ParsableByteArray r12) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p432n5.Ac4Reader.mo6845c(tencent.y6.b0):void");
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: d */
    public void mo6844d() {
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: e */
    public void mo6843e(long j, int i) {
        this.f14404m = j;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: f */
    public void mo6842f(ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        dVar.m6870a();
        this.f14395d = dVar.m6869b();
        this.f14396e = iVar.mo328q(dVar.m6868c(), 1);
    }
}

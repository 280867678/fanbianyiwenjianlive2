package tencent.p432n5;

import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p679v4.Format;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n5.m */
/* loaded from: classes.dex */
public final class DtsReader implements ElementaryStreamReader {

    /* renamed from: b */
    public final String f14453b;

    /* renamed from: c */
    public String f14454c;

    /* renamed from: d */
    public TrackOutput f14455d;

    /* renamed from: f */
    public int f14457f;

    /* renamed from: g */
    public int f14458g;

    /* renamed from: h */
    public long f14459h;

    /* renamed from: i */
    public Format f14460i;

    /* renamed from: j */
    public int f14461j;

    /* renamed from: k */
    public long f14462k;

    /* renamed from: a */
    public final ParsableByteArray f14452a = new ParsableByteArray(new byte[18]);

    /* renamed from: e */
    public int f14456e = 0;

    public DtsReader(String str) {
        this.f14453b = str;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: a */
    public void mo6846a() {
        this.f14456e = 0;
        this.f14457f = 0;
        this.f14458g = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x024a  */
    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6845c(tencent.p774y6.ParsableByteArray r23) {
        /*
            Method dump skipped, instructions count: 731
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p432n5.DtsReader.mo6845c(tencent.y6.b0):void");
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: d */
    public void mo6844d() {
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: e */
    public void mo6843e(long j, int i) {
        this.f14462k = j;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: f */
    public void mo6842f(ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        dVar.m6870a();
        this.f14454c = dVar.m6869b();
        this.f14455d = iVar.mo328q(dVar.m6868c(), 1);
    }
}

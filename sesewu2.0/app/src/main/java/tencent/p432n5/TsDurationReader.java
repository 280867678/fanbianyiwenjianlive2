package tencent.p432n5;

import tencent.p120d5.ExtractorInput;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.TimestampAdjuster;

/* renamed from: tencent.n5.g0 */
/* loaded from: classes.dex */
public final class TsDurationReader {

    /* renamed from: a */
    public final int f14356a;

    /* renamed from: d */
    public boolean f14359d;

    /* renamed from: e */
    public boolean f14360e;

    /* renamed from: f */
    public boolean f14361f;

    /* renamed from: b */
    public final TimestampAdjuster f14357b = new TimestampAdjuster(0);

    /* renamed from: g */
    public long f14362g = -9223372036854775807L;

    /* renamed from: h */
    public long f14363h = -9223372036854775807L;

    /* renamed from: i */
    public long f14364i = -9223372036854775807L;

    /* renamed from: c */
    public final ParsableByteArray f14358c = new ParsableByteArray();

    public TsDurationReader(int i) {
        this.f14356a = i;
    }

    /* renamed from: a */
    public final int m6871a(ExtractorInput hVar) {
        this.f14358c.m735B(C6958m0.f26350f);
        this.f14359d = true;
        hVar.mo8339j();
        return 0;
    }
}

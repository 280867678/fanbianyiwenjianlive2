package tencent.p432n5;

import java.util.List;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.n5.e0 */
/* loaded from: classes.dex */
public final class SeiReader {

    /* renamed from: a */
    public final List<Format> f14335a;

    /* renamed from: b */
    public final TrackOutput[] f14336b;

    public SeiReader(List<Format> list) {
        this.f14335a = list;
        this.f14336b = new TrackOutput[list.size()];
    }

    /* renamed from: a */
    public void m6872a(ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        for (int i = 0; i < this.f14336b.length; i++) {
            dVar.m6870a();
            TrackOutput q = iVar.mo328q(dVar.m6868c(), 3);
            Format y0Var = this.f14335a.get(i);
            String str = y0Var.f22205l;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String valueOf = String.valueOf(str);
            C5817h0.m2457g(z, valueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(valueOf) : new String("Invalid closed caption mime type provided: "));
            String str2 = y0Var.f22194a;
            if (str2 == null) {
                str2 = dVar.m6869b();
            }
            Format.C5784b bVar = new Format.C5784b();
            bVar.f22224a = str2;
            bVar.f22234k = str;
            bVar.f22227d = y0Var.f22197d;
            bVar.f22226c = y0Var.f22196c;
            bVar.f22222C = y0Var.f22191D;
            bVar.f22236m = y0Var.f22207n;
            q.mo297d(bVar.m2579a());
            this.f14336b[i] = q;
        }
    }
}

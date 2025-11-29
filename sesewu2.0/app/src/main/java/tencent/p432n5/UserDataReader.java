package tencent.p432n5;

import java.util.List;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p676v1.C5708a;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n5.j0 */
/* loaded from: classes.dex */
public final class UserDataReader {

    /* renamed from: a */
    public final List<Format> f14426a;

    /* renamed from: b */
    public final TrackOutput[] f14427b;

    public UserDataReader(List<Format> list) {
        this.f14426a = list;
        this.f14427b = new TrackOutput[list.size()];
    }

    /* renamed from: a */
    public void m6866a(long j, ParsableByteArray b0Var) {
        if (b0Var.m730a() >= 9) {
            int f = b0Var.m725f();
            int f2 = b0Var.m725f();
            int t = b0Var.m711t();
            if (f == 434 && f2 == 1195456820 && t == 3) {
                C5708a.m2925I(j, b0Var, this.f14427b);
            }
        }
    }

    /* renamed from: b */
    public void m6865b(ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        for (int i = 0; i < this.f14427b.length; i++) {
            dVar.m6870a();
            TrackOutput q = iVar.mo328q(dVar.m6868c(), 3);
            Format y0Var = this.f14426a.get(i);
            String str = y0Var.f22205l;
            boolean z = "application/cea-608".equals(str) || "application/cea-708".equals(str);
            String valueOf = String.valueOf(str);
            C5817h0.m2457g(z, valueOf.length() != 0 ? "Invalid closed caption mime type provided: ".concat(valueOf) : new String("Invalid closed caption mime type provided: "));
            Format.C5784b bVar = new Format.C5784b();
            bVar.f22224a = dVar.m6869b();
            bVar.f22234k = str;
            bVar.f22227d = y0Var.f22197d;
            bVar.f22226c = y0Var.f22196c;
            bVar.f22222C = y0Var.f22191D;
            bVar.f22236m = y0Var.f22207n;
            q.mo297d(bVar.m2579a());
            this.f14427b[i] = q;
        }
    }
}

package tencent.p432n5;

import java.util.Collections;
import java.util.List;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p679v4.Format;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n5.n */
/* loaded from: classes.dex */
public final class DvbSubtitleReader implements ElementaryStreamReader {

    /* renamed from: a */
    public final List<TsPayloadReader.C3397a> f14463a;

    /* renamed from: b */
    public final TrackOutput[] f14464b;

    /* renamed from: c */
    public boolean f14465c;

    /* renamed from: d */
    public int f14466d;

    /* renamed from: e */
    public int f14467e;

    /* renamed from: f */
    public long f14468f;

    public DvbSubtitleReader(List<TsPayloadReader.C3397a> list) {
        this.f14463a = list;
        this.f14464b = new TrackOutput[list.size()];
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: a */
    public void mo6846a() {
        this.f14465c = false;
    }

    /* renamed from: b */
    public final boolean m6856b(ParsableByteArray b0Var, int i) {
        if (b0Var.m730a() == 0) {
            return false;
        }
        if (b0Var.m711t() != i) {
            this.f14465c = false;
        }
        this.f14466d--;
        return this.f14465c;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: c */
    public void mo6845c(ParsableByteArray b0Var) {
        TrackOutput[] tVarArr;
        if (!this.f14465c) {
            return;
        }
        if (this.f14466d != 2 || m6856b(b0Var, 32)) {
            if (this.f14466d != 1 || m6856b(b0Var, 0)) {
                int i = b0Var.f26284b;
                int a = b0Var.m730a();
                for (TrackOutput tVar : this.f14464b) {
                    b0Var.m732E(i);
                    tVar.m9212a(b0Var, a);
                }
                this.f14467e += a;
            }
        }
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: d */
    public void mo6844d() {
        if (this.f14465c) {
            for (TrackOutput tVar : this.f14464b) {
                tVar.mo298c(this.f14468f, 1, this.f14467e, 0, null);
            }
            this.f14465c = false;
        }
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: e */
    public void mo6843e(long j, int i) {
        if ((i & 4) != 0) {
            this.f14465c = true;
            this.f14468f = j;
            this.f14467e = 0;
            this.f14466d = 2;
        }
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: f */
    public void mo6842f(ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        for (int i = 0; i < this.f14464b.length; i++) {
            TsPayloadReader.C3397a aVar = this.f14463a.get(i);
            dVar.m6870a();
            TrackOutput q = iVar.mo328q(dVar.m6868c(), 3);
            Format.C5784b bVar = new Format.C5784b();
            bVar.f22224a = dVar.m6869b();
            bVar.f22234k = "application/dvbsubs";
            bVar.f22236m = Collections.singletonList(aVar.f14406b);
            bVar.f22226c = aVar.f14405a;
            q.mo297d(bVar.m2579a());
            this.f14464b[i] = q;
        }
    }
}

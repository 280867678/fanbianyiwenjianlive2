package tencent.p432n5;

import android.util.Log;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n5.t */
/* loaded from: classes.dex */
public final class Id3Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public final ParsableByteArray f14593a = new ParsableByteArray(10);

    /* renamed from: b */
    public TrackOutput f14594b;

    /* renamed from: c */
    public boolean f14595c;

    /* renamed from: d */
    public long f14596d;

    /* renamed from: e */
    public int f14597e;

    /* renamed from: f */
    public int f14598f;

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: a */
    public void mo6846a() {
        this.f14595c = false;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: c */
    public void mo6845c(ParsableByteArray b0Var) {
        C5817h0.m2418v(this.f14594b);
        if (this.f14595c) {
            int a = b0Var.m730a();
            int i = this.f14598f;
            if (i < 10) {
                int min = Math.min(a, 10 - i);
                System.arraycopy(b0Var.f26283a, b0Var.f26284b, this.f14593a.f26283a, this.f14598f, min);
                if (this.f14598f + min == 10) {
                    this.f14593a.m732E(0);
                    if (73 == this.f14593a.m711t() && 68 == this.f14593a.m711t() && 51 == this.f14593a.m711t()) {
                        this.f14593a.m731F(3);
                        this.f14597e = this.f14593a.m712s() + 10;
                    } else {
                        Log.w("Id3Reader", "Discarding invalid ID3 tag");
                        this.f14595c = false;
                        return;
                    }
                }
            }
            int min2 = Math.min(a, this.f14597e - this.f14598f);
            this.f14594b.m9212a(b0Var, min2);
            this.f14598f += min2;
        }
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: d */
    public void mo6844d() {
        int i;
        C5817h0.m2418v(this.f14594b);
        if (this.f14595c && (i = this.f14597e) != 0 && this.f14598f == i) {
            this.f14594b.mo298c(this.f14596d, 1, i, 0, null);
            this.f14595c = false;
        }
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: e */
    public void mo6843e(long j, int i) {
        if ((i & 4) != 0) {
            this.f14595c = true;
            this.f14596d = j;
            this.f14597e = 0;
            this.f14598f = 0;
        }
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: f */
    public void mo6842f(ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        dVar.m6870a();
        TrackOutput q = iVar.mo328q(dVar.m6868c(), 5);
        this.f14594b = q;
        Format.C5784b bVar = new Format.C5784b();
        bVar.f22224a = dVar.m6869b();
        bVar.f22234k = "application/id3";
        q.mo297d(bVar.m2579a());
    }
}

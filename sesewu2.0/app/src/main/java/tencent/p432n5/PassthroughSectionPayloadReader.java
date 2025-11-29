package tencent.p432n5;

import androidx.recyclerview.widget.RecyclerView;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;
import tencent.p774y6.TimestampAdjuster;

/* renamed from: tencent.n5.x */
/* loaded from: classes.dex */
public final class PassthroughSectionPayloadReader implements SectionPayloadReader {

    /* renamed from: a */
    public Format f14637a;

    /* renamed from: b */
    public TimestampAdjuster f14638b;

    /* renamed from: c */
    public TrackOutput f14639c;

    public PassthroughSectionPayloadReader(String str) {
        Format.C5784b bVar = new Format.C5784b();
        bVar.f22234k = str;
        this.f14637a = bVar.m2579a();
    }

    @Override // tencent.p432n5.SectionPayloadReader
    /* renamed from: b */
    public void mo6837b(TimestampAdjuster l0Var, ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        this.f14638b = l0Var;
        dVar.m6870a();
        TrackOutput q = iVar.mo328q(dVar.m6868c(), 5);
        this.f14639c = q;
        q.mo297d(this.f14637a);
    }

    @Override // tencent.p432n5.SectionPayloadReader
    /* renamed from: c */
    public void mo6836c(ParsableByteArray b0Var) {
        long j;
        C5817h0.m2418v(this.f14638b);
        int i = C6958m0.f26345a;
        long d = this.f14638b.m655d();
        long j2 = -9223372036854775807L;
        if (d != -9223372036854775807L) {
            Format y0Var = this.f14637a;
            if (d != y0Var.f22209p) {
                Format.C5784b a = y0Var.m2584a();
                a.f22238o = d;
                Format a2 = a.m2579a();
                this.f14637a = a2;
                this.f14639c.mo297d(a2);
            }
            int a3 = b0Var.m730a();
            this.f14639c.m9212a(b0Var, a3);
            TrackOutput tVar = this.f14639c;
            TimestampAdjuster l0Var = this.f14638b;
            synchronized (l0Var) {
                long j3 = l0Var.f26340d;
                if (j3 != -9223372036854775807L) {
                    j2 = l0Var.f26339c + j3;
                } else {
                    long j4 = l0Var.f26338b;
                    if (j4 != RecyclerView.FOREVER_NS) {
                        j = j4;
                    }
                }
                j = j2;
            }
            tVar.mo298c(j, 1, a3, 0, null);
        }
    }
}

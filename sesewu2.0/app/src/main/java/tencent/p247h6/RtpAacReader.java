package tencent.p247h6;

import java.util.Objects;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p216g6.RtpPayloadFormat;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableBitArray;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.h6.a */
/* loaded from: classes.dex */
public final class RtpAacReader implements RtpPayloadReader {

    /* renamed from: a */
    public final RtpPayloadFormat f10121a;

    /* renamed from: b */
    public final ParsableBitArray f10122b = new ParsableBitArray();

    /* renamed from: c */
    public final int f10123c;

    /* renamed from: d */
    public final int f10124d;

    /* renamed from: e */
    public final int f10125e;

    /* renamed from: f */
    public final int f10126f;

    /* renamed from: g */
    public long f10127g;

    /* renamed from: h */
    public TrackOutput f10128h;

    /* renamed from: i */
    public long f10129i;

    public RtpAacReader(RtpPayloadFormat oVar) {
        this.f10121a = oVar;
        this.f10123c = oVar.f9764b;
        String str = oVar.f9766d.get("mode");
        Objects.requireNonNull(str);
        if (AnimatorSetCompat.m2378C(str, "AAC-hbr")) {
            this.f10124d = 13;
            this.f10125e = 3;
        } else if (AnimatorSetCompat.m2378C(str, "AAC-lbr")) {
            this.f10124d = 6;
            this.f10125e = 2;
        } else {
            throw new UnsupportedOperationException("AAC mode not supported");
        }
        this.f10126f = this.f10125e + this.f10124d;
    }

    @Override // tencent.p247h6.RtpPayloadReader
    /* renamed from: a */
    public void mo8328a(long j, long j2) {
        this.f10127g = j;
        this.f10129i = j2;
    }

    @Override // tencent.p247h6.RtpPayloadReader
    /* renamed from: b */
    public void mo8327b(long j, int i) {
        this.f10127g = j;
    }

    @Override // tencent.p247h6.RtpPayloadReader
    /* renamed from: c */
    public void mo8326c(ParsableByteArray b0Var, long j, int i, boolean z) {
        Objects.requireNonNull(this.f10128h);
        short p = b0Var.m715p();
        int i2 = p / this.f10126f;
        long P = this.f10129i + C6958m0.m637P(j - this.f10127g, 1000000L, this.f10123c);
        ParsableBitArray a0Var = this.f10122b;
        Objects.requireNonNull(a0Var);
        a0Var.m741k(b0Var.f26283a, b0Var.f26285c);
        a0Var.m740l(b0Var.f26284b * 8);
        if (i2 == 1) {
            int g = this.f10122b.m745g(this.f10124d);
            this.f10122b.m738n(this.f10125e);
            this.f10128h.m9212a(b0Var, b0Var.m730a());
            if (z) {
                this.f10128h.mo298c(P, 1, g, 0, null);
                return;
            }
            return;
        }
        b0Var.m731F((p + 7) / 8);
        long j2 = P;
        for (int i3 = 0; i3 < i2; i3++) {
            int g2 = this.f10122b.m745g(this.f10124d);
            this.f10122b.m738n(this.f10125e);
            this.f10128h.m9212a(b0Var, g2);
            this.f10128h.mo298c(j2, 1, g2, 0, null);
            j2 += C6958m0.m637P(i2, 1000000L, this.f10123c);
        }
    }

    @Override // tencent.p247h6.RtpPayloadReader
    /* renamed from: d */
    public void mo8325d(ExtractorOutput iVar, int i) {
        TrackOutput q = iVar.mo328q(i, 1);
        this.f10128h = q;
        q.mo297d(this.f10121a.f9765c);
    }
}

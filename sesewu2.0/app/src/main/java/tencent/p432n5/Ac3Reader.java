package tencent.p432n5;

import androidx.recyclerview.widget.RecyclerView;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p432n5.TsPayloadReader;
import tencent.p679v4.Format;
import tencent.p681v6.C5817h0;
import tencent.p741x4.Ac3Util;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableBitArray;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n5.g */
/* loaded from: classes.dex */
public final class Ac3Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public final ParsableBitArray f14344a;

    /* renamed from: b */
    public final ParsableByteArray f14345b;

    /* renamed from: c */
    public final String f14346c;

    /* renamed from: d */
    public String f14347d;

    /* renamed from: e */
    public TrackOutput f14348e;

    /* renamed from: f */
    public int f14349f = 0;

    /* renamed from: g */
    public int f14350g;

    /* renamed from: h */
    public boolean f14351h;

    /* renamed from: i */
    public long f14352i;

    /* renamed from: j */
    public Format f14353j;

    /* renamed from: k */
    public int f14354k;

    /* renamed from: l */
    public long f14355l;

    public Ac3Reader(String str) {
        ParsableBitArray a0Var = new ParsableBitArray(new byte[RecyclerView.AbstractC0155d0.FLAG_IGNORE]);
        this.f14344a = a0Var;
        this.f14345b = new ParsableByteArray(a0Var.f26278a);
        this.f14346c = str;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: a */
    public void mo6846a() {
        this.f14349f = 0;
        this.f14350g = 0;
        this.f14351h = false;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: c */
    public void mo6845c(ParsableByteArray b0Var) {
        boolean z;
        C5817h0.m2418v(this.f14348e);
        while (b0Var.m730a() > 0) {
            int i = this.f14349f;
            boolean z2 = true;
            if (i == 0) {
                while (true) {
                    if (b0Var.m730a() <= 0) {
                        z = false;
                        break;
                    } else if (!this.f14351h) {
                        this.f14351h = b0Var.m711t() == 11;
                    } else {
                        int t = b0Var.m711t();
                        if (t == 119) {
                            this.f14351h = false;
                            z = true;
                            break;
                        }
                        this.f14351h = t == 11;
                    }
                }
                if (z) {
                    this.f14349f = 1;
                    byte[] bArr = this.f14345b.f26283a;
                    bArr[0] = 11;
                    bArr[1] = 119;
                    this.f14350g = 2;
                }
            } else if (i == 1) {
                byte[] bArr2 = this.f14345b.f26283a;
                int min = Math.min(b0Var.m730a(), 128 - this.f14350g);
                System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr2, this.f14350g, min);
                b0Var.f26284b += min;
                int i2 = this.f14350g + min;
                this.f14350g = i2;
                if (i2 != 128) {
                    z2 = false;
                }
                if (z2) {
                    this.f14344a.m740l(0);
                    Ac3Util.C6700b b = Ac3Util.m1431b(this.f14344a);
                    Format y0Var = this.f14353j;
                    if (y0Var == null || b.f25031c != y0Var.f22218y || b.f25030b != y0Var.f22219z || !C6958m0.m628a(b.f25029a, y0Var.f22205l)) {
                        Format.C5784b bVar = new Format.C5784b();
                        bVar.f22224a = this.f14347d;
                        bVar.f22234k = b.f25029a;
                        bVar.f22247x = b.f25031c;
                        bVar.f22248y = b.f25030b;
                        bVar.f22226c = this.f14346c;
                        Format a = bVar.m2579a();
                        this.f14353j = a;
                        this.f14348e.mo297d(a);
                    }
                    this.f14354k = b.f25032d;
                    this.f14352i = (b.f25033e * 1000000) / this.f14353j.f22219z;
                    this.f14345b.m732E(0);
                    this.f14348e.m9212a(this.f14345b, RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                    this.f14349f = 2;
                }
            } else if (i == 2) {
                int min2 = Math.min(b0Var.m730a(), this.f14354k - this.f14350g);
                this.f14348e.m9212a(b0Var, min2);
                int i3 = this.f14350g + min2;
                this.f14350g = i3;
                int i4 = this.f14354k;
                if (i3 == i4) {
                    this.f14348e.mo298c(this.f14355l, 1, i4, 0, null);
                    this.f14355l += this.f14352i;
                    this.f14349f = 0;
                }
            }
        }
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: d */
    public void mo6844d() {
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: e */
    public void mo6843e(long j, int i) {
        this.f14355l = j;
    }

    @Override // tencent.p432n5.ElementaryStreamReader
    /* renamed from: f */
    public void mo6842f(ExtractorOutput iVar, TsPayloadReader.C3400d dVar) {
        dVar.m6870a();
        this.f14347d = dVar.m6869b();
        this.f14348e = iVar.mo328q(dVar.m6868c(), 1);
    }
}

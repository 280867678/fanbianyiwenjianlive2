package tencent.p370l5;

import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p120d5.ExtractorInput;
import tencent.p676v1.C5708a;
import tencent.p679v4.ParserException;
import tencent.p681v6.C5817h0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.l5.f */
/* loaded from: classes.dex */
public final class OggPageHeader {

    /* renamed from: a */
    public int f13103a;

    /* renamed from: b */
    public int f13104b;

    /* renamed from: c */
    public long f13105c;

    /* renamed from: d */
    public int f13106d;

    /* renamed from: e */
    public int f13107e;

    /* renamed from: f */
    public int f13108f;

    /* renamed from: g */
    public final int[] f13109g = new int[NeuQuant.maxnetpos];

    /* renamed from: h */
    public final ParsableByteArray f13110h = new ParsableByteArray((int) NeuQuant.maxnetpos);

    /* renamed from: a */
    public boolean m7244a(ExtractorInput hVar, boolean z) {
        int i;
        m7243b();
        this.f13110h.m736A(27);
        if (!C5708a.m2876p0(hVar, this.f13110h.f26283a, 0, 27, z) || this.f13110h.m710u() != 1332176723) {
            return false;
        }
        int t = this.f13110h.m711t();
        this.f13103a = t;
        if (t == 0) {
            this.f13104b = this.f13110h.m711t();
            ParsableByteArray b0Var = this.f13110h;
            byte[] bArr = b0Var.f26283a;
            int i2 = b0Var.f26284b + 1;
            b0Var.f26284b = i2;
            int i3 = i2 + 1;
            b0Var.f26284b = i3;
            int i4 = i3 + 1;
            b0Var.f26284b = i4;
            int i5 = i4 + 1;
            b0Var.f26284b = i5;
            int i6 = i5 + 1;
            b0Var.f26284b = i6;
            int i7 = i6 + 1;
            b0Var.f26284b = i7;
            int i8 = i7 + 1;
            b0Var.f26284b = i8;
            b0Var.f26284b = i8 + 1;
            this.f13105c = (bArr[i] & 255) | ((bArr[i2] & 255) << 8) | ((bArr[i3] & 255) << 16) | ((bArr[i4] & 255) << 24) | ((bArr[i5] & 255) << 32) | ((bArr[i6] & 255) << 40) | ((bArr[i7] & 255) << 48) | ((bArr[i8] & 255) << 56);
            b0Var.m721j();
            this.f13110h.m721j();
            this.f13110h.m721j();
            int t2 = this.f13110h.m711t();
            this.f13106d = t2;
            this.f13107e = t2 + 27;
            this.f13110h.m736A(t2);
            if (!C5708a.m2876p0(hVar, this.f13110h.f26283a, 0, this.f13106d, z)) {
                return false;
            }
            for (int i9 = 0; i9 < this.f13106d; i9++) {
                this.f13109g[i9] = this.f13110h.m711t();
                this.f13108f += this.f13109g[i9];
            }
            return true;
        } else if (z) {
            return false;
        } else {
            throw new ParserException("unsupported bit stream revision");
        }
    }

    /* renamed from: b */
    public void m7243b() {
        this.f13103a = 0;
        this.f13104b = 0;
        this.f13105c = 0L;
        this.f13106d = 0;
        this.f13107e = 0;
        this.f13108f = 0;
    }

    /* renamed from: c */
    public boolean m7242c(ExtractorInput hVar, long j) {
        int i;
        C5817h0.m2460f(hVar.mo8333t() == hVar.mo8336p());
        this.f13110h.m736A(4);
        while (true) {
            i = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
            if ((i == 0 || hVar.mo8333t() + 4 < j) && C5708a.m2876p0(hVar, this.f13110h.f26283a, 0, 4, true)) {
                this.f13110h.m732E(0);
                if (this.f13110h.m710u() == 1332176723) {
                    hVar.mo8339j();
                    return true;
                }
                hVar.mo8338k(1);
            }
        }
        do {
            if (i != 0 && hVar.mo8333t() >= j) {
                break;
            }
        } while (hVar.mo8342e(1) != -1);
        return false;
    }
}

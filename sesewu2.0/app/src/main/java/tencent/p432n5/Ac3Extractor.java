package tencent.p432n5;

import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.PositionHolder;
import tencent.p120d5.SeekMap;
import tencent.p432n5.TsPayloadReader;
import tencent.p741x4.Ac3Util;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n5.f */
/* loaded from: classes.dex */
public final class Ac3Extractor implements Extractor {

    /* renamed from: a */
    public final Ac3Reader f14337a = new Ac3Reader(null);

    /* renamed from: b */
    public final ParsableByteArray f14338b = new ParsableByteArray(2786);

    /* renamed from: c */
    public boolean f14339c;

    static {
        C3388a aVar = C3388a.f14297a;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        this.f14339c = false;
        this.f14337a.mo6846a();
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        this.f14337a.mo6842f(iVar, new TsPayloadReader.C3400d(Integer.MIN_VALUE, 0, 1));
        iVar.mo332g();
        iVar.mo333a(new SeekMap.C1491b(-9223372036854775807L, 0L));
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public boolean mo6423e(ExtractorInput hVar) {
        int i;
        ParsableByteArray b0Var = new ParsableByteArray(10);
        int i2 = 0;
        while (true) {
            hVar.mo8335r(b0Var.f26283a, 0, 10);
            b0Var.m732E(0);
            if (b0Var.m709v() != 4801587) {
                break;
            }
            b0Var.m731F(3);
            int s = b0Var.m712s();
            i2 += s + 10;
            hVar.mo8334s(s);
        }
        hVar.mo8339j();
        hVar.mo8334s(i2);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            hVar.mo8335r(b0Var.f26283a, 0, 6);
            b0Var.m732E(0);
            if (b0Var.m706y() != 2935) {
                hVar.mo8339j();
                i4++;
                if (i4 - i2 >= 8192) {
                    return false;
                }
                hVar.mo8334s(i4);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = b0Var.f26283a;
                if (bArr.length < 6) {
                    i = -1;
                } else {
                    if (((bArr[5] & 248) >> 3) > 10) {
                        i = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                    } else {
                        i = Ac3Util.m1432a((bArr[4] & 192) >> 6, bArr[4] & 63);
                    }
                }
                if (i == -1) {
                    return false;
                }
                hVar.mo8334s(i - 6);
            }
        }
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    public int mo6422h(ExtractorInput hVar, PositionHolder qVar) {
        int c = hVar.mo225c(this.f14338b.f26283a, 0, 2786);
        if (c == -1) {
            return -1;
        }
        this.f14338b.m732E(0);
        this.f14338b.m733D(c);
        if (!this.f14339c) {
            this.f14337a.f14355l = 0L;
            this.f14339c = true;
        }
        this.f14337a.mo6845c(this.f14338b);
        return 0;
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }
}

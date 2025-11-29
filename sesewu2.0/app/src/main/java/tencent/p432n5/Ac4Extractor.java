package tencent.p432n5;

import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.PositionHolder;
import tencent.p120d5.SeekMap;
import tencent.p432n5.TsPayloadReader;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.n5.h */
/* loaded from: classes.dex */
public final class Ac4Extractor implements Extractor {

    /* renamed from: a */
    public final Ac4Reader f14365a = new Ac4Reader(null);

    /* renamed from: b */
    public final ParsableByteArray f14366b = new ParsableByteArray(16384);

    /* renamed from: c */
    public boolean f14367c;

    static {
        C3389b bVar = C3389b.f14306a;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        this.f14367c = false;
        this.f14365a.mo6846a();
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        this.f14365a.mo6842f(iVar, new TsPayloadReader.C3400d(Integer.MIN_VALUE, 0, 1));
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
            int i5 = 7;
            hVar.mo8335r(b0Var.f26283a, 0, 7);
            b0Var.m732E(0);
            int y = b0Var.m706y();
            if (y == 44096 || y == 44097) {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = b0Var.f26283a;
                if (bArr.length < 7) {
                    i = -1;
                } else {
                    int i6 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i6 == 65535) {
                        i6 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i5 = 4;
                    }
                    if (y == 44097) {
                        i5 += 2;
                    }
                    i = i6 + i5;
                }
                if (i == -1) {
                    return false;
                }
                hVar.mo8334s(i - 7);
            } else {
                hVar.mo8339j();
                i4++;
                if (i4 - i2 >= 8192) {
                    return false;
                }
                hVar.mo8334s(i4);
                i3 = 0;
            }
        }
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    public int mo6422h(ExtractorInput hVar, PositionHolder qVar) {
        int c = hVar.mo225c(this.f14366b.f26283a, 0, 16384);
        if (c == -1) {
            return -1;
        }
        this.f14366b.m732E(0);
        this.f14366b.m733D(c);
        if (!this.f14367c) {
            this.f14365a.f14404m = 0L;
            this.f14367c = true;
        }
        this.f14365a.mo6845c(this.f14366b);
        return 0;
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }
}

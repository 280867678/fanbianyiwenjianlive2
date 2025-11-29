package tencent.p120d5;

import java.io.EOFException;
import tencent.p525q5.Metadata;
import tencent.p680v5.Id3Decoder;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.d5.o */
/* loaded from: classes.dex */
public final class Id3Peeker {

    /* renamed from: a */
    public final ParsableByteArray f7284a = new ParsableByteArray(10);

    /* renamed from: a */
    public Metadata m9213a(ExtractorInput hVar, Id3Decoder.AbstractC5799a aVar) {
        Metadata aVar2 = null;
        int i = 0;
        while (true) {
            try {
                hVar.mo8335r(this.f7284a.f26283a, 0, 10);
                this.f7284a.m732E(0);
                if (this.f7284a.m709v() != 4801587) {
                    break;
                }
                this.f7284a.m731F(3);
                int s = this.f7284a.m712s();
                int i2 = s + 10;
                if (aVar2 == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.f7284a.f26283a, 0, bArr, 0, 10);
                    hVar.mo8335r(bArr, 10, s);
                    aVar2 = new Id3Decoder(aVar).m2555d(bArr, i2);
                } else {
                    hVar.mo8334s(s);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        hVar.mo8339j();
        hVar.mo8334s(i);
        return aVar2;
    }
}

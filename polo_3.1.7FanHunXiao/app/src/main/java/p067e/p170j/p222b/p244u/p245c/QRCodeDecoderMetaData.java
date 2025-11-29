package p067e.p170j.p222b.p244u.p245c;

import p067e.p170j.p222b.ResultPoint;

/* renamed from: e.j.b.u.c.f */
/* loaded from: classes.dex */
public final class QRCodeDecoderMetaData {

    /* renamed from: a */
    public final boolean f16989a;

    public QRCodeDecoderMetaData(boolean z) {
        this.f16989a = z;
    }

    /* renamed from: a */
    public void m5244a(ResultPoint[] kVarArr) {
        if (this.f16989a && kVarArr != null && kVarArr.length >= 3) {
            ResultPoint kVar = kVarArr[0];
            kVarArr[0] = kVarArr[2];
            kVarArr[2] = kVar;
        }
    }
}

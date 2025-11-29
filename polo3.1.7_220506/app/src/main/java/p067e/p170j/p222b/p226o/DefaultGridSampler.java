package p067e.p170j.p222b.p226o;

import com.google.zxing.NotFoundException;

/* renamed from: e.j.b.o.e */
/* loaded from: classes.dex */
public final class DefaultGridSampler extends GridSampler {
    @Override // p067e.p170j.p222b.p226o.GridSampler
    /* renamed from: a */
    public BitMatrix mo5785a(BitMatrix bVar, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) throws NotFoundException {
        return mo5784a(bVar, i, i2, PerspectiveTransform.m5775a(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16));
    }

    @Override // p067e.p170j.p222b.p226o.GridSampler
    /* renamed from: a */
    public BitMatrix mo5784a(BitMatrix bVar, int i, int i2, PerspectiveTransform jVar) throws NotFoundException {
        if (i <= 0 || i2 <= 0) {
            throw NotFoundException.getNotFoundInstance();
        }
        BitMatrix bVar2 = new BitMatrix(i, i2);
        float[] fArr = new float[i * 2];
        for (int i3 = 0; i3 < i2; i3++) {
            int length = fArr.length;
            float f = i3 + 0.5f;
            for (int i4 = 0; i4 < length; i4 += 2) {
                fArr[i4] = (i4 / 2) + 0.5f;
                fArr[i4 + 1] = f;
            }
            jVar.m5773a(fArr);
            GridSampler.m5783a(bVar, fArr);
            for (int i5 = 0; i5 < length; i5 += 2) {
                try {
                    if (bVar.m5816b((int) fArr[i5], (int) fArr[i5 + 1])) {
                        bVar2.m5813c(i5 / 2, i3);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw NotFoundException.getNotFoundInstance();
                }
            }
        }
        return bVar2;
    }
}

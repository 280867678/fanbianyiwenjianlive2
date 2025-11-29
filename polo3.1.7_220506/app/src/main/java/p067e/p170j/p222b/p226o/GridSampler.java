package p067e.p170j.p222b.p226o;

import com.google.zxing.NotFoundException;

/* renamed from: e.j.b.o.h */
/* loaded from: classes.dex */
public abstract class GridSampler {

    /* renamed from: a */
    public static GridSampler f16693a = new DefaultGridSampler();

    /* renamed from: a */
    public static GridSampler m5786a() {
        return f16693a;
    }

    /* renamed from: a */
    public abstract BitMatrix mo5785a(BitMatrix bVar, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) throws NotFoundException;

    /* renamed from: a */
    public abstract BitMatrix mo5784a(BitMatrix bVar, int i, int i2, PerspectiveTransform jVar) throws NotFoundException;

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m5783a(BitMatrix bVar, float[] fArr) throws NotFoundException {
        int f = bVar.m5810f();
        int d = bVar.m5812d();
        boolean z = true;
        for (int i = 0; i < fArr.length && z; i += 2) {
            int i2 = (int) fArr[i];
            int i3 = i + 1;
            int i4 = (int) fArr[i3];
            if (i2 < -1 || i2 > f || i4 < -1 || i4 > d) {
                throw NotFoundException.getNotFoundInstance();
            }
            if (i2 == -1) {
                fArr[i] = 0.0f;
            } else if (i2 == f) {
                fArr[i] = f - 1;
            } else {
                z = false;
                if (i4 != -1) {
                    fArr[i3] = 0.0f;
                } else if (i4 == d) {
                    fArr[i3] = d - 1;
                }
                z = true;
            }
            z = true;
            if (i4 != -1) {
            }
            z = true;
        }
        boolean z2 = true;
        for (int length = fArr.length - 2; length >= 0 && z2; length -= 2) {
            int i5 = (int) fArr[length];
            int i6 = length + 1;
            int i7 = (int) fArr[i6];
            if (i5 < -1 || i5 > f || i7 < -1 || i7 > d) {
                throw NotFoundException.getNotFoundInstance();
            }
            if (i5 == -1) {
                fArr[length] = 0.0f;
            } else if (i5 == f) {
                fArr[length] = f - 1;
            } else {
                z2 = false;
                if (i7 != -1) {
                    fArr[i6] = 0.0f;
                } else if (i7 == d) {
                    fArr[i6] = d - 1;
                }
                z2 = true;
            }
            z2 = true;
            if (i7 != -1) {
            }
            z2 = true;
        }
    }
}

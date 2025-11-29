package p063c.p118i.p195d.p207x.p208r;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.p207x.AbstractC2987k;

/* renamed from: c.i.d.x.r.a */
/* loaded from: classes.dex */
public abstract class AbstractC2994a extends AbstractC2987k {

    /* renamed from: b */
    private final int[] f12652b;

    /* renamed from: e */
    private final int[] f12655e;

    /* renamed from: f */
    private final int[] f12656f;

    /* renamed from: a */
    private final int[] f12651a = new int[4];

    /* renamed from: c */
    private final float[] f12653c = new float[4];

    /* renamed from: d */
    private final float[] f12654d = new float[4];

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC2994a() {
        int[] iArr = new int[8];
        this.f12652b = iArr;
        this.f12655e = new int[iArr.length / 2];
        this.f12656f = new int[iArr.length / 2];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public static void m14276g(int[] iArr, float[] fArr) {
        int i = 0;
        float f = fArr[0];
        for (int i2 = 1; i2 < iArr.length; i2++) {
            if (fArr[i2] < f) {
                f = fArr[i2];
                i = i2;
            }
        }
        iArr[i] = iArr[i] - 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: n */
    public static void m14277n(int[] iArr, float[] fArr) {
        int i = 0;
        float f = fArr[0];
        for (int i2 = 1; i2 < iArr.length; i2++) {
            if (fArr[i2] > f) {
                f = fArr[i2];
                i = i2;
            }
        }
        iArr[i] = iArr[i] + 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: o */
    public static boolean m14278o(int[] iArr) {
        int i;
        float f = (iArr[0] + iArr[1]) / ((iArr[2] + i) + iArr[3]);
        if (f >= 0.7916667f && f <= 0.89285713f) {
            int i2 = SubsamplingScaleImageView.TILE_SIZE_AUTO;
            int i3 = Integer.MIN_VALUE;
            for (int i4 : iArr) {
                if (i4 > i3) {
                    i3 = i4;
                }
                if (i4 < i2) {
                    i2 = i4;
                }
            }
            if (i3 < i2 * 10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: p */
    public static int m14279p(int[] iArr, int[][] iArr2) {
        for (int i = 0; i < iArr2.length; i++) {
            if (AbstractC2987k.m14237d(iArr, iArr2[i], 0.45f) < 0.2f) {
                return i;
            }
        }
        throw C2922j.m13963a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public final int[] mo10289h() {
        return this.f12652b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public final int[] mo10290i() {
        return this.f12651a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public final int[] mo10291j() {
        return this.f12656f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public final float[] mo10292k() {
        return this.f12654d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public final int[] mo10293l() {
        return this.f12655e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public final float[] mo10294m() {
        return this.f12653c;
    }
}

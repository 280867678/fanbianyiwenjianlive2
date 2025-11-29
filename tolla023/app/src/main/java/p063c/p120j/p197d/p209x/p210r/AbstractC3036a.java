package p063c.p120j.p197d.p209x.p210r;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import p063c.p120j.p197d.C2964j;
import p063c.p120j.p197d.p209x.AbstractC3029k;

/* renamed from: c.j.d.x.r.a */
/* loaded from: classes.dex */
public abstract class AbstractC3036a extends AbstractC3029k {

    /* renamed from: b */
    private final int[] f12686b;

    /* renamed from: e */
    private final int[] f12689e;

    /* renamed from: f */
    private final int[] f12690f;

    /* renamed from: a */
    private final int[] f12685a = new int[4];

    /* renamed from: c */
    private final float[] f12687c = new float[4];

    /* renamed from: d */
    private final float[] f12688d = new float[4];

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC3036a() {
        int[] iArr = new int[8];
        this.f12686b = iArr;
        this.f12689e = new int[iArr.length / 2];
        this.f12690f = new int[iArr.length / 2];
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public static void m16476g(int[] iArr, float[] fArr) {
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
    public static void m16469n(int[] iArr, float[] fArr) {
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
    public static boolean m16468o(int[] iArr) {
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
    public static int m16467p(int[] iArr, int[][] iArr2) {
        for (int i = 0; i < iArr2.length; i++) {
            if (AbstractC3029k.m16503d(iArr, iArr2[i], 0.45f) < 0.2f) {
                return i;
            }
        }
        throw C2964j.m16756a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public final int[] m16475h() {
        return this.f12686b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public final int[] m16474i() {
        return this.f12685a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: j */
    public final int[] m16473j() {
        return this.f12690f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public final float[] m16472k() {
        return this.f12688d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public final int[] m16471l() {
        return this.f12689e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public final float[] m16470m() {
        return this.f12687c;
    }
}

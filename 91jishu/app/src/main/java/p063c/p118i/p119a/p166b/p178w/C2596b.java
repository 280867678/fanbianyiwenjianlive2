package p063c.p118i.p119a.p166b.p178w;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.util.StateSet;
import p006b.p028g.p029d.C1017a;

/* renamed from: c.i.a.b.w.b */
/* loaded from: classes.dex */
public class C2596b {

    /* renamed from: a */
    public static final boolean f11827a;

    /* renamed from: b */
    private static final int[] f11828b;

    /* renamed from: c */
    private static final int[] f11829c;

    /* renamed from: d */
    private static final int[] f11830d;

    /* renamed from: e */
    private static final int[] f11831e;

    /* renamed from: f */
    private static final int[] f11832f;

    /* renamed from: g */
    private static final int[] f11833g;

    /* renamed from: h */
    private static final int[] f11834h;

    /* renamed from: i */
    private static final int[] f11835i;

    /* renamed from: j */
    private static final int[] f11836j;

    /* renamed from: k */
    private static final int[] f11837k;

    /* renamed from: l */
    static final String f11838l;

    static {
        f11827a = Build.VERSION.SDK_INT >= 21;
        f11828b = new int[]{16842919};
        f11829c = new int[]{16843623, 16842908};
        f11830d = new int[]{16842908};
        f11831e = new int[]{16843623};
        f11832f = new int[]{16842913, 16842919};
        f11833g = new int[]{16842913, 16843623, 16842908};
        f11834h = new int[]{16842913, 16842908};
        f11835i = new int[]{16842913, 16843623};
        f11836j = new int[]{16842913};
        f11837k = new int[]{16842910, 16842919};
        f11838l = C2596b.class.getSimpleName();
    }

    private C2596b() {
    }

    /* renamed from: a */
    public static ColorStateList m16621a(ColorStateList colorStateList) {
        if (f11827a) {
            return new ColorStateList(new int[][]{f11836j, StateSet.NOTHING}, new int[]{m16619c(colorStateList, f11832f), m16619c(colorStateList, f11828b)});
        }
        int[] iArr = f11832f;
        int[] iArr2 = f11833g;
        int[] iArr3 = f11834h;
        int[] iArr4 = f11835i;
        int[] iArr5 = f11828b;
        int[] iArr6 = f11829c;
        int[] iArr7 = f11830d;
        int[] iArr8 = f11831e;
        return new ColorStateList(new int[][]{iArr, iArr2, iArr3, iArr4, f11836j, iArr5, iArr6, iArr7, iArr8, StateSet.NOTHING}, new int[]{m16619c(colorStateList, iArr), m16619c(colorStateList, iArr2), m16619c(colorStateList, iArr3), m16619c(colorStateList, iArr4), 0, m16619c(colorStateList, iArr5), m16619c(colorStateList, iArr6), m16619c(colorStateList, iArr7), m16619c(colorStateList, iArr8), 0});
    }

    @TargetApi(21)
    /* renamed from: b */
    private static int m16620b(int i) {
        return C1017a.m22022e(i, Math.min(Color.alpha(i) * 2, 255));
    }

    /* renamed from: c */
    private static int m16619c(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f11827a ? m16620b(colorForState) : colorForState;
    }

    /* renamed from: d */
    public static ColorStateList m16618d(ColorStateList colorStateList) {
        if (colorStateList != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 22 && i <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f11837k, 0)) != 0) {
                Log.w(f11838l, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
            }
            return colorStateList;
        }
        return ColorStateList.valueOf(0);
    }

    /* renamed from: e */
    public static boolean m16617e(int[] iArr) {
        boolean z = false;
        boolean z2 = false;
        for (int i : iArr) {
            if (i == 16842910) {
                z = true;
            } else if (i == 16842908 || i == 16842919 || i == 16843623) {
                z2 = true;
            }
        }
        return z && z2;
    }
}

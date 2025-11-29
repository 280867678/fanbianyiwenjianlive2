package p063c.p118i.p119a.p166b.p178w;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.util.StateSet;
import p006b.p028g.p029d.C0999a;

/* renamed from: c.i.a.b.w.b */
/* loaded from: classes.dex */
public class C2578b {

    /* renamed from: a */
    public static final boolean f11821a;

    /* renamed from: b */
    private static final int[] f11822b;

    /* renamed from: c */
    private static final int[] f11823c;

    /* renamed from: d */
    private static final int[] f11824d;

    /* renamed from: e */
    private static final int[] f11825e;

    /* renamed from: f */
    private static final int[] f11826f;

    /* renamed from: g */
    private static final int[] f11827g;

    /* renamed from: h */
    private static final int[] f11828h;

    /* renamed from: i */
    private static final int[] f11829i;

    /* renamed from: j */
    private static final int[] f11830j;

    /* renamed from: k */
    private static final int[] f11831k;

    /* renamed from: l */
    static final String f11832l;

    static {
        f11821a = Build.VERSION.SDK_INT >= 21;
        f11822b = new int[]{16842919};
        f11823c = new int[]{16843623, 16842908};
        f11824d = new int[]{16842908};
        f11825e = new int[]{16843623};
        f11826f = new int[]{16842913, 16842919};
        f11827g = new int[]{16842913, 16843623, 16842908};
        f11828h = new int[]{16842913, 16842908};
        f11829i = new int[]{16842913, 16843623};
        f11830j = new int[]{16842913};
        f11831k = new int[]{16842910, 16842919};
        f11832l = C2578b.class.getSimpleName();
    }

    private C2578b() {
    }

    /* renamed from: a */
    public static ColorStateList m12802a(ColorStateList colorStateList) {
        if (f11821a) {
            return new ColorStateList(new int[][]{f11830j, StateSet.NOTHING}, new int[]{m12804c(colorStateList, f11826f), m12804c(colorStateList, f11822b)});
        }
        int[] iArr = f11826f;
        int[] iArr2 = f11827g;
        int[] iArr3 = f11828h;
        int[] iArr4 = f11829i;
        int[] iArr5 = f11822b;
        int[] iArr6 = f11823c;
        int[] iArr7 = f11824d;
        int[] iArr8 = f11825e;
        return new ColorStateList(new int[][]{iArr, iArr2, iArr3, iArr4, f11830j, iArr5, iArr6, iArr7, iArr8, StateSet.NOTHING}, new int[]{m12804c(colorStateList, iArr), m12804c(colorStateList, iArr2), m12804c(colorStateList, iArr3), m12804c(colorStateList, iArr4), 0, m12804c(colorStateList, iArr5), m12804c(colorStateList, iArr6), m12804c(colorStateList, iArr7), m12804c(colorStateList, iArr8), 0});
    }

    @TargetApi(21)
    /* renamed from: b */
    private static int m12803b(int i) {
        return C0999a.m5763e(i, Math.min(Color.alpha(i) * 2, 255));
    }

    /* renamed from: c */
    private static int m12804c(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f11821a ? m12803b(colorForState) : colorForState;
    }

    /* renamed from: d */
    public static ColorStateList m12805d(ColorStateList colorStateList) {
        if (colorStateList != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 22 && i <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f11831k, 0)) != 0) {
                Log.w(f11832l, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
            }
            return colorStateList;
        }
        return ColorStateList.valueOf(0);
    }

    /* renamed from: e */
    public static boolean m12806e(int[] iArr) {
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

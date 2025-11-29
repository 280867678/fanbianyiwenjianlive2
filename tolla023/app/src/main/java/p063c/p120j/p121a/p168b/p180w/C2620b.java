package p063c.p120j.p121a.p168b.p180w;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.util.StateSet;
import p006b.p028g.p029d.C1025a;

/* renamed from: c.j.a.b.w.b */
/* loaded from: classes.dex */
public class C2620b {

    /* renamed from: a */
    public static final boolean f11855a;

    /* renamed from: b */
    private static final int[] f11856b;

    /* renamed from: c */
    private static final int[] f11857c;

    /* renamed from: d */
    private static final int[] f11858d;

    /* renamed from: e */
    private static final int[] f11859e;

    /* renamed from: f */
    private static final int[] f11860f;

    /* renamed from: g */
    private static final int[] f11861g;

    /* renamed from: h */
    private static final int[] f11862h;

    /* renamed from: i */
    private static final int[] f11863i;

    /* renamed from: j */
    private static final int[] f11864j;

    /* renamed from: k */
    private static final int[] f11865k;

    /* renamed from: l */
    static final String f11866l;

    static {
        f11855a = Build.VERSION.SDK_INT >= 21;
        f11856b = new int[]{16842919};
        f11857c = new int[]{16843623, 16842908};
        f11858d = new int[]{16842908};
        f11859e = new int[]{16843623};
        f11860f = new int[]{16842913, 16842919};
        f11861g = new int[]{16842913, 16843623, 16842908};
        f11862h = new int[]{16842913, 16842908};
        f11863i = new int[]{16842913, 16843623};
        f11864j = new int[]{16842913};
        f11865k = new int[]{16842910, 16842919};
        f11866l = C2620b.class.getSimpleName();
    }

    private C2620b() {
    }

    /* renamed from: a */
    public static ColorStateList m17628a(ColorStateList colorStateList) {
        if (f11855a) {
            return new ColorStateList(new int[][]{f11864j, StateSet.NOTHING}, new int[]{m17626c(colorStateList, f11860f), m17626c(colorStateList, f11856b)});
        }
        int[] iArr = f11860f;
        int[] iArr2 = f11861g;
        int[] iArr3 = f11862h;
        int[] iArr4 = f11863i;
        int[] iArr5 = f11856b;
        int[] iArr6 = f11857c;
        int[] iArr7 = f11858d;
        int[] iArr8 = f11859e;
        return new ColorStateList(new int[][]{iArr, iArr2, iArr3, iArr4, f11864j, iArr5, iArr6, iArr7, iArr8, StateSet.NOTHING}, new int[]{m17626c(colorStateList, iArr), m17626c(colorStateList, iArr2), m17626c(colorStateList, iArr3), m17626c(colorStateList, iArr4), 0, m17626c(colorStateList, iArr5), m17626c(colorStateList, iArr6), m17626c(colorStateList, iArr7), m17626c(colorStateList, iArr8), 0});
    }

    @TargetApi(21)
    /* renamed from: b */
    private static int m17627b(int i) {
        return C1025a.m23067e(i, Math.min(Color.alpha(i) * 2, 255));
    }

    /* renamed from: c */
    private static int m17626c(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f11855a ? m17627b(colorForState) : colorForState;
    }

    /* renamed from: d */
    public static ColorStateList m17625d(ColorStateList colorStateList) {
        if (colorStateList != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 22 && i <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f11865k, 0)) != 0) {
                Log.w(f11866l, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
            }
            return colorStateList;
        }
        return ColorStateList.valueOf(0);
    }

    /* renamed from: e */
    public static boolean m17624e(int[] iArr) {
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

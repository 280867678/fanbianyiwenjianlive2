package b.b.a.a.v;

import a.h.d.a;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f2325a;

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f2326b;

    /* renamed from: c  reason: collision with root package name */
    public static final int[] f2327c;

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f2328d;

    /* renamed from: e  reason: collision with root package name */
    public static final int[] f2329e;

    /* renamed from: f  reason: collision with root package name */
    public static final int[] f2330f;

    /* renamed from: g  reason: collision with root package name */
    public static final int[] f2331g;
    public static final int[] h;
    public static final int[] i;
    public static final int[] j;
    public static final int[] k;
    public static final String l;

    static {
        f2325a = Build.VERSION.SDK_INT >= 21;
        f2326b = new int[]{16842919};
        f2327c = new int[]{16843623, 16842908};
        f2328d = new int[]{16842908};
        f2329e = new int[]{16843623};
        f2330f = new int[]{16842913, 16842919};
        f2331g = new int[]{16842913, 16843623, 16842908};
        h = new int[]{16842913, 16842908};
        i = new int[]{16842913, 16843623};
        j = new int[]{16842913};
        k = new int[]{16842910, 16842919};
        l = b.class.getSimpleName();
    }

    public static int a(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f2325a ? a.c(colorForState, Math.min(Color.alpha(colorForState) * 2, 255)) : colorForState;
    }

    public static ColorStateList b(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 22 && i2 <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(k, 0)) != 0) {
            Log.w(l, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }

    public static boolean c(int[] iArr) {
        boolean z = false;
        boolean z2 = false;
        for (int i2 : iArr) {
            if (i2 == 16842910) {
                z = true;
            } else if (i2 == 16842908 || i2 == 16842919 || i2 == 16843623) {
                z2 = true;
            }
        }
        return z && z2;
    }
}

package com.google.android.material.ripple;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.util.StateSet;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.graphics.ColorUtils;

/* loaded from: classes.dex */
public class RippleUtils {

    /* renamed from: a */
    public static final boolean f23320a;

    /* renamed from: b */
    public static final int[] f23321b;

    /* renamed from: c */
    public static final int[] f23322c;

    /* renamed from: d */
    public static final int[] f23323d;

    /* renamed from: e */
    public static final int[] f23324e;

    /* renamed from: f */
    public static final int[] f23325f;

    /* renamed from: g */
    public static final int[] f23326g;

    /* renamed from: h */
    public static final int[] f23327h;

    /* renamed from: i */
    public static final int[] f23328i;

    /* renamed from: j */
    public static final int[] f23329j;

    /* renamed from: k */
    public static final int[] f23330k;
    @VisibleForTesting

    /* renamed from: l */
    public static final String f23331l;

    static {
        f23320a = Build.VERSION.SDK_INT >= 21;
        f23321b = new int[]{16842919};
        f23322c = new int[]{16843623, 16842908};
        f23323d = new int[]{16842908};
        f23324e = new int[]{16843623};
        f23325f = new int[]{16842913, 16842919};
        f23326g = new int[]{16842913, 16843623, 16842908};
        f23327h = new int[]{16842913, 16842908};
        f23328i = new int[]{16842913, 16843623};
        f23329j = new int[]{16842913};
        f23330k = new int[]{16842910, 16842919};
        f23331l = RippleUtils.class.getSimpleName();
    }

    @NonNull
    /* renamed from: a */
    public static ColorStateList m20231a(@Nullable ColorStateList colorStateList) {
        if (f23320a) {
            return new ColorStateList(new int[][]{f23329j, StateSet.NOTHING}, new int[]{m20230a(colorStateList, f23325f), m20230a(colorStateList, f23321b)});
        }
        int[] iArr = f23325f;
        int[] iArr2 = f23326g;
        int[] iArr3 = f23327h;
        int[] iArr4 = f23328i;
        int[] iArr5 = f23321b;
        int[] iArr6 = f23322c;
        int[] iArr7 = f23323d;
        int[] iArr8 = f23324e;
        return new ColorStateList(new int[][]{iArr, iArr2, iArr3, iArr4, f23329j, iArr5, iArr6, iArr7, iArr8, StateSet.NOTHING}, new int[]{m20230a(colorStateList, iArr), m20230a(colorStateList, iArr2), m20230a(colorStateList, iArr3), m20230a(colorStateList, iArr4), 0, m20230a(colorStateList, iArr5), m20230a(colorStateList, iArr6), m20230a(colorStateList, iArr7), m20230a(colorStateList, iArr8), 0});
    }

    @NonNull
    /* renamed from: b */
    public static ColorStateList m20228b(@Nullable ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 22 && i <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f23330k, 0)) != 0) {
            Log.w(f23331l, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }

    /* renamed from: a */
    public static boolean m20229a(@NonNull int[] iArr) {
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

    @ColorInt
    /* renamed from: a */
    public static int m20230a(@Nullable ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f23320a ? m20232a(colorForState) : colorForState;
    }

    @ColorInt
    @TargetApi(21)
    /* renamed from: a */
    public static int m20232a(@ColorInt int i) {
        return ColorUtils.m40046c(i, Math.min(Color.alpha(i) * 2, 255));
    }
}

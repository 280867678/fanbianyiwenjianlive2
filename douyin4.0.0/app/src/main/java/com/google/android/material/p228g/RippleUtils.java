package com.google.android.material.p228g;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.StateSet;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.ColorUtils;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: com.google.android.material.g.a */
/* loaded from: classes.dex */
public class RippleUtils {

    /* renamed from: a */
    public static final boolean f24293a;

    /* renamed from: b */
    private static final int[] f24294b;

    /* renamed from: c */
    private static final int[] f24295c;

    /* renamed from: d */
    private static final int[] f24296d;

    /* renamed from: e */
    private static final int[] f24297e;

    /* renamed from: f */
    private static final int[] f24298f;

    /* renamed from: g */
    private static final int[] f24299g;

    /* renamed from: h */
    private static final int[] f24300h;

    /* renamed from: i */
    private static final int[] f24301i;

    /* renamed from: j */
    private static final int[] f24302j;

    static {
        f24293a = Build.VERSION.SDK_INT >= 21;
        f24294b = new int[]{16842919};
        f24295c = new int[]{16843623, 16842908};
        f24296d = new int[]{16842908};
        f24297e = new int[]{16843623};
        f24298f = new int[]{16842913, 16842919};
        f24299g = new int[]{16842913, 16843623, 16842908};
        f24300h = new int[]{16842913, 16842908};
        f24301i = new int[]{16842913, 16843623};
        f24302j = new int[]{16842913};
    }

    private RippleUtils() {
    }

    @NonNull
    /* renamed from: a */
    public static ColorStateList m17448a(@Nullable ColorStateList colorStateList) {
        if (f24293a) {
            return new ColorStateList(new int[][]{f24302j, StateSet.NOTHING}, new int[]{m17447a(colorStateList, f24298f), m17447a(colorStateList, f24294b)});
        }
        int[] iArr = f24298f;
        int[] iArr2 = f24299g;
        int[] iArr3 = f24300h;
        int[] iArr4 = f24301i;
        int[] iArr5 = f24294b;
        int[] iArr6 = f24295c;
        int[] iArr7 = f24296d;
        int[] iArr8 = f24297e;
        return new ColorStateList(new int[][]{iArr, iArr2, iArr3, iArr4, f24302j, iArr5, iArr6, iArr7, iArr8, StateSet.NOTHING}, new int[]{m17447a(colorStateList, iArr), m17447a(colorStateList, iArr2), m17447a(colorStateList, iArr3), m17447a(colorStateList, iArr4), 0, m17447a(colorStateList, iArr5), m17447a(colorStateList, iArr6), m17447a(colorStateList, iArr7), m17447a(colorStateList, iArr8), 0});
    }

    @ColorInt
    /* renamed from: a */
    private static int m17447a(@Nullable ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f24293a ? m17449a(colorForState) : colorForState;
    }

    @ColorInt
    @TargetApi(21)
    /* renamed from: a */
    private static int m17449a(@ColorInt int i) {
        return ColorUtils.m39529c(i, Math.min(Color.alpha(i) * 2, 255));
    }
}

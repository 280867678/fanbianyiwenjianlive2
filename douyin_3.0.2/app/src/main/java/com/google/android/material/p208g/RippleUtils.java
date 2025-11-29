package com.google.android.material.p208g;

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
    public static final boolean f22267a;

    /* renamed from: b */
    private static final int[] f22268b;

    /* renamed from: c */
    private static final int[] f22269c;

    /* renamed from: d */
    private static final int[] f22270d;

    /* renamed from: e */
    private static final int[] f22271e;

    /* renamed from: f */
    private static final int[] f22272f;

    /* renamed from: g */
    private static final int[] f22273g;

    /* renamed from: h */
    private static final int[] f22274h;

    /* renamed from: i */
    private static final int[] f22275i;

    /* renamed from: j */
    private static final int[] f22276j;

    static {
        f22267a = Build.VERSION.SDK_INT >= 21;
        f22268b = new int[]{16842919};
        f22269c = new int[]{16843623, 16842908};
        f22270d = new int[]{16842908};
        f22271e = new int[]{16843623};
        f22272f = new int[]{16842913, 16842919};
        f22273g = new int[]{16842913, 16843623, 16842908};
        f22274h = new int[]{16842913, 16842908};
        f22275i = new int[]{16842913, 16843623};
        f22276j = new int[]{16842913};
    }

    private RippleUtils() {
    }

    @NonNull
    /* renamed from: a */
    public static ColorStateList m14863a(@Nullable ColorStateList colorStateList) {
        if (f22267a) {
            return new ColorStateList(new int[][]{f22276j, StateSet.NOTHING}, new int[]{m14862a(colorStateList, f22272f), m14862a(colorStateList, f22268b)});
        }
        int[] iArr = f22272f;
        int[] iArr2 = f22273g;
        int[] iArr3 = f22274h;
        int[] iArr4 = f22275i;
        int[] iArr5 = f22268b;
        int[] iArr6 = f22269c;
        int[] iArr7 = f22270d;
        int[] iArr8 = f22271e;
        return new ColorStateList(new int[][]{iArr, iArr2, iArr3, iArr4, f22276j, iArr5, iArr6, iArr7, iArr8, StateSet.NOTHING}, new int[]{m14862a(colorStateList, iArr), m14862a(colorStateList, iArr2), m14862a(colorStateList, iArr3), m14862a(colorStateList, iArr4), 0, m14862a(colorStateList, iArr5), m14862a(colorStateList, iArr6), m14862a(colorStateList, iArr7), m14862a(colorStateList, iArr8), 0});
    }

    @ColorInt
    /* renamed from: a */
    private static int m14862a(@Nullable ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f22267a ? m14864a(colorForState) : colorForState;
    }

    @ColorInt
    @TargetApi(21)
    /* renamed from: a */
    private static int m14864a(@ColorInt int i) {
        return ColorUtils.m35743c(i, Math.min(Color.alpha(i) * 2, 255));
    }
}

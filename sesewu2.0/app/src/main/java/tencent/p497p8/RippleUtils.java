package tencent.p497p8;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.Log;
import android.util.StateSet;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p241h0.ColorUtils;

/* renamed from: tencent.p8.a */
/* loaded from: classes.dex */
public class RippleUtils {

    /* renamed from: a */
    public static final int[] f17140a = {16842919};

    /* renamed from: b */
    public static final int[] f17141b = {16843623, 16842908};

    /* renamed from: c */
    public static final int[] f17142c = {16842908};

    /* renamed from: d */
    public static final int[] f17143d = {16843623};

    /* renamed from: e */
    public static final int[] f17144e = {16842913, 16842919};

    /* renamed from: f */
    public static final int[] f17145f = {16842913, 16843623, 16842908};

    /* renamed from: g */
    public static final int[] f17146g = {16842913, 16842908};

    /* renamed from: h */
    public static final int[] f17147h = {16842913, 16843623};

    /* renamed from: i */
    public static final int[] f17148i = {16842913};

    /* renamed from: j */
    public static final int[] f17149j = {16842910, 16842919};

    /* renamed from: k */
    public static final String f17150k = RippleUtils.class.getSimpleName();

    /* renamed from: a */
    public static ColorStateList m4941a(ColorStateList colorStateList) {
        return new ColorStateList(new int[][]{f17148i, StateSet.NOTHING}, new int[]{m4940b(colorStateList, f17144e), m4940b(colorStateList, f17140a)});
    }

    /* renamed from: b */
    public static int m4940b(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return ColorUtils.m8382c(colorForState, Math.min(Color.alpha(colorForState) * 2, (int) NeuQuant.maxnetpos));
    }

    /* renamed from: c */
    public static ColorStateList m4939c(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return ColorStateList.valueOf(0);
        }
        if (Build.VERSION.SDK_INT <= 27 && Color.alpha(colorStateList.getDefaultColor()) == 0 && Color.alpha(colorStateList.getColorForState(f17149j, 0)) != 0) {
            Log.w(f17150k, "Use a non-transparent color for the default color as it will be used to finish ripple animations.");
        }
        return colorStateList;
    }

    /* renamed from: d */
    public static boolean m4938d(int[] iArr) {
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

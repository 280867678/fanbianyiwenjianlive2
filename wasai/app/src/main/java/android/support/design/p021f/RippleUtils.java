package android.support.design.p021f;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.support.p025v4.graphics.ColorUtils;
import android.util.StateSet;
import com.tencent.imsdk.TIMImageElem;

/* renamed from: android.support.design.f.a */
/* loaded from: classes.dex */
public class RippleUtils {

    /* renamed from: a */
    public static final boolean f928a;

    /* renamed from: b */
    private static final int[] f929b;

    /* renamed from: c */
    private static final int[] f930c;

    /* renamed from: d */
    private static final int[] f931d;

    /* renamed from: e */
    private static final int[] f932e;

    /* renamed from: f */
    private static final int[] f933f;

    /* renamed from: g */
    private static final int[] f934g;

    /* renamed from: h */
    private static final int[] f935h;

    /* renamed from: i */
    private static final int[] f936i;

    /* renamed from: j */
    private static final int[] f937j;

    static {
        f928a = Build.VERSION.SDK_INT >= 21;
        f929b = new int[]{16842919};
        f930c = new int[]{16843623, 16842908};
        f931d = new int[]{16842908};
        f932e = new int[]{16843623};
        f933f = new int[]{16842913, 16842919};
        f934g = new int[]{16842913, 16843623, 16842908};
        f935h = new int[]{16842913, 16842908};
        f936i = new int[]{16842913, 16843623};
        f937j = new int[]{16842913};
    }

    /* renamed from: a */
    public static ColorStateList m25511a(ColorStateList colorStateList) {
        if (f928a) {
            return new ColorStateList(new int[][]{f937j, StateSet.NOTHING}, new int[]{m25510a(colorStateList, f933f), m25510a(colorStateList, f929b)});
        }
        int[] iArr = f933f;
        int[] iArr2 = f934g;
        int[] iArr3 = f935h;
        int[] iArr4 = f936i;
        int[] iArr5 = f929b;
        int[] iArr6 = f930c;
        int[] iArr7 = f931d;
        int[] iArr8 = f932e;
        return new ColorStateList(new int[][]{iArr, iArr2, iArr3, iArr4, f937j, iArr5, iArr6, iArr7, iArr8, StateSet.NOTHING}, new int[]{m25510a(colorStateList, iArr), m25510a(colorStateList, iArr2), m25510a(colorStateList, iArr3), m25510a(colorStateList, iArr4), 0, m25510a(colorStateList, iArr5), m25510a(colorStateList, iArr6), m25510a(colorStateList, iArr7), m25510a(colorStateList, iArr8), 0});
    }

    /* renamed from: a */
    private static int m25510a(ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return f928a ? m25512a(colorForState) : colorForState;
    }

    @TargetApi(21)
    /* renamed from: a */
    private static int m25512a(int i) {
        return ColorUtils.m24231b(i, Math.min(Color.alpha(i) * 2, (int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN));
    }
}

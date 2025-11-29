package a.b.i.h;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.k;
import a.b.a.o0;
import a.b.v.d.b;
import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.util.StateSet;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: RippleUtils.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class a {
    public static final boolean USE_FRAMEWORK_RIPPLE;

    /* renamed from: a  reason: collision with root package name */
    private static final int[] f145a;

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f146b;

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f147c;

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f148d;

    /* renamed from: e  reason: collision with root package name */
    private static final int[] f149e;

    /* renamed from: f  reason: collision with root package name */
    private static final int[] f150f;

    /* renamed from: g  reason: collision with root package name */
    private static final int[] f151g;

    /* renamed from: h  reason: collision with root package name */
    private static final int[] f152h;

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f153i;

    static {
        USE_FRAMEWORK_RIPPLE = Build.VERSION.SDK_INT >= 21;
        f145a = new int[]{16842919};
        f146b = new int[]{16843623, 16842908};
        f147c = new int[]{16842908};
        f148d = new int[]{16843623};
        f149e = new int[]{16842913, 16842919};
        f150f = new int[]{16842913, 16843623, 16842908};
        f151g = new int[]{16842913, 16842908};
        f152h = new int[]{16842913, 16843623};
        f153i = new int[]{16842913};
    }

    private a() {
    }

    @g0
    public static ColorStateList a(@h0 ColorStateList colorStateList) {
        if (USE_FRAMEWORK_RIPPLE) {
            return new ColorStateList(new int[][]{f153i, StateSet.NOTHING}, new int[]{a(colorStateList, f149e), a(colorStateList, f145a)});
        }
        int[] iArr = f149e;
        int[] iArr2 = f150f;
        int[] iArr3 = f151g;
        int[] iArr4 = f152h;
        int[] iArr5 = f145a;
        int[] iArr6 = f146b;
        int[] iArr7 = f147c;
        int[] iArr8 = f148d;
        return new ColorStateList(new int[][]{iArr, iArr2, iArr3, iArr4, f153i, iArr5, iArr6, iArr7, iArr8, StateSet.NOTHING}, new int[]{a(colorStateList, iArr), a(colorStateList, iArr2), a(colorStateList, iArr3), a(colorStateList, iArr4), 0, a(colorStateList, iArr5), a(colorStateList, iArr6), a(colorStateList, iArr7), a(colorStateList, iArr8), 0});
    }

    @k
    private static int a(@h0 ColorStateList colorStateList, int[] iArr) {
        int colorForState = colorStateList != null ? colorStateList.getColorForState(iArr, colorStateList.getDefaultColor()) : 0;
        return USE_FRAMEWORK_RIPPLE ? a(colorForState) : colorForState;
    }

    @k
    @TargetApi(21)
    private static int a(@k int i2) {
        return b.d(i2, Math.min(Color.alpha(i2) * 2, (int) ISdkLite.REGION_UNSET));
    }
}

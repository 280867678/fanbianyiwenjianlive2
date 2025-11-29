package j.a.e.a;

import a.b.a.l0;
import a.b.v.d.b;
import a.b.w.a.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;

/* compiled from: SkinCompatThemeUtils.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f12831a = new ThreadLocal<>();

    /* renamed from: b  reason: collision with root package name */
    static final int[] f12832b = {-16842910};

    /* renamed from: c  reason: collision with root package name */
    static final int[] f12833c = {16842910};

    /* renamed from: d  reason: collision with root package name */
    static final int[] f12834d = {16842909};

    /* renamed from: e  reason: collision with root package name */
    static final int[] f12835e = {16842908};

    /* renamed from: f  reason: collision with root package name */
    static final int[] f12836f = {16843518};

    /* renamed from: g  reason: collision with root package name */
    static final int[] f12837g = {16843547};

    /* renamed from: h  reason: collision with root package name */
    static final int[] f12838h = {16843623};

    /* renamed from: i  reason: collision with root package name */
    static final int[] f12839i = {16843624};

    /* renamed from: j  reason: collision with root package name */
    static final int[] f12840j = {16843625};

    /* renamed from: k  reason: collision with root package name */
    static final int[] f12841k = {16842919};
    static final int[] l = {16842912};
    static final int[] m = {16842913};
    static final int[] n = {-16842919, -16842908};
    static final int[] o = new int[0];
    private static final int[] p = new int[1];
    private static final int[] q = {a.b.colorPrimary};
    private static final int[] r = {a.b.colorPrimaryDark};
    private static final int[] s = {a.b.colorAccent};

    public static int a(Context context) {
        return a(context, s);
    }

    public static int b(Context context) {
        return a(context, r);
    }

    public static int c(Context context) {
        return a(context, q);
    }

    @l0(api = 21)
    public static int d(Context context) {
        return a(context, new int[]{16843857});
    }

    public static int e(Context context) {
        return a(context, new int[]{16842806});
    }

    public static int f(Context context) {
        return a(context, new int[]{16842836});
    }

    private static int a(Context context, int[] iArr) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static int b(Context context, int i2) {
        int[] iArr = p;
        iArr[0] = i2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            int resourceId = obtainStyledAttributes.getResourceId(0, 0);
            if (resourceId != 0) {
                return d.a(context, resourceId);
            }
            return 0;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static ColorStateList c(Context context, int i2) {
        int[] iArr = p;
        iArr[0] = i2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            int resourceId = obtainStyledAttributes.getResourceId(0, 0);
            if (resourceId != 0) {
                return d.b(context, resourceId);
            }
            return null;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int a(Context context, int i2) {
        ColorStateList c2 = c(context, i2);
        if (c2 != null && c2.isStateful()) {
            return c2.getColorForState(f12832b, c2.getDefaultColor());
        }
        TypedValue a2 = a();
        context.getTheme().resolveAttribute(16842803, a2, true);
        return a(context, i2, a2.getFloat());
    }

    private static TypedValue a() {
        TypedValue typedValue = f12831a.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        f12831a.set(typedValue2);
        return typedValue2;
    }

    static int a(Context context, int i2, float f2) {
        int b2 = b(context, i2);
        return b.d(b2, Math.round(Color.alpha(b2) * f2));
    }
}

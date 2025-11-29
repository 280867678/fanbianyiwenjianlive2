package p063c.p118i.p119a.p166b.p177v;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import androidx.appcompat.widget.C0242g0;
import p006b.p007a.p008k.p009a.C0873a;

/* renamed from: c.i.a.b.v.c */
/* loaded from: classes.dex */
public class C2587c {
    /* renamed from: a */
    public static ColorStateList m16646a(Context context, TypedArray typedArray, int i) {
        int color;
        int resourceId;
        ColorStateList m22741c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (m22741c = C0873a.m22741c(context, resourceId)) == null) ? (Build.VERSION.SDK_INT > 15 || (color = typedArray.getColor(i, -1)) == -1) ? typedArray.getColorStateList(i) : ColorStateList.valueOf(color) : m22741c;
    }

    /* renamed from: b */
    public static ColorStateList m16645b(Context context, C0242g0 c0242g0, int i) {
        int m25720b;
        int m25708n;
        ColorStateList m22741c;
        return (!c0242g0.m25703s(i) || (m25708n = c0242g0.m25708n(i, 0)) == 0 || (m22741c = C0873a.m22741c(context, m25708n)) == null) ? (Build.VERSION.SDK_INT > 15 || (m25720b = c0242g0.m25720b(i, -1)) == -1) ? c0242g0.m25719c(i) : ColorStateList.valueOf(m25720b) : m22741c;
    }

    /* renamed from: c */
    public static int m16644c(Context context, TypedArray typedArray, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i, i2);
        }
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, i2);
        obtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    /* renamed from: d */
    public static Drawable m16643d(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable m22740d;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (m22740d = C0873a.m22740d(context, resourceId)) == null) ? typedArray.getDrawable(i) : m22740d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m16642e(TypedArray typedArray, int i, int i2) {
        return typedArray.hasValue(i) ? i : i2;
    }

    /* renamed from: f */
    public static C2588d m16641f(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return new C2588d(context, resourceId);
    }

    /* renamed from: g */
    public static boolean m16640g(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* renamed from: h */
    public static boolean m16639h(Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}

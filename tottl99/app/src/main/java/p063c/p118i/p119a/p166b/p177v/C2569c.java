package p063c.p118i.p119a.p166b.p177v;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import androidx.appcompat.widget.C0231g0;
import p006b.p007a.p008k.p009a.C0855a;

/* renamed from: c.i.a.b.v.c */
/* loaded from: classes.dex */
public class C2569c {
    /* renamed from: a */
    public static ColorStateList m12773a(Context context, TypedArray typedArray, int i) {
        int color;
        int resourceId;
        ColorStateList m4859c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (m4859c = C0855a.m4859c(context, resourceId)) == null) ? (Build.VERSION.SDK_INT > 15 || (color = typedArray.getColor(i, -1)) == -1) ? typedArray.getColorStateList(i) : ColorStateList.valueOf(color) : m4859c;
    }

    /* renamed from: b */
    public static ColorStateList m12774b(Context context, C0231g0 c0231g0, int i) {
        int mo1701b;
        int mo1713n;
        ColorStateList m4859c;
        return (!c0231g0.mo1718s(i) || (mo1713n = c0231g0.mo1713n(i, 0)) == 0 || (m4859c = C0855a.m4859c(context, mo1713n)) == null) ? (Build.VERSION.SDK_INT > 15 || (mo1701b = c0231g0.mo1701b(i, -1)) == -1) ? c0231g0.mo1702c(i) : ColorStateList.valueOf(mo1701b) : m4859c;
    }

    /* renamed from: c */
    public static int m12775c(Context context, TypedArray typedArray, int i, int i2) {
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
    public static Drawable m12776d(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable m4860d;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (m4860d = C0855a.m4860d(context, resourceId)) == null) ? typedArray.getDrawable(i) : m4860d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m12777e(TypedArray typedArray, int i, int i2) {
        return typedArray.hasValue(i) ? i : i2;
    }

    /* renamed from: f */
    public static C2570d m12778f(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return new C2570d(context, resourceId);
    }

    /* renamed from: g */
    public static boolean m12779g(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* renamed from: h */
    public static boolean m12780h(Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}

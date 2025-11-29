package p063c.p120j.p121a.p168b.p179v;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import androidx.appcompat.widget.C0242g0;
import p006b.p007a.p008k.p009a.C0881a;

/* renamed from: c.j.a.b.v.c */
/* loaded from: classes.dex */
public class C2611c {
    /* renamed from: a */
    public static ColorStateList m17653a(Context context, TypedArray typedArray, int i) {
        int color;
        int resourceId;
        ColorStateList m23786c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (m23786c = C0881a.m23786c(context, resourceId)) == null) ? (Build.VERSION.SDK_INT > 15 || (color = typedArray.getColor(i, -1)) == -1) ? typedArray.getColorStateList(i) : ColorStateList.valueOf(color) : m23786c;
    }

    /* renamed from: b */
    public static ColorStateList m17652b(Context context, C0242g0 c0242g0, int i) {
        int m26755b;
        int m26743n;
        ColorStateList m23786c;
        return (!c0242g0.m26738s(i) || (m26743n = c0242g0.m26743n(i, 0)) == 0 || (m23786c = C0881a.m23786c(context, m26743n)) == null) ? (Build.VERSION.SDK_INT > 15 || (m26755b = c0242g0.m26755b(i, -1)) == -1) ? c0242g0.m26754c(i) : ColorStateList.valueOf(m26755b) : m23786c;
    }

    /* renamed from: c */
    public static int m17651c(Context context, TypedArray typedArray, int i, int i2) {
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
    public static Drawable m17650d(Context context, TypedArray typedArray, int i) {
        int resourceId;
        Drawable m23785d;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (m23785d = C0881a.m23785d(context, resourceId)) == null) ? typedArray.getDrawable(i) : m23785d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static int m17649e(TypedArray typedArray, int i, int i2) {
        return typedArray.hasValue(i) ? i : i2;
    }

    /* renamed from: f */
    public static C2612d m17648f(Context context, TypedArray typedArray, int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return new C2612d(context, resourceId);
    }

    /* renamed from: g */
    public static boolean m17647g(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    /* renamed from: h */
    public static boolean m17646h(Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }
}

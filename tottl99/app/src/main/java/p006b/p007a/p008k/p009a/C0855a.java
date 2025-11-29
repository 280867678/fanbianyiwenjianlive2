package p006b.p007a.p008k.p009a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.appcompat.widget.C0275x;
import androidx.core.content.C0453b;
import androidx.core.content.p005d.C0456a;
import java.util.WeakHashMap;

@SuppressLint({"RestrictedAPI"})
/* renamed from: b.a.k.a.a */
/* loaded from: classes.dex */
public final class C0855a {

    /* renamed from: a */
    private static final ThreadLocal<TypedValue> f4668a = new ThreadLocal<>();

    /* renamed from: b */
    private static final WeakHashMap<Context, SparseArray<C0856a>> f4669b = new WeakHashMap<>(0);

    /* renamed from: c */
    private static final Object f4670c = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.a.k.a.a$a */
    /* loaded from: classes.dex */
    public static class C0856a {

        /* renamed from: a */
        final ColorStateList f4671a;

        /* renamed from: b */
        final Configuration f4672b;

        C0856a(ColorStateList colorStateList, Configuration configuration) {
            this.f4671a = colorStateList;
            this.f4672b = configuration;
        }
    }

    /* renamed from: a */
    private static void m4857a(Context context, int i, ColorStateList colorStateList) {
        synchronized (f4670c) {
            WeakHashMap<Context, SparseArray<C0856a>> weakHashMap = f4669b;
            SparseArray<C0856a> sparseArray = weakHashMap.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(context, sparseArray);
            }
            sparseArray.append(i, new C0856a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    /* renamed from: b */
    private static ColorStateList m4858b(Context context, int i) {
        C0856a c0856a;
        synchronized (f4670c) {
            SparseArray<C0856a> sparseArray = f4669b.get(context);
            if (sparseArray != null && sparseArray.size() > 0 && (c0856a = sparseArray.get(i)) != null) {
                if (c0856a.f4672b.equals(context.getResources().getConfiguration())) {
                    return c0856a.f4671a;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    /* renamed from: c */
    public static ColorStateList m4859c(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        ColorStateList m4858b = m4858b(context, i);
        if (m4858b != null) {
            return m4858b;
        }
        ColorStateList m4862f = m4862f(context, i);
        if (m4862f == null) {
            return C0453b.m2467c(context, i);
        }
        m4857a(context, i, m4862f);
        return m4862f;
    }

    /* renamed from: d */
    public static Drawable m4860d(Context context, int i) {
        return C0275x.m1474h().mo1889j(context, i);
    }

    /* renamed from: e */
    private static TypedValue m4861e() {
        ThreadLocal<TypedValue> threadLocal = f4668a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            TypedValue typedValue2 = new TypedValue();
            threadLocal.set(typedValue2);
            return typedValue2;
        }
        return typedValue;
    }

    /* renamed from: f */
    private static ColorStateList m4862f(Context context, int i) {
        if (m4863g(context, i)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return C0456a.m2477a(resources, resources.getXml(i), context.getTheme());
        } catch (Exception e) {
            Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e);
            return null;
        }
    }

    /* renamed from: g */
    private static boolean m4863g(Context context, int i) {
        Resources resources = context.getResources();
        TypedValue m4861e = m4861e();
        resources.getValue(i, m4861e, true);
        int i2 = m4861e.type;
        return i2 >= 28 && i2 <= 31;
    }
}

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
import androidx.appcompat.widget.C0286x;
import androidx.core.content.C0464b;
import androidx.core.content.p005d.C0467a;
import java.util.WeakHashMap;

@SuppressLint({"RestrictedAPI"})
/* renamed from: b.a.k.a.a */
/* loaded from: classes.dex */
public final class C0873a {

    /* renamed from: a */
    private static final ThreadLocal<TypedValue> f4674a = new ThreadLocal<>();

    /* renamed from: b */
    private static final WeakHashMap<Context, SparseArray<C0874a>> f4675b = new WeakHashMap<>(0);

    /* renamed from: c */
    private static final Object f4676c = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.a.k.a.a$a */
    /* loaded from: classes.dex */
    public static class C0874a {

        /* renamed from: a */
        final ColorStateList f4677a;

        /* renamed from: b */
        final Configuration f4678b;

        C0874a(ColorStateList colorStateList, Configuration configuration) {
            this.f4677a = colorStateList;
            this.f4678b = configuration;
        }
    }

    /* renamed from: a */
    private static void m22743a(Context context, int i, ColorStateList colorStateList) {
        synchronized (f4676c) {
            WeakHashMap<Context, SparseArray<C0874a>> weakHashMap = f4675b;
            SparseArray<C0874a> sparseArray = weakHashMap.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(context, sparseArray);
            }
            sparseArray.append(i, new C0874a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    /* renamed from: b */
    private static ColorStateList m22742b(Context context, int i) {
        C0874a c0874a;
        synchronized (f4676c) {
            SparseArray<C0874a> sparseArray = f4675b.get(context);
            if (sparseArray != null && sparseArray.size() > 0 && (c0874a = sparseArray.get(i)) != null) {
                if (c0874a.f4678b.equals(context.getResources().getConfiguration())) {
                    return c0874a.f4677a;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    /* renamed from: c */
    public static ColorStateList m22741c(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        ColorStateList m22742b = m22742b(context, i);
        if (m22742b != null) {
            return m22742b;
        }
        ColorStateList m22738f = m22738f(context, i);
        if (m22738f == null) {
            return C0464b.m24646c(context, i);
        }
        m22743a(context, i, m22738f);
        return m22738f;
    }

    /* renamed from: d */
    public static Drawable m22740d(Context context, int i) {
        return C0286x.m25471h().m25469j(context, i);
    }

    /* renamed from: e */
    private static TypedValue m22739e() {
        ThreadLocal<TypedValue> threadLocal = f4674a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            TypedValue typedValue2 = new TypedValue();
            threadLocal.set(typedValue2);
            return typedValue2;
        }
        return typedValue;
    }

    /* renamed from: f */
    private static ColorStateList m22738f(Context context, int i) {
        if (m22737g(context, i)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return C0467a.m24636a(resources, resources.getXml(i), context.getTheme());
        } catch (Exception e) {
            Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e);
            return null;
        }
    }

    /* renamed from: g */
    private static boolean m22737g(Context context, int i) {
        Resources resources = context.getResources();
        TypedValue m22739e = m22739e();
        resources.getValue(i, m22739e, true);
        int i2 = m22739e.type;
        return i2 >= 28 && i2 <= 31;
    }
}

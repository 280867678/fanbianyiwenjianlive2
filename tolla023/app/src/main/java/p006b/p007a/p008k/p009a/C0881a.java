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
public final class C0881a {

    /* renamed from: a */
    private static final ThreadLocal<TypedValue> f4659a = new ThreadLocal<>();

    /* renamed from: b */
    private static final WeakHashMap<Context, SparseArray<C0882a>> f4660b = new WeakHashMap<>(0);

    /* renamed from: c */
    private static final Object f4661c = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.a.k.a.a$a */
    /* loaded from: classes.dex */
    public static class C0882a {

        /* renamed from: a */
        final ColorStateList f4662a;

        /* renamed from: b */
        final Configuration f4663b;

        C0882a(ColorStateList colorStateList, Configuration configuration) {
            this.f4662a = colorStateList;
            this.f4663b = configuration;
        }
    }

    /* renamed from: a */
    private static void m23788a(Context context, int i, ColorStateList colorStateList) {
        synchronized (f4661c) {
            WeakHashMap<Context, SparseArray<C0882a>> weakHashMap = f4660b;
            SparseArray<C0882a> sparseArray = weakHashMap.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                weakHashMap.put(context, sparseArray);
            }
            sparseArray.append(i, new C0882a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    /* renamed from: b */
    private static ColorStateList m23787b(Context context, int i) {
        C0882a c0882a;
        synchronized (f4661c) {
            SparseArray<C0882a> sparseArray = f4660b.get(context);
            if (sparseArray != null && sparseArray.size() > 0 && (c0882a = sparseArray.get(i)) != null) {
                if (c0882a.f4663b.equals(context.getResources().getConfiguration())) {
                    return c0882a.f4662a;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    /* renamed from: c */
    public static ColorStateList m23786c(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        ColorStateList m23787b = m23787b(context, i);
        if (m23787b != null) {
            return m23787b;
        }
        ColorStateList m23783f = m23783f(context, i);
        if (m23783f == null) {
            return C0464b.m25681c(context, i);
        }
        m23788a(context, i, m23783f);
        return m23783f;
    }

    /* renamed from: d */
    public static Drawable m23785d(Context context, int i) {
        return C0286x.m26506h().m26504j(context, i);
    }

    /* renamed from: e */
    private static TypedValue m23784e() {
        ThreadLocal<TypedValue> threadLocal = f4659a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            TypedValue typedValue2 = new TypedValue();
            threadLocal.set(typedValue2);
            return typedValue2;
        }
        return typedValue;
    }

    /* renamed from: f */
    private static ColorStateList m23783f(Context context, int i) {
        if (m23782g(context, i)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return C0467a.m25671a(resources, resources.getXml(i), context.getTheme());
        } catch (Exception e) {
            Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e);
            return null;
        }
    }

    /* renamed from: g */
    private static boolean m23782g(Context context, int i) {
        Resources resources = context.getResources();
        TypedValue m23784e = m23784e();
        resources.getValue(i, m23784e, true);
        int i2 = m23784e.type;
        return i2 >= 28 && i2 <= 31;
    }
}

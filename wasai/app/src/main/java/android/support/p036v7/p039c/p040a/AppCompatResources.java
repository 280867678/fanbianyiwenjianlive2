package android.support.p036v7.p039c.p040a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.p025v4.content.ContextCompat;
import android.support.p025v4.content.p030a.ColorStateListInflaterCompat;
import android.support.p036v7.widget.AppCompatDrawableManager;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.WeakHashMap;

/* renamed from: android.support.v7.c.a.a */
/* loaded from: classes.dex */
public final class AppCompatResources {

    /* renamed from: a */
    private static final ThreadLocal<TypedValue> f2948a = new ThreadLocal<>();

    /* renamed from: b */
    private static final WeakHashMap<Context, SparseArray<C0577a>> f2949b = new WeakHashMap<>(0);

    /* renamed from: c */
    private static final Object f2950c = new Object();

    /* renamed from: a */
    public static ColorStateList m23189a(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        ColorStateList d = m23185d(context, i);
        if (d != null) {
            return d;
        }
        ColorStateList c = m23186c(context, i);
        if (c == null) {
            return ContextCompat.m24401b(context, i);
        }
        m23188a(context, i, c);
        return c;
    }

    /* renamed from: b */
    public static Drawable m23187b(Context context, int i) {
        return AppCompatDrawableManager.m21780a().m21776a(context, i);
    }

    /* renamed from: c */
    private static ColorStateList m23186c(Context context, int i) {
        if (m23184e(context, i)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return ColorStateListInflaterCompat.m24464a(resources, resources.getXml(i), context.getTheme());
        } catch (Exception e) {
            Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e);
            return null;
        }
    }

    /* renamed from: d */
    private static ColorStateList m23185d(Context context, int i) {
        C0577a aVar;
        synchronized (f2950c) {
            SparseArray<C0577a> sparseArray = f2949b.get(context);
            if (!(sparseArray == null || sparseArray.size() <= 0 || (aVar = sparseArray.get(i)) == null)) {
                if (aVar.f2952b.equals(context.getResources().getConfiguration())) {
                    return aVar.f2951a;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    /* renamed from: a */
    private static void m23188a(Context context, int i, ColorStateList colorStateList) {
        synchronized (f2950c) {
            SparseArray<C0577a> sparseArray = f2949b.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                f2949b.put(context, sparseArray);
            }
            sparseArray.append(i, new C0577a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    /* renamed from: e */
    private static boolean m23184e(Context context, int i) {
        Resources resources = context.getResources();
        TypedValue a = m23190a();
        resources.getValue(i, a, true);
        return a.type >= 28 && a.type <= 31;
    }

    /* renamed from: a */
    private static TypedValue m23190a() {
        TypedValue typedValue = f2948a.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        f2948a.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatResources.java */
    /* renamed from: android.support.v7.c.a.a$a */
    /* loaded from: classes.dex */
    public static class C0577a {

        /* renamed from: a */
        final ColorStateList f2951a;

        /* renamed from: b */
        final Configuration f2952b;

        C0577a(ColorStateList colorStateList, Configuration configuration) {
            this.f2951a = colorStateList;
            this.f2952b = configuration;
        }
    }
}

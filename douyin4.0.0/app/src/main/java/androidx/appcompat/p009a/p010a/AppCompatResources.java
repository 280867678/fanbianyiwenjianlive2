package androidx.appcompat.p009a.p010a;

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
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ColorStateListInflaterCompat;
import java.util.WeakHashMap;

@SuppressLint({"RestrictedAPI"})
/* renamed from: androidx.appcompat.a.a.a */
/* loaded from: classes.dex */
public final class AppCompatResources {

    /* renamed from: a */
    private static final String f64a = "AppCompatResources";

    /* renamed from: b */
    private static final ThreadLocal<TypedValue> f65b = new ThreadLocal<>();

    /* renamed from: c */
    private static final WeakHashMap<Context, SparseArray<C0064a>> f66c = new WeakHashMap<>(0);

    /* renamed from: d */
    private static final Object f67d = new Object();

    private AppCompatResources() {
    }

    /* renamed from: a */
    public static ColorStateList m43836a(@NonNull Context context, @ColorRes int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        ColorStateList d = m43832d(context, i);
        if (d != null) {
            return d;
        }
        ColorStateList c = m43833c(context, i);
        if (c == null) {
            return ContextCompat.m39728b(context, i);
        }
        m43835a(context, i, c);
        return c;
    }

    @Nullable
    /* renamed from: b */
    public static Drawable m43834b(@NonNull Context context, @DrawableRes int i) {
        return ResourceManagerInternal.m42388a().m42384a(context, i);
    }

    @Nullable
    /* renamed from: c */
    private static ColorStateList m43833c(Context context, int i) {
        if (m43831e(context, i)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return ColorStateListInflaterCompat.m39638a(resources, resources.getXml(i), context.getTheme());
        } catch (Exception e) {
            Log.e(f64a, "Failed to inflate ColorStateList, leaving it to the framework", e);
            return null;
        }
    }

    @Nullable
    /* renamed from: d */
    private static ColorStateList m43832d(@NonNull Context context, @ColorRes int i) {
        C0064a aVar;
        synchronized (f67d) {
            SparseArray<C0064a> sparseArray = f66c.get(context);
            if (!(sparseArray == null || sparseArray.size() <= 0 || (aVar = sparseArray.get(i)) == null)) {
                if (aVar.f69b.equals(context.getResources().getConfiguration())) {
                    return aVar.f68a;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    /* renamed from: a */
    private static void m43835a(@NonNull Context context, @ColorRes int i, @NonNull ColorStateList colorStateList) {
        synchronized (f67d) {
            SparseArray<C0064a> sparseArray = f66c.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                f66c.put(context, sparseArray);
            }
            sparseArray.append(i, new C0064a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    /* renamed from: e */
    private static boolean m43831e(@NonNull Context context, @ColorRes int i) {
        Resources resources = context.getResources();
        TypedValue a = m43837a();
        resources.getValue(i, a, true);
        return a.type >= 28 && a.type <= 31;
    }

    @NonNull
    /* renamed from: a */
    private static TypedValue m43837a() {
        TypedValue typedValue = f65b.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        f65b.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatResources.java */
    /* renamed from: androidx.appcompat.a.a.a$a */
    /* loaded from: classes.dex */
    public static class C0064a {

        /* renamed from: a */
        final ColorStateList f68a;

        /* renamed from: b */
        final Configuration f69b;

        C0064a(@NonNull ColorStateList colorStateList, @NonNull Configuration configuration) {
            this.f68a = colorStateList;
            this.f69b = configuration;
        }
    }
}

package a.b.w.c.a;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.m;
import a.b.a.p;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.content.c;
import android.support.v7.widget.g;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.WeakHashMap;

/* compiled from: AppCompatResources.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f671a = "AppCompatResources";

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f672b = new ThreadLocal<>();

    /* renamed from: c  reason: collision with root package name */
    private static final WeakHashMap<Context, SparseArray<C0037a>> f673c = new WeakHashMap<>(0);

    /* renamed from: d  reason: collision with root package name */
    private static final Object f674d = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatResources.java */
    /* renamed from: a.b.w.c.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0037a {

        /* renamed from: a  reason: collision with root package name */
        final ColorStateList f675a;

        /* renamed from: b  reason: collision with root package name */
        final Configuration f676b;

        C0037a(@g0 ColorStateList colorStateList, @g0 Configuration configuration) {
            this.f675a = colorStateList;
            this.f676b = configuration;
        }
    }

    private a() {
    }

    @h0
    private static ColorStateList a(@g0 Context context, @m int i2) {
        C0037a aVar;
        synchronized (f674d) {
            SparseArray<C0037a> sparseArray = f673c.get(context);
            if (!(sparseArray == null || sparseArray.size() <= 0 || (aVar = sparseArray.get(i2)) == null)) {
                if (aVar.f676b.equals(context.getResources().getConfiguration())) {
                    return aVar.f675a;
                }
                sparseArray.remove(i2);
            }
            return null;
        }
    }

    public static ColorStateList b(@g0 Context context, @m int i2) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i2);
        }
        ColorStateList a2 = a(context, i2);
        if (a2 != null) {
            return a2;
        }
        ColorStateList d2 = d(context, i2);
        if (d2 == null) {
            return c.b(context, i2);
        }
        a(context, i2, d2);
        return d2;
    }

    @h0
    public static Drawable c(@g0 Context context, @p int i2) {
        return g.a().a(context, i2);
    }

    @h0
    private static ColorStateList d(Context context, int i2) {
        if (e(context, i2)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return android.support.v4.content.m.a.a(resources, resources.getXml(i2), context.getTheme());
        } catch (Exception e2) {
            Log.e(f671a, "Failed to inflate ColorStateList, leaving it to the framework", e2);
            return null;
        }
    }

    private static boolean e(@g0 Context context, @m int i2) {
        Resources resources = context.getResources();
        TypedValue a2 = a();
        resources.getValue(i2, a2, true);
        int i3 = a2.type;
        return i3 >= 28 && i3 <= 31;
    }

    private static void a(@g0 Context context, @m int i2, @g0 ColorStateList colorStateList) {
        synchronized (f674d) {
            SparseArray<C0037a> sparseArray = f673c.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                f673c.put(context, sparseArray);
            }
            sparseArray.append(i2, new C0037a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    @g0
    private static TypedValue a() {
        TypedValue typedValue = f672b.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        f672b.set(typedValue2);
        return typedValue2;
    }
}

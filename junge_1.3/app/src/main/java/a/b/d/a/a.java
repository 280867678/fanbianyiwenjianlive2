package a.b.d.a;

import a.b.i.n0;
import a.h.b.g;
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
import java.util.WeakHashMap;

@SuppressLint({"RestrictedAPI"})
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f117a = new ThreadLocal<>();

    /* renamed from: b  reason: collision with root package name */
    public static final WeakHashMap<Context, SparseArray<C0002a>> f118b = new WeakHashMap<>(0);

    /* renamed from: c  reason: collision with root package name */
    public static final Object f119c = new Object();

    /* renamed from: a.b.d.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0002a {

        /* renamed from: a  reason: collision with root package name */
        public final ColorStateList f120a;

        /* renamed from: b  reason: collision with root package name */
        public final Configuration f121b;

        public C0002a(ColorStateList colorStateList, Configuration configuration) {
            this.f120a = colorStateList;
            this.f121b = configuration;
        }
    }

    public static ColorStateList a(Context context, int i) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        C0002a aVar;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 23) {
            return context.getColorStateList(i);
        }
        synchronized (f119c) {
            SparseArray<C0002a> sparseArray = f118b.get(context);
            colorStateList = null;
            if (!(sparseArray == null || sparseArray.size() <= 0 || (aVar = sparseArray.get(i)) == null)) {
                if (aVar.f121b.equals(context.getResources().getConfiguration())) {
                    colorStateList2 = aVar.f120a;
                } else {
                    sparseArray.remove(i);
                }
            }
            colorStateList2 = null;
        }
        if (colorStateList2 != null) {
            return colorStateList2;
        }
        Resources resources = context.getResources();
        ThreadLocal<TypedValue> threadLocal = f117a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        boolean z = true;
        resources.getValue(i, typedValue, true);
        int i3 = typedValue.type;
        if (i3 < 28 || i3 > 31) {
            z = false;
        }
        if (!z) {
            Resources resources2 = context.getResources();
            try {
                colorStateList = g.m(resources2, resources2.getXml(i), context.getTheme());
            } catch (Exception e2) {
                Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e2);
            }
        }
        if (colorStateList != null) {
            synchronized (f119c) {
                WeakHashMap<Context, SparseArray<C0002a>> weakHashMap = f118b;
                SparseArray<C0002a> sparseArray2 = weakHashMap.get(context);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray<>();
                    weakHashMap.put(context, sparseArray2);
                }
                sparseArray2.append(i, new C0002a(colorStateList, context.getResources().getConfiguration()));
            }
            return colorStateList;
        }
        Object obj = a.h.c.a.f770a;
        return i2 >= 23 ? context.getColorStateList(i) : context.getResources().getColorStateList(i);
    }

    public static Drawable b(Context context, int i) {
        return n0.d().f(context, i);
    }
}

package androidx.appcompat.a.a;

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
import androidx.appcompat.widget.v;
import androidx.core.content.c;
import java.util.WeakHashMap;

/* compiled from: AppCompatResources.java */
@SuppressLint({"RestrictedAPI"})
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f32a = "AppCompatResources";

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<TypedValue> f33b = new ThreadLocal<>();

    /* renamed from: c  reason: collision with root package name */
    private static final WeakHashMap<Context, SparseArray<C0000a>> f34c = new WeakHashMap<>(0);

    /* renamed from: d  reason: collision with root package name */
    private static final Object f35d = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatResources.java */
    /* renamed from: androidx.appcompat.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0000a {

        /* renamed from: a  reason: collision with root package name */
        final ColorStateList f36a;

        /* renamed from: b  reason: collision with root package name */
        final Configuration f37b;

        C0000a(@NonNull ColorStateList colorStateList, @NonNull Configuration configuration) {
            this.f36a = colorStateList;
            this.f37b = configuration;
        }
    }

    private a() {
    }

    @Nullable
    private static ColorStateList a(@NonNull Context context, @ColorRes int i) {
        C0000a aVar;
        synchronized (f35d) {
            SparseArray<C0000a> sparseArray = f34c.get(context);
            if (!(sparseArray == null || sparseArray.size() <= 0 || (aVar = sparseArray.get(i)) == null)) {
                if (aVar.f37b.equals(context.getResources().getConfiguration())) {
                    return aVar.f36a;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    public static ColorStateList b(@NonNull Context context, @ColorRes int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        ColorStateList a2 = a(context, i);
        if (a2 != null) {
            return a2;
        }
        ColorStateList d2 = d(context, i);
        if (d2 == null) {
            return c.b(context, i);
        }
        a(context, i, d2);
        return d2;
    }

    @Nullable
    public static Drawable c(@NonNull Context context, @DrawableRes int i) {
        return v.a().a(context, i);
    }

    @Nullable
    private static ColorStateList d(Context context, int i) {
        if (e(context, i)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return androidx.core.content.res.a.a(resources, resources.getXml(i), context.getTheme());
        } catch (Exception e) {
            Log.e(f32a, "Failed to inflate ColorStateList, leaving it to the framework", e);
            return null;
        }
    }

    private static boolean e(@NonNull Context context, @ColorRes int i) {
        Resources resources = context.getResources();
        TypedValue a2 = a();
        resources.getValue(i, a2, true);
        int i2 = a2.type;
        return i2 >= 28 && i2 <= 31;
    }

    private static void a(@NonNull Context context, @ColorRes int i, @NonNull ColorStateList colorStateList) {
        synchronized (f35d) {
            SparseArray<C0000a> sparseArray = f34c.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                f34c.put(context, sparseArray);
            }
            sparseArray.append(i, new C0000a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    @NonNull
    private static TypedValue a() {
        TypedValue typedValue = f33b.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        f33b.set(typedValue2);
        return typedValue2;
    }
}

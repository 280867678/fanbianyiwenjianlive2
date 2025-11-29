package androidx.appcompat.content.res;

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
/* loaded from: classes.dex */
public final class AppCompatResources {

    /* renamed from: a */
    public static final ThreadLocal<TypedValue> f411a = new ThreadLocal<>();

    /* renamed from: b */
    public static final WeakHashMap<Context, SparseArray<ColorStateListCacheEntry>> f412b = new WeakHashMap<>(0);

    /* renamed from: c */
    public static final Object f413c = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ColorStateListCacheEntry {

        /* renamed from: a */
        public final ColorStateList f414a;

        /* renamed from: b */
        public final Configuration f415b;

        public ColorStateListCacheEntry(@NonNull ColorStateList colorStateList, @NonNull Configuration configuration) {
            this.f414a = colorStateList;
            this.f415b = configuration;
        }
    }

    @Nullable
    /* renamed from: a */
    public static ColorStateList m42478a(@NonNull Context context, @ColorRes int i) {
        ColorStateListCacheEntry colorStateListCacheEntry;
        synchronized (f413c) {
            SparseArray<ColorStateListCacheEntry> sparseArray = f412b.get(context);
            if (!(sparseArray == null || sparseArray.size() <= 0 || (colorStateListCacheEntry = sparseArray.get(i)) == null)) {
                if (colorStateListCacheEntry.f415b.equals(context.getResources().getConfiguration())) {
                    return colorStateListCacheEntry.f414a;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    /* renamed from: b */
    public static ColorStateList m42476b(@NonNull Context context, @ColorRes int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        ColorStateList a = m42478a(context, i);
        if (a != null) {
            return a;
        }
        ColorStateList d = m42474d(context, i);
        if (d == null) {
            return ContextCompat.m40143b(context, i);
        }
        m42477a(context, i, d);
        return d;
    }

    @Nullable
    /* renamed from: c */
    public static Drawable m42475c(@NonNull Context context, @DrawableRes int i) {
        return ResourceManagerInternal.m41828a().m41808b(context, i);
    }

    @Nullable
    /* renamed from: d */
    public static ColorStateList m42474d(Context context, int i) {
        if (m42473e(context, i)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return ColorStateListInflaterCompat.m40122a(resources, resources.getXml(i), context.getTheme());
        } catch (Exception e) {
            Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e);
            return null;
        }
    }

    /* renamed from: e */
    public static boolean m42473e(@NonNull Context context, @ColorRes int i) {
        Resources resources = context.getResources();
        TypedValue a = m42479a();
        resources.getValue(i, a, true);
        int i2 = a.type;
        return i2 >= 28 && i2 <= 31;
    }

    /* renamed from: a */
    public static void m42477a(@NonNull Context context, @ColorRes int i, @NonNull ColorStateList colorStateList) {
        synchronized (f413c) {
            SparseArray<ColorStateListCacheEntry> sparseArray = f412b.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                f412b.put(context, sparseArray);
            }
            sparseArray.append(i, new ColorStateListCacheEntry(colorStateList, context.getResources().getConfiguration()));
        }
    }

    @NonNull
    /* renamed from: a */
    public static TypedValue m42479a() {
        TypedValue typedValue = f411a.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        f411a.set(typedValue2);
        return typedValue2;
    }
}

package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat;
import androidx.appcompat.resources.C0111R;
import androidx.collection.LongSparseArray;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.collection.SparseArrayCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class ResourceManagerInternal {

    /* renamed from: b */
    public static ResourceManagerInternal f1166b;

    /* renamed from: d */
    public WeakHashMap<Context, SparseArrayCompat<ColorStateList>> f1168d;

    /* renamed from: e */
    public SimpleArrayMap<String, InflateDelegate> f1169e;

    /* renamed from: f */
    public SparseArrayCompat<String> f1170f;

    /* renamed from: g */
    public final WeakHashMap<Context, LongSparseArray<WeakReference<Drawable.ConstantState>>> f1171g = new WeakHashMap<>(0);

    /* renamed from: h */
    public TypedValue f1172h;

    /* renamed from: i */
    public boolean f1173i;

    /* renamed from: j */
    public ResourceManagerHooks f1174j;

    /* renamed from: a */
    public static final PorterDuff.Mode f1165a = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    public static final ColorFilterLruCache f1167c = new ColorFilterLruCache(6);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class AsldcInflateDelegate implements InflateDelegate {
        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        /* renamed from: a */
        public Drawable mo41796a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            try {
                return AnimatedStateListDrawableCompat.m42472a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class AvdcInflateDelegate implements InflateDelegate {
        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        /* renamed from: a */
        public Drawable mo41796a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            try {
                return AnimatedVectorDrawableCompat.m36398a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ColorFilterLruCache extends LruCache<Integer, PorterDuffColorFilter> {
        public ColorFilterLruCache(int i) {
            super(i);
        }

        /* renamed from: a */
        public PorterDuffColorFilter m41803a(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return m41454a((ColorFilterLruCache) Integer.valueOf(m41804a(i, mode)), (Integer) porterDuffColorFilter);
        }

        /* renamed from: b */
        public PorterDuffColorFilter m41802b(int i, PorterDuff.Mode mode) {
            return m41452b(Integer.valueOf(m41804a(i, mode)));
        }

        /* renamed from: a */
        public static int m41804a(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class DrawableDelegate implements InflateDelegate {
        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        /* renamed from: a */
        public Drawable mo41796a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) DrawableDelegate.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    if (Build.VERSION.SDK_INT >= 21) {
                        drawable.inflate(context.getResources(), xmlPullParser, attributeSet, theme);
                    } else {
                        drawable.inflate(context.getResources(), xmlPullParser, attributeSet);
                    }
                    return drawable;
                } catch (Exception e) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e);
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface InflateDelegate {
        /* renamed from: a */
        Drawable mo41796a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme);
    }

    /* loaded from: classes.dex */
    public interface ResourceManagerHooks {
        @Nullable
        /* renamed from: a */
        ColorStateList mo41800a(@NonNull Context context, @DrawableRes int i);

        @Nullable
        /* renamed from: a */
        PorterDuff.Mode mo41801a(int i);

        @Nullable
        /* renamed from: a */
        Drawable mo41798a(@NonNull ResourceManagerInternal resourceManagerInternal, @NonNull Context context, @DrawableRes int i);

        /* renamed from: a */
        boolean mo41799a(@NonNull Context context, @DrawableRes int i, @NonNull Drawable drawable);

        /* renamed from: b */
        boolean mo41797b(@NonNull Context context, @DrawableRes int i, @NonNull Drawable drawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class VdcInflateDelegate implements InflateDelegate {
        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        /* renamed from: a */
        public Drawable mo41796a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            try {
                return VectorDrawableCompat.createFromXmlInner(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
                return null;
            }
        }
    }

    /* renamed from: a */
    public static synchronized ResourceManagerInternal m41828a() {
        ResourceManagerInternal resourceManagerInternal;
        synchronized (ResourceManagerInternal.class) {
            if (f1166b == null) {
                f1166b = new ResourceManagerInternal();
                m41811a(f1166b);
            }
            resourceManagerInternal = f1166b;
        }
        return resourceManagerInternal;
    }

    /* renamed from: b */
    public synchronized Drawable m41808b(@NonNull Context context, @DrawableRes int i) {
        return m41821a(context, i, false);
    }

    /* renamed from: c */
    public synchronized ColorStateList m41807c(@NonNull Context context, @DrawableRes int i) {
        ColorStateList d;
        d = m41806d(context, i);
        if (d == null) {
            d = this.f1174j == null ? null : this.f1174j.mo41800a(context, i);
            if (d != null) {
                m41823a(context, i, d);
            }
        }
        return d;
    }

    /* renamed from: d */
    public final ColorStateList m41806d(@NonNull Context context, @DrawableRes int i) {
        SparseArrayCompat<ColorStateList> sparseArrayCompat;
        WeakHashMap<Context, SparseArrayCompat<ColorStateList>> weakHashMap = this.f1168d;
        if (weakHashMap == null || (sparseArrayCompat = weakHashMap.get(context)) == null) {
            return null;
        }
        return sparseArrayCompat.m41419a(i);
    }

    /* renamed from: e */
    public final Drawable m41805e(@NonNull Context context, @DrawableRes int i) {
        int next;
        SimpleArrayMap<String, InflateDelegate> simpleArrayMap = this.f1169e;
        if (simpleArrayMap == null || simpleArrayMap.isEmpty()) {
            return null;
        }
        SparseArrayCompat<String> sparseArrayCompat = this.f1170f;
        if (sparseArrayCompat != null) {
            String a = sparseArrayCompat.m41419a(i);
            if ("appcompat_skip_skip".equals(a) || (a != null && this.f1169e.get(a) == null)) {
                return null;
            }
        } else {
            this.f1170f = new SparseArrayCompat<>();
        }
        if (this.f1172h == null) {
            this.f1172h = new TypedValue();
        }
        TypedValue typedValue = this.f1172h;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long a2 = m41813a(typedValue);
        Drawable a3 = m41819a(context, a2);
        if (a3 != null) {
            return a3;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                while (true) {
                    next = xml.next();
                    if (next == 2 || next == 1) {
                        break;
                    }
                }
                if (next == 2) {
                    String name = xml.getName();
                    this.f1170f.m41418a(i, name);
                    InflateDelegate inflateDelegate = this.f1169e.get(name);
                    if (inflateDelegate != null) {
                        a3 = inflateDelegate.mo41796a(context, xml, asAttributeSet, context.getTheme());
                    }
                    if (a3 != null) {
                        a3.setChangingConfigurations(typedValue.changingConfigurations);
                        m41818a(context, a2, a3);
                    }
                } else {
                    throw new XmlPullParserException("No start tag found");
                }
            } catch (Exception e) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e);
            }
        }
        if (a3 == null) {
            this.f1170f.m41418a(i, "appcompat_skip_skip");
        }
        return a3;
    }

    /* renamed from: b */
    public synchronized void m41809b(@NonNull Context context) {
        LongSparseArray<WeakReference<Drawable.ConstantState>> longSparseArray = this.f1171g.get(context);
        if (longSparseArray != null) {
            longSparseArray.m41470a();
        }
    }

    /* renamed from: a */
    public static void m41811a(@NonNull ResourceManagerInternal resourceManagerInternal) {
        if (Build.VERSION.SDK_INT < 24) {
            resourceManagerInternal.m41810a("vector", new VdcInflateDelegate());
            resourceManagerInternal.m41810a("animated-vector", new AvdcInflateDelegate());
            resourceManagerInternal.m41810a("animated-selector", new AsldcInflateDelegate());
            resourceManagerInternal.m41810a("drawable", new DrawableDelegate());
        }
    }

    /* renamed from: a */
    public synchronized void m41812a(ResourceManagerHooks resourceManagerHooks) {
        this.f1174j = resourceManagerHooks;
    }

    /* renamed from: a */
    public synchronized Drawable m41821a(@NonNull Context context, @DrawableRes int i, boolean z) {
        Drawable e;
        m41825a(context);
        e = m41805e(context, i);
        if (e == null) {
            e = m41824a(context, i);
        }
        if (e == null) {
            e = ContextCompat.m40140c(context, i);
        }
        if (e != null) {
            e = m41820a(context, i, z, e);
        }
        if (e != null) {
            DrawableUtils.m41918b(e);
        }
        return e;
    }

    /* renamed from: a */
    public static long m41813a(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    /* renamed from: a */
    public final Drawable m41824a(@NonNull Context context, @DrawableRes int i) {
        if (this.f1172h == null) {
            this.f1172h = new TypedValue();
        }
        TypedValue typedValue = this.f1172h;
        context.getResources().getValue(i, typedValue, true);
        long a = m41813a(typedValue);
        Drawable a2 = m41819a(context, a);
        if (a2 != null) {
            return a2;
        }
        ResourceManagerHooks resourceManagerHooks = this.f1174j;
        Drawable a3 = resourceManagerHooks == null ? null : resourceManagerHooks.mo41798a(this, context, i);
        if (a3 != null) {
            a3.setChangingConfigurations(typedValue.changingConfigurations);
            m41818a(context, a, a3);
        }
        return a3;
    }

    /* renamed from: a */
    public final Drawable m41820a(@NonNull Context context, @DrawableRes int i, boolean z, @NonNull Drawable drawable) {
        ColorStateList c = m41807c(context, i);
        if (c != null) {
            if (DrawableUtils.m41919a(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable i2 = DrawableCompat.m39953i(drawable);
            DrawableCompat.m39966a(i2, c);
            PorterDuff.Mode a = m41827a(i);
            if (a == null) {
                return i2;
            }
            DrawableCompat.m39963a(i2, a);
            return i2;
        }
        ResourceManagerHooks resourceManagerHooks = this.f1174j;
        if ((resourceManagerHooks == null || !resourceManagerHooks.mo41797b(context, i, drawable)) && !m41822a(context, i, drawable) && z) {
            return null;
        }
        return drawable;
    }

    /* renamed from: a */
    public final synchronized Drawable m41819a(@NonNull Context context, long j) {
        LongSparseArray<WeakReference<Drawable.ConstantState>> longSparseArray = this.f1171g.get(context);
        if (longSparseArray == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> b = longSparseArray.m41465b(j);
        if (b != null) {
            Drawable.ConstantState constantState = b.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            longSparseArray.m41458d(j);
        }
        return null;
    }

    /* renamed from: a */
    public final synchronized boolean m41818a(@NonNull Context context, long j, @NonNull Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        LongSparseArray<WeakReference<Drawable.ConstantState>> longSparseArray = this.f1171g.get(context);
        if (longSparseArray == null) {
            longSparseArray = new LongSparseArray<>();
            this.f1171g.put(context, longSparseArray);
        }
        longSparseArray.m41460c(j, new WeakReference<>(constantState));
        return true;
    }

    /* renamed from: a */
    public synchronized Drawable m41817a(@NonNull Context context, @NonNull VectorEnabledTintResources vectorEnabledTintResources, @DrawableRes int i) {
        Drawable e = m41805e(context, i);
        if (e == null) {
            e = vectorEnabledTintResources.m41574a(i);
        }
        if (e == null) {
            return null;
        }
        return m41820a(context, i, false, e);
    }

    /* renamed from: a */
    public boolean m41822a(@NonNull Context context, @DrawableRes int i, @NonNull Drawable drawable) {
        ResourceManagerHooks resourceManagerHooks = this.f1174j;
        return resourceManagerHooks != null && resourceManagerHooks.mo41799a(context, i, drawable);
    }

    /* renamed from: a */
    public final void m41810a(@NonNull String str, @NonNull InflateDelegate inflateDelegate) {
        if (this.f1169e == null) {
            this.f1169e = new SimpleArrayMap<>();
        }
        this.f1169e.put(str, inflateDelegate);
    }

    /* renamed from: a */
    public PorterDuff.Mode m41827a(int i) {
        ResourceManagerHooks resourceManagerHooks = this.f1174j;
        if (resourceManagerHooks == null) {
            return null;
        }
        return resourceManagerHooks.mo41801a(i);
    }

    /* renamed from: a */
    public final void m41823a(@NonNull Context context, @DrawableRes int i, @NonNull ColorStateList colorStateList) {
        if (this.f1168d == null) {
            this.f1168d = new WeakHashMap<>();
        }
        SparseArrayCompat<ColorStateList> sparseArrayCompat = this.f1168d.get(context);
        if (sparseArrayCompat == null) {
            sparseArrayCompat = new SparseArrayCompat<>();
            this.f1168d.put(context, sparseArrayCompat);
        }
        sparseArrayCompat.m41418a(i, colorStateList);
    }

    /* renamed from: a */
    public static void m41814a(Drawable drawable, TintInfo tintInfo, int[] iArr) {
        if (!DrawableUtils.m41919a(drawable) || drawable.mutate() == drawable) {
            if (tintInfo.f1351d || tintInfo.f1350c) {
                drawable.setColorFilter(m41816a(tintInfo.f1351d ? tintInfo.f1348a : null, tintInfo.f1350c ? tintInfo.f1349b : f1165a, iArr));
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
                return;
            }
            return;
        }
        Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
    }

    /* renamed from: a */
    public static PorterDuffColorFilter m41816a(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m41826a(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* renamed from: a */
    public static synchronized PorterDuffColorFilter m41826a(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter b;
        synchronized (ResourceManagerInternal.class) {
            b = f1167c.m41802b(i, mode);
            if (b == null) {
                b = new PorterDuffColorFilter(i, mode);
                f1167c.m41803a(i, mode, b);
            }
        }
        return b;
    }

    /* renamed from: a */
    public final void m41825a(@NonNull Context context) {
        if (!this.f1173i) {
            this.f1173i = true;
            Drawable b = m41808b(context, C0111R.C0113drawable.abc_vector_test);
            if (b == null || !m41815a(b)) {
                this.f1173i = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
    }

    /* renamed from: a */
    public static boolean m41815a(@NonNull Drawable drawable) {
        return (drawable instanceof VectorDrawableCompat) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }
}

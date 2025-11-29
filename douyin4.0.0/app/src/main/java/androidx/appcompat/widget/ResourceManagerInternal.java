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
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat;
import androidx.appcompat.resources.C0137R;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.p013b.LongSparseArray;
import androidx.p013b.LruCache;
import androidx.p013b.SimpleArrayMap;
import androidx.p013b.SparseArrayCompat;
import androidx.vectordrawable.p060a.p061a.AnimatedVectorDrawableCompat;
import androidx.vectordrawable.p060a.p061a.VectorDrawableCompat;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.widget.v */
/* loaded from: classes.dex */
public final class ResourceManagerInternal {

    /* renamed from: a */
    private static final String f1688a = "ResourceManagerInternal";

    /* renamed from: b */
    private static final boolean f1689b = false;

    /* renamed from: d */
    private static final String f1691d = "appcompat_skip_skip";

    /* renamed from: e */
    private static final String f1692e = "android.graphics.drawable.VectorDrawable";

    /* renamed from: f */
    private static ResourceManagerInternal f1693f;

    /* renamed from: h */
    private WeakHashMap<Context, SparseArrayCompat<ColorStateList>> f1695h;

    /* renamed from: i */
    private SimpleArrayMap<String, AbstractC0272d> f1696i;

    /* renamed from: j */
    private SparseArrayCompat<String> f1697j;

    /* renamed from: k */
    private final WeakHashMap<Context, LongSparseArray<WeakReference<Drawable.ConstantState>>> f1698k = new WeakHashMap<>(0);

    /* renamed from: l */
    private TypedValue f1699l;

    /* renamed from: m */
    private boolean f1700m;

    /* renamed from: n */
    private AbstractC0273e f1701n;

    /* renamed from: c */
    private static final PorterDuff.Mode f1690c = PorterDuff.Mode.SRC_IN;

    /* renamed from: g */
    private static final C0271c f1694g = new C0271c(6);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: androidx.appcompat.widget.v$d */
    /* loaded from: classes.dex */
    public interface AbstractC0272d {
        /* renamed from: a */
        Drawable mo42356a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ResourceManagerInternal.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.appcompat.widget.v$e */
    /* loaded from: classes.dex */
    public interface AbstractC0273e {
        /* renamed from: a */
        ColorStateList mo42360a(@NonNull Context context, @DrawableRes int i);

        /* renamed from: a */
        PorterDuff.Mode mo42361a(int i);

        /* renamed from: a */
        Drawable mo42358a(@NonNull ResourceManagerInternal vVar, @NonNull Context context, @DrawableRes int i);

        /* renamed from: a */
        boolean mo42359a(@NonNull Context context, @DrawableRes int i, @NonNull Drawable drawable);

        /* renamed from: b */
        boolean mo42357b(@NonNull Context context, @DrawableRes int i, @NonNull Drawable drawable);
    }

    /* renamed from: a */
    public static synchronized ResourceManagerInternal m42388a() {
        ResourceManagerInternal vVar;
        synchronized (ResourceManagerInternal.class) {
            if (f1693f == null) {
                f1693f = new ResourceManagerInternal();
                m42371a(f1693f);
            }
            vVar = f1693f;
        }
        return vVar;
    }

    /* renamed from: a */
    private static void m42371a(@NonNull ResourceManagerInternal vVar) {
        if (Build.VERSION.SDK_INT < 24) {
            vVar.m42370a("vector", new C0274f());
            vVar.m42370a("animated-vector", new C0270b());
            vVar.m42370a("animated-selector", new C0269a());
        }
    }

    /* renamed from: a */
    public synchronized void m42372a(AbstractC0273e eVar) {
        this.f1701n = eVar;
    }

    /* renamed from: a */
    public synchronized Drawable m42384a(@NonNull Context context, @DrawableRes int i) {
        return m42381a(context, i, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized Drawable m42381a(@NonNull Context context, @DrawableRes int i, boolean z) {
        Drawable d;
        m42369b(context);
        d = m42366d(context, i);
        if (d == null) {
            d = m42367c(context, i);
        }
        if (d == null) {
            d = ContextCompat.m39737a(context, i);
        }
        if (d != null) {
            d = m42380a(context, i, z, d);
        }
        if (d != null) {
            DrawableUtils.m42432b(d);
        }
        return d;
    }

    /* renamed from: a */
    public synchronized void m42385a(@NonNull Context context) {
        LongSparseArray<WeakReference<Drawable.ConstantState>> fVar = this.f1698k.get(context);
        if (fVar != null) {
            fVar.m42250d();
        }
    }

    /* renamed from: a */
    private static long m42373a(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    /* renamed from: c */
    private Drawable m42367c(@NonNull Context context, @DrawableRes int i) {
        if (this.f1699l == null) {
            this.f1699l = new TypedValue();
        }
        TypedValue typedValue = this.f1699l;
        context.getResources().getValue(i, typedValue, true);
        long a = m42373a(typedValue);
        Drawable a2 = m42379a(context, a);
        if (a2 != null) {
            return a2;
        }
        AbstractC0273e eVar = this.f1701n;
        Drawable a3 = eVar == null ? null : eVar.mo42358a(this, context, i);
        if (a3 != null) {
            a3.setChangingConfigurations(typedValue.changingConfigurations);
            m42378a(context, a, a3);
        }
        return a3;
    }

    /* renamed from: a */
    private Drawable m42380a(@NonNull Context context, @DrawableRes int i, boolean z, @NonNull Drawable drawable) {
        ColorStateList b = m42368b(context, i);
        if (b != null) {
            if (DrawableUtils.m42431c(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable g = DrawableCompat.m39476g(drawable);
            DrawableCompat.m39487a(g, b);
            PorterDuff.Mode a = m42387a(i);
            if (a == null) {
                return g;
            }
            DrawableCompat.m39484a(g, a);
            return g;
        }
        AbstractC0273e eVar = this.f1701n;
        if ((eVar == null || !eVar.mo42359a(context, i, drawable)) && !m42382a(context, i, drawable) && z) {
            return null;
        }
        return drawable;
    }

    /* renamed from: d */
    private Drawable m42366d(@NonNull Context context, @DrawableRes int i) {
        int next;
        SimpleArrayMap<String, AbstractC0272d> iVar = this.f1696i;
        if (iVar == null || iVar.isEmpty()) {
            return null;
        }
        SparseArrayCompat<String> jVar = this.f1697j;
        if (jVar != null) {
            String a = jVar.m42196a(i);
            if (f1691d.equals(a) || (a != null && this.f1696i.get(a) == null)) {
                return null;
            }
        } else {
            this.f1697j = new SparseArrayCompat<>();
        }
        if (this.f1699l == null) {
            this.f1699l = new TypedValue();
        }
        TypedValue typedValue = this.f1699l;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long a2 = m42373a(typedValue);
        Drawable a3 = m42379a(context, a2);
        if (a3 != null) {
            return a3;
        }
        if (typedValue.string != null && typedValue.string.toString().endsWith(".xml")) {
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
                    this.f1697j.m42174g(i, name);
                    AbstractC0272d dVar = this.f1696i.get(name);
                    if (dVar != null) {
                        a3 = dVar.mo42356a(context, xml, asAttributeSet, context.getTheme());
                    }
                    if (a3 != null) {
                        a3.setChangingConfigurations(typedValue.changingConfigurations);
                        m42378a(context, a2, a3);
                    }
                } else {
                    throw new XmlPullParserException("No start tag found");
                }
            } catch (Exception e) {
                Log.e(f1688a, "Exception while inflating drawable", e);
            }
        }
        if (a3 == null) {
            this.f1697j.m42174g(i, f1691d);
        }
        return a3;
    }

    /* renamed from: a */
    private synchronized Drawable m42379a(@NonNull Context context, long j) {
        LongSparseArray<WeakReference<Drawable.ConstantState>> fVar = this.f1698k.get(context);
        if (fVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> a = fVar.m42264a(j);
        if (a != null) {
            Drawable.ConstantState constantState = a.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            fVar.m42252c(j);
        }
        return null;
    }

    /* renamed from: a */
    private synchronized boolean m42378a(@NonNull Context context, long j, @NonNull Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        LongSparseArray<WeakReference<Drawable.ConstantState>> fVar = this.f1698k.get(context);
        if (fVar == null) {
            fVar = new LongSparseArray<>();
            this.f1698k.put(context, fVar);
        }
        fVar.m42248d(j, new WeakReference<>(constantState));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized Drawable m42377a(@NonNull Context context, @NonNull VectorEnabledTintResources akVar, @DrawableRes int i) {
        Drawable d = m42366d(context, i);
        if (d == null) {
            d = akVar.m42663a(i);
        }
        if (d == null) {
            return null;
        }
        return m42380a(context, i, false, d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m42382a(@NonNull Context context, @DrawableRes int i, @NonNull Drawable drawable) {
        AbstractC0273e eVar = this.f1701n;
        return eVar != null && eVar.mo42357b(context, i, drawable);
    }

    /* renamed from: a */
    private void m42370a(@NonNull String str, @NonNull AbstractC0272d dVar) {
        if (this.f1696i == null) {
            this.f1696i = new SimpleArrayMap<>();
        }
        this.f1696i.put(str, dVar);
    }

    /* renamed from: a */
    PorterDuff.Mode m42387a(int i) {
        AbstractC0273e eVar = this.f1701n;
        if (eVar == null) {
            return null;
        }
        return eVar.mo42361a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized ColorStateList m42368b(@NonNull Context context, @DrawableRes int i) {
        ColorStateList e;
        e = m42365e(context, i);
        if (e == null) {
            e = this.f1701n == null ? null : this.f1701n.mo42360a(context, i);
            if (e != null) {
                m42383a(context, i, e);
            }
        }
        return e;
    }

    /* renamed from: e */
    private ColorStateList m42365e(@NonNull Context context, @DrawableRes int i) {
        SparseArrayCompat<ColorStateList> jVar;
        WeakHashMap<Context, SparseArrayCompat<ColorStateList>> weakHashMap = this.f1695h;
        if (weakHashMap == null || (jVar = weakHashMap.get(context)) == null) {
            return null;
        }
        return jVar.m42196a(i);
    }

    /* renamed from: a */
    private void m42383a(@NonNull Context context, @DrawableRes int i, @NonNull ColorStateList colorStateList) {
        if (this.f1695h == null) {
            this.f1695h = new WeakHashMap<>();
        }
        SparseArrayCompat<ColorStateList> jVar = this.f1695h.get(context);
        if (jVar == null) {
            jVar = new SparseArrayCompat<>();
            this.f1695h.put(context, jVar);
        }
        jVar.m42174g(i, colorStateList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: androidx.appcompat.widget.v$c */
    /* loaded from: classes.dex */
    public static class C0271c extends LruCache<Integer, PorterDuffColorFilter> {
        public C0271c(int i) {
            super(i);
        }

        /* renamed from: a */
        PorterDuffColorFilter m42364a(int i, PorterDuff.Mode mode) {
            return m42241a((C0271c) Integer.valueOf(m42362b(i, mode)));
        }

        /* renamed from: a */
        PorterDuffColorFilter m42363a(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return m42240a((C0271c) Integer.valueOf(m42362b(i, mode)), (Integer) porterDuffColorFilter);
        }

        /* renamed from: b */
        private static int m42362b(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m42374a(Drawable drawable, TintInfo adVar, int[] iArr) {
        if (!DrawableUtils.m42431c(drawable) || drawable.mutate() == drawable) {
            if (adVar.f1466d || adVar.f1465c) {
                drawable.setColorFilter(m42376a(adVar.f1466d ? adVar.f1463a : null, adVar.f1465c ? adVar.f1464b : f1690c, iArr));
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
                return;
            }
            return;
        }
        Log.d(f1688a, "Mutated drawable is not the same instance as the input.");
    }

    /* renamed from: a */
    private static PorterDuffColorFilter m42376a(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m42386a(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* renamed from: a */
    public static synchronized PorterDuffColorFilter m42386a(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter a;
        synchronized (ResourceManagerInternal.class) {
            a = f1694g.m42364a(i, mode);
            if (a == null) {
                a = new PorterDuffColorFilter(i, mode);
                f1694g.m42363a(i, mode, a);
            }
        }
        return a;
    }

    /* renamed from: b */
    private void m42369b(@NonNull Context context) {
        if (!this.f1700m) {
            this.f1700m = true;
            Drawable a = m42384a(context, C0137R.C0138drawable.abc_vector_test);
            if (a == null || !m42375a(a)) {
                this.f1700m = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
    }

    /* renamed from: a */
    private static boolean m42375a(@NonNull Drawable drawable) {
        return (drawable instanceof VectorDrawableCompat) || f1692e.equals(drawable.getClass().getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: androidx.appcompat.widget.v$f */
    /* loaded from: classes.dex */
    public static class C0274f implements AbstractC0272d {
        C0274f() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.AbstractC0272d
        /* renamed from: a */
        public Drawable mo42356a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            try {
                return VectorDrawableCompat.m35328a(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: androidx.appcompat.widget.v$b */
    /* loaded from: classes.dex */
    public static class C0270b implements AbstractC0272d {
        C0270b() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.AbstractC0272d
        /* renamed from: a */
        public Drawable mo42356a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            try {
                return AnimatedVectorDrawableCompat.m35369a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ResourceManagerInternal.java */
    @RequiresApi(11)
    /* renamed from: androidx.appcompat.widget.v$a */
    /* loaded from: classes.dex */
    public static class C0269a implements AbstractC0272d {
        C0269a() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.AbstractC0272d
        /* renamed from: a */
        public Drawable mo42356a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            try {
                return AnimatedStateListDrawableCompat.m43422a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e);
                return null;
            }
        }
    }
}

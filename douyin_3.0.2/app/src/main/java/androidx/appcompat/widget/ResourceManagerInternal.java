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
import androidx.appcompat.resources.C0133R;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.p013b.ArrayMap;
import androidx.p013b.LongSparseArray;
import androidx.p013b.LruCache;
import androidx.p013b.SparseArrayCompat;
import androidx.vectordrawable.p058a.p059a.AnimatedVectorDrawableCompat;
import androidx.vectordrawable.p058a.p059a.VectorDrawableCompat;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.widget.v */
/* loaded from: classes.dex */
public final class ResourceManagerInternal {

    /* renamed from: a */
    private static final String f1695a = "ResourceManagerInternal";

    /* renamed from: b */
    private static final boolean f1696b = false;

    /* renamed from: d */
    private static final String f1698d = "appcompat_skip_skip";

    /* renamed from: e */
    private static final String f1699e = "android.graphics.drawable.VectorDrawable";

    /* renamed from: f */
    private static ResourceManagerInternal f1700f;

    /* renamed from: h */
    private WeakHashMap<Context, SparseArrayCompat<ColorStateList>> f1702h;

    /* renamed from: i */
    private ArrayMap<String, AbstractC0267d> f1703i;

    /* renamed from: j */
    private SparseArrayCompat<String> f1704j;

    /* renamed from: k */
    private final WeakHashMap<Context, LongSparseArray<WeakReference<Drawable.ConstantState>>> f1705k = new WeakHashMap<>(0);

    /* renamed from: l */
    private TypedValue f1706l;

    /* renamed from: m */
    private boolean f1707m;

    /* renamed from: n */
    private AbstractC0268e f1708n;

    /* renamed from: c */
    private static final PorterDuff.Mode f1697c = PorterDuff.Mode.SRC_IN;

    /* renamed from: g */
    private static final C0266c f1701g = new C0266c(6);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: androidx.appcompat.widget.v$d */
    /* loaded from: classes.dex */
    public interface AbstractC0267d {
        /* renamed from: a */
        Drawable mo37434a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ResourceManagerInternal.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: androidx.appcompat.widget.v$e */
    /* loaded from: classes.dex */
    public interface AbstractC0268e {
        /* renamed from: a */
        ColorStateList mo37438a(@NonNull Context context, @DrawableRes int i);

        /* renamed from: a */
        PorterDuff.Mode mo37439a(int i);

        /* renamed from: a */
        Drawable mo37436a(@NonNull ResourceManagerInternal vVar, @NonNull Context context, @DrawableRes int i);

        /* renamed from: a */
        boolean mo37437a(@NonNull Context context, @DrawableRes int i, @NonNull Drawable drawable);

        /* renamed from: b */
        boolean mo37435b(@NonNull Context context, @DrawableRes int i, @NonNull Drawable drawable);
    }

    /* renamed from: a */
    public static synchronized ResourceManagerInternal m37468a() {
        ResourceManagerInternal vVar;
        synchronized (ResourceManagerInternal.class) {
            if (f1700f == null) {
                f1700f = new ResourceManagerInternal();
                m37451a(f1700f);
            }
            vVar = f1700f;
        }
        return vVar;
    }

    /* renamed from: a */
    private static void m37451a(@NonNull ResourceManagerInternal vVar) {
        if (Build.VERSION.SDK_INT < 24) {
            vVar.m37450a("vector", new C0269f());
            vVar.m37450a("animated-vector", new C0265b());
            vVar.m37450a("animated-selector", new C0264a());
        }
    }

    /* renamed from: a */
    public synchronized void m37452a(AbstractC0268e eVar) {
        this.f1708n = eVar;
    }

    /* renamed from: a */
    public synchronized Drawable m37464a(@NonNull Context context, @DrawableRes int i) {
        return m37461a(context, i, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized Drawable m37461a(@NonNull Context context, @DrawableRes int i, boolean z) {
        Drawable d;
        m37448b(context);
        d = m37444d(context, i);
        if (d == null) {
            d = m37445c(context, i);
        }
        if (d == null) {
            d = ContextCompat.m35941a(context, i);
        }
        if (d != null) {
            d = m37460a(context, i, z, d);
        }
        if (d != null) {
            DrawableUtils.m37512b(d);
        }
        return d;
    }

    /* renamed from: a */
    public synchronized void m37465a(@NonNull Context context) {
        LongSparseArray<WeakReference<Drawable.ConstantState>> fVar = this.f1705k.get(context);
        if (fVar != null) {
            fVar.m37328d();
        }
    }

    /* renamed from: a */
    private static long m37453a(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    /* renamed from: c */
    private Drawable m37445c(@NonNull Context context, @DrawableRes int i) {
        if (this.f1706l == null) {
            this.f1706l = new TypedValue();
        }
        TypedValue typedValue = this.f1706l;
        context.getResources().getValue(i, typedValue, true);
        long a = m37453a(typedValue);
        Drawable a2 = m37459a(context, a);
        if (a2 != null) {
            return a2;
        }
        AbstractC0268e eVar = this.f1708n;
        Drawable a3 = eVar == null ? null : eVar.mo37436a(this, context, i);
        if (a3 != null) {
            a3.setChangingConfigurations(typedValue.changingConfigurations);
            m37458a(context, a, a3);
        }
        return a3;
    }

    /* renamed from: a */
    private Drawable m37460a(@NonNull Context context, @DrawableRes int i, boolean z, @NonNull Drawable drawable) {
        ColorStateList b = m37447b(context, i);
        if (b != null) {
            if (DrawableUtils.m37511c(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable g = DrawableCompat.m35677g(drawable);
            DrawableCompat.m35688a(g, b);
            PorterDuff.Mode a = m37467a(i);
            if (a == null) {
                return g;
            }
            DrawableCompat.m35685a(g, a);
            return g;
        }
        AbstractC0268e eVar = this.f1708n;
        if ((eVar == null || !eVar.mo37437a(context, i, drawable)) && !m37462a(context, i, drawable) && z) {
            return null;
        }
        return drawable;
    }

    /* renamed from: d */
    private Drawable m37444d(@NonNull Context context, @DrawableRes int i) {
        int next;
        ArrayMap<String, AbstractC0267d> aVar = this.f1703i;
        if (aVar == null || aVar.isEmpty()) {
            return null;
        }
        SparseArrayCompat<String> jVar = this.f1704j;
        if (jVar != null) {
            String a = jVar.m37274a(i);
            if (f1698d.equals(a) || (a != null && this.f1703i.get(a) == null)) {
                return null;
            }
        } else {
            this.f1704j = new SparseArrayCompat<>();
        }
        if (this.f1706l == null) {
            this.f1706l = new TypedValue();
        }
        TypedValue typedValue = this.f1706l;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long a2 = m37453a(typedValue);
        Drawable a3 = m37459a(context, a2);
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
                    this.f1704j.m37252g(i, name);
                    AbstractC0267d dVar = this.f1703i.get(name);
                    if (dVar != null) {
                        a3 = dVar.mo37434a(context, xml, asAttributeSet, context.getTheme());
                    }
                    if (a3 != null) {
                        a3.setChangingConfigurations(typedValue.changingConfigurations);
                        m37458a(context, a2, a3);
                    }
                } else {
                    throw new XmlPullParserException("No start tag found");
                }
            } catch (Exception e) {
                Log.e(f1695a, "Exception while inflating drawable", e);
            }
        }
        if (a3 == null) {
            this.f1704j.m37252g(i, f1698d);
        }
        return a3;
    }

    /* renamed from: a */
    private synchronized Drawable m37459a(@NonNull Context context, long j) {
        LongSparseArray<WeakReference<Drawable.ConstantState>> fVar = this.f1705k.get(context);
        if (fVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> a = fVar.m37342a(j);
        if (a != null) {
            Drawable.ConstantState constantState = a.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            fVar.m37335b(j);
        }
        return null;
    }

    /* renamed from: a */
    private synchronized boolean m37458a(@NonNull Context context, long j, @NonNull Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        LongSparseArray<WeakReference<Drawable.ConstantState>> fVar = this.f1705k.get(context);
        if (fVar == null) {
            fVar = new LongSparseArray<>();
            this.f1705k.put(context, fVar);
        }
        fVar.m37326d(j, new WeakReference<>(constantState));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized Drawable m37457a(@NonNull Context context, @NonNull VectorEnabledTintResources akVar, @DrawableRes int i) {
        Drawable d = m37444d(context, i);
        if (d == null) {
            d = akVar.m37743a(i);
        }
        if (d == null) {
            return null;
        }
        return m37460a(context, i, false, d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m37462a(@NonNull Context context, @DrawableRes int i, @NonNull Drawable drawable) {
        AbstractC0268e eVar = this.f1708n;
        return eVar != null && eVar.mo37435b(context, i, drawable);
    }

    /* renamed from: a */
    private void m37450a(@NonNull String str, @NonNull AbstractC0267d dVar) {
        if (this.f1703i == null) {
            this.f1703i = new ArrayMap<>();
        }
        this.f1703i.put(str, dVar);
    }

    /* renamed from: b */
    private void m37446b(@NonNull String str, @NonNull AbstractC0267d dVar) {
        ArrayMap<String, AbstractC0267d> aVar = this.f1703i;
        if (aVar != null && aVar.get(str) == dVar) {
            this.f1703i.remove(str);
        }
    }

    /* renamed from: a */
    private static boolean m37449a(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    PorterDuff.Mode m37467a(int i) {
        AbstractC0268e eVar = this.f1708n;
        if (eVar == null) {
            return null;
        }
        return eVar.mo37439a(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized ColorStateList m37447b(@NonNull Context context, @DrawableRes int i) {
        ColorStateList e;
        e = m37443e(context, i);
        if (e == null) {
            e = this.f1708n == null ? null : this.f1708n.mo37438a(context, i);
            if (e != null) {
                m37463a(context, i, e);
            }
        }
        return e;
    }

    /* renamed from: e */
    private ColorStateList m37443e(@NonNull Context context, @DrawableRes int i) {
        SparseArrayCompat<ColorStateList> jVar;
        WeakHashMap<Context, SparseArrayCompat<ColorStateList>> weakHashMap = this.f1702h;
        if (weakHashMap == null || (jVar = weakHashMap.get(context)) == null) {
            return null;
        }
        return jVar.m37274a(i);
    }

    /* renamed from: a */
    private void m37463a(@NonNull Context context, @DrawableRes int i, @NonNull ColorStateList colorStateList) {
        if (this.f1702h == null) {
            this.f1702h = new WeakHashMap<>();
        }
        SparseArrayCompat<ColorStateList> jVar = this.f1702h.get(context);
        if (jVar == null) {
            jVar = new SparseArrayCompat<>();
            this.f1702h.put(context, jVar);
        }
        jVar.m37252g(i, colorStateList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: androidx.appcompat.widget.v$c */
    /* loaded from: classes.dex */
    public static class C0266c extends LruCache<Integer, PorterDuffColorFilter> {
        public C0266c(int i) {
            super(i);
        }

        /* renamed from: a */
        PorterDuffColorFilter m37442a(int i, PorterDuff.Mode mode) {
            return m37319a((C0266c) Integer.valueOf(m37440b(i, mode)));
        }

        /* renamed from: a */
        PorterDuffColorFilter m37441a(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return m37318a((C0266c) Integer.valueOf(m37440b(i, mode)), (Integer) porterDuffColorFilter);
        }

        /* renamed from: b */
        private static int m37440b(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m37454a(Drawable drawable, TintInfo adVar, int[] iArr) {
        if (!DrawableUtils.m37511c(drawable) || drawable.mutate() == drawable) {
            if (adVar.f1472d || adVar.f1471c) {
                drawable.setColorFilter(m37456a(adVar.f1472d ? adVar.f1469a : null, adVar.f1471c ? adVar.f1470b : f1697c, iArr));
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
                return;
            }
            return;
        }
        Log.d(f1695a, "Mutated drawable is not the same instance as the input.");
    }

    /* renamed from: a */
    private static PorterDuffColorFilter m37456a(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m37466a(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* renamed from: a */
    public static synchronized PorterDuffColorFilter m37466a(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter a;
        synchronized (ResourceManagerInternal.class) {
            a = f1701g.m37442a(i, mode);
            if (a == null) {
                a = new PorterDuffColorFilter(i, mode);
                f1701g.m37441a(i, mode, a);
            }
        }
        return a;
    }

    /* renamed from: b */
    private void m37448b(@NonNull Context context) {
        if (!this.f1707m) {
            this.f1707m = true;
            Drawable a = m37464a(context, C0133R.C0134drawable.abc_vector_test);
            if (a == null || !m37455a(a)) {
                this.f1707m = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
    }

    /* renamed from: a */
    private static boolean m37455a(@NonNull Drawable drawable) {
        return (drawable instanceof VectorDrawableCompat) || f1699e.equals(drawable.getClass().getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: androidx.appcompat.widget.v$f */
    /* loaded from: classes.dex */
    public static class C0269f implements AbstractC0267d {
        C0269f() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.AbstractC0267d
        /* renamed from: a */
        public Drawable mo37434a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            try {
                return VectorDrawableCompat.m31342a(context.getResources(), xmlPullParser, attributeSet, theme);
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
    public static class C0265b implements AbstractC0267d {
        C0265b() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.AbstractC0267d
        /* renamed from: a */
        public Drawable mo37434a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            try {
                return AnimatedVectorDrawableCompat.m31383a(context, context.getResources(), xmlPullParser, attributeSet, theme);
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
    public static class C0264a implements AbstractC0267d {
        C0264a() {
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.AbstractC0267d
        /* renamed from: a */
        public Drawable mo37434a(@NonNull Context context, @NonNull XmlPullParser xmlPullParser, @NonNull AttributeSet attributeSet, @Nullable Resources.Theme theme) {
            try {
                return AnimatedStateListDrawableCompat.m38498a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e);
                return null;
            }
        }
    }
}

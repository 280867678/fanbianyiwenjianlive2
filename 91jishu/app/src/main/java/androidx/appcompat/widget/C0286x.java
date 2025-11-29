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
import androidx.core.content.C0464b;
import androidx.core.graphics.drawable.C0485a;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p007a.p010l.p011a.C0875a;
import p006b.p007a.p012m.C0890a;
import p006b.p020d.C0931d;
import p006b.p020d.C0932e;
import p006b.p020d.C0939g;
import p006b.p020d.C0940h;
import p006b.p059r.p060a.p061a.C1344c;
import p006b.p059r.p060a.p061a.C1354i;

/* renamed from: androidx.appcompat.widget.x */
/* loaded from: classes.dex */
public final class C0286x {

    /* renamed from: b */
    private static C0286x f1323b;

    /* renamed from: d */
    private WeakHashMap<Context, C0940h<ColorStateList>> f1325d;

    /* renamed from: e */
    private C0939g<String, AbstractC0290d> f1326e;

    /* renamed from: f */
    private C0940h<String> f1327f;

    /* renamed from: g */
    private final WeakHashMap<Context, C0931d<WeakReference<Drawable.ConstantState>>> f1328g = new WeakHashMap<>(0);

    /* renamed from: h */
    private TypedValue f1329h;

    /* renamed from: i */
    private boolean f1330i;

    /* renamed from: j */
    private AbstractC0291e f1331j;

    /* renamed from: a */
    private static final PorterDuff.Mode f1322a = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    private static final C0289c f1324c = new C0289c(6);

    /* renamed from: androidx.appcompat.widget.x$a */
    /* loaded from: classes.dex */
    public static class C0287a implements AbstractC0290d {
        C0287a() {
        }

        @Override // androidx.appcompat.widget.C0286x.AbstractC0290d
        /* renamed from: a */
        public Drawable mo25446a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C0875a.m22735m(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e);
                return null;
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.x$b */
    /* loaded from: classes.dex */
    public static class C0288b implements AbstractC0290d {
        C0288b() {
        }

        @Override // androidx.appcompat.widget.C0286x.AbstractC0290d
        /* renamed from: a */
        public Drawable mo25446a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C1344c.m20937a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
                return null;
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.x$c */
    /* loaded from: classes.dex */
    public static class C0289c extends C0932e<Integer, PorterDuffColorFilter> {
        public C0289c(int i) {
            super(i);
        }

        /* renamed from: h */
        private static int m25454h(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }

        /* renamed from: i */
        PorterDuffColorFilter m25453i(int i, PorterDuff.Mode mode) {
            return m22561c(Integer.valueOf(m25454h(i, mode)));
        }

        /* renamed from: j */
        PorterDuffColorFilter m25452j(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return m22560d(Integer.valueOf(m25454h(i, mode)), porterDuffColorFilter);
        }
    }

    /* renamed from: androidx.appcompat.widget.x$d */
    /* loaded from: classes.dex */
    public interface AbstractC0290d {
        /* renamed from: a */
        Drawable mo25446a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* renamed from: androidx.appcompat.widget.x$e */
    /* loaded from: classes.dex */
    public interface AbstractC0291e {
        /* renamed from: a */
        boolean mo25451a(Context context, int i, Drawable drawable);

        /* renamed from: b */
        PorterDuff.Mode mo25450b(int i);

        /* renamed from: c */
        Drawable mo25449c(C0286x c0286x, Context context, int i);

        /* renamed from: d */
        ColorStateList mo25448d(Context context, int i);

        /* renamed from: e */
        boolean mo25447e(Context context, int i, Drawable drawable);
    }

    /* renamed from: androidx.appcompat.widget.x$f */
    /* loaded from: classes.dex */
    public static class C0292f implements AbstractC0290d {
        C0292f() {
        }

        @Override // androidx.appcompat.widget.C0286x.AbstractC0290d
        /* renamed from: a */
        public Drawable mo25446a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C1354i.m20904c(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
                return null;
            }
        }
    }

    /* renamed from: a */
    private void m25478a(String str, AbstractC0290d abstractC0290d) {
        if (this.f1326e == null) {
            this.f1326e = new C0939g<>();
        }
        this.f1326e.put(str, abstractC0290d);
    }

    /* renamed from: b */
    private synchronized boolean m25477b(Context context, long j, Drawable drawable) {
        boolean z;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            C0931d<WeakReference<Drawable.ConstantState>> c0931d = this.f1328g.get(context);
            if (c0931d == null) {
                c0931d = new C0931d<>();
                this.f1328g.put(context, c0931d);
            }
            c0931d.m22568i(j, new WeakReference<>(constantState));
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    /* renamed from: c */
    private void m25476c(Context context, int i, ColorStateList colorStateList) {
        if (this.f1325d == null) {
            this.f1325d = new WeakHashMap<>();
        }
        C0940h<ColorStateList> c0940h = this.f1325d.get(context);
        if (c0940h == null) {
            c0940h = new C0940h<>();
            this.f1325d.put(context, c0940h);
        }
        c0940h.m22526a(i, colorStateList);
    }

    /* renamed from: d */
    private void m25475d(Context context) {
        if (this.f1330i) {
            return;
        }
        this.f1330i = true;
        Drawable m25469j = m25469j(context, C0890a.f4747a);
        if (m25469j != null && m25462q(m25469j)) {
            return;
        }
        this.f1330i = false;
        throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
    }

    /* renamed from: e */
    private static long m25474e(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    /* renamed from: f */
    private Drawable m25473f(Context context, int i) {
        if (this.f1329h == null) {
            this.f1329h = new TypedValue();
        }
        TypedValue typedValue = this.f1329h;
        context.getResources().getValue(i, typedValue, true);
        long m25474e = m25474e(typedValue);
        Drawable m25470i = m25470i(context, m25474e);
        if (m25470i != null) {
            return m25470i;
        }
        AbstractC0291e abstractC0291e = this.f1331j;
        Drawable mo25449c = abstractC0291e == null ? null : abstractC0291e.mo25449c(this, context, i);
        if (mo25449c != null) {
            mo25449c.setChangingConfigurations(typedValue.changingConfigurations);
            m25477b(context, m25474e, mo25449c);
        }
        return mo25449c;
    }

    /* renamed from: g */
    private static PorterDuffColorFilter m25472g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m25467l(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* renamed from: h */
    public static synchronized C0286x m25471h() {
        C0286x c0286x;
        synchronized (C0286x.class) {
            if (f1323b == null) {
                C0286x c0286x2 = new C0286x();
                f1323b = c0286x2;
                m25463p(c0286x2);
            }
            c0286x = f1323b;
        }
        return c0286x;
    }

    /* renamed from: i */
    private synchronized Drawable m25470i(Context context, long j) {
        C0931d<WeakReference<Drawable.ConstantState>> c0931d = this.f1328g.get(context);
        if (c0931d == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> m22572e = c0931d.m22572e(j);
        if (m22572e != null) {
            Drawable.ConstantState constantState = m22572e.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c0931d.m22567j(j);
        }
        return null;
    }

    /* renamed from: l */
    public static synchronized PorterDuffColorFilter m25467l(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter m25453i;
        synchronized (C0286x.class) {
            C0289c c0289c = f1324c;
            m25453i = c0289c.m25453i(i, mode);
            if (m25453i == null) {
                m25453i = new PorterDuffColorFilter(i, mode);
                c0289c.m25452j(i, mode, m25453i);
            }
        }
        return m25453i;
    }

    /* renamed from: n */
    private ColorStateList m25465n(Context context, int i) {
        C0940h<ColorStateList> c0940h;
        WeakHashMap<Context, C0940h<ColorStateList>> weakHashMap = this.f1325d;
        if (weakHashMap == null || (c0940h = weakHashMap.get(context)) == null) {
            return null;
        }
        return c0940h.m22522e(i);
    }

    /* renamed from: p */
    private static void m25463p(C0286x c0286x) {
        if (Build.VERSION.SDK_INT < 24) {
            c0286x.m25478a("vector", new C0292f());
            c0286x.m25478a("animated-vector", new C0288b());
            c0286x.m25478a("animated-selector", new C0287a());
        }
    }

    /* renamed from: q */
    private static boolean m25462q(Drawable drawable) {
        return (drawable instanceof C1354i) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    /* renamed from: r */
    private Drawable m25461r(Context context, int i) {
        int next;
        C0939g<String, AbstractC0290d> c0939g = this.f1326e;
        if (c0939g == null || c0939g.isEmpty()) {
            return null;
        }
        C0940h<String> c0940h = this.f1327f;
        if (c0940h != null) {
            String m22522e = c0940h.m22522e(i);
            if ("appcompat_skip_skip".equals(m22522e) || (m22522e != null && this.f1326e.get(m22522e) == null)) {
                return null;
            }
        } else {
            this.f1327f = new C0940h<>();
        }
        if (this.f1329h == null) {
            this.f1329h = new TypedValue();
        }
        TypedValue typedValue = this.f1329h;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long m25474e = m25474e(typedValue);
        Drawable m25470i = m25470i(context, m25474e);
        if (m25470i != null) {
            return m25470i;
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
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f1327f.m22526a(i, name);
                AbstractC0290d abstractC0290d = this.f1326e.get(name);
                if (abstractC0290d != null) {
                    m25470i = abstractC0290d.mo25446a(context, xml, asAttributeSet, context.getTheme());
                }
                if (m25470i != null) {
                    m25470i.setChangingConfigurations(typedValue.changingConfigurations);
                    m25477b(context, m25474e, m25470i);
                }
            } catch (Exception e) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e);
            }
        }
        if (m25470i == null) {
            this.f1327f.m22526a(i, "appcompat_skip_skip");
        }
        return m25470i;
    }

    /* renamed from: v */
    private Drawable m25457v(Context context, int i, boolean z, Drawable drawable) {
        ColorStateList m25466m = m25466m(context, i);
        if (m25466m == null) {
            AbstractC0291e abstractC0291e = this.f1331j;
            if ((abstractC0291e != null && abstractC0291e.mo25447e(context, i, drawable)) || m25455x(context, i, drawable) || !z) {
                return drawable;
            }
            return null;
        }
        if (C0268r.m25545a(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable m24537r = C0485a.m24537r(drawable);
        C0485a.m24540o(m24537r, m25466m);
        PorterDuff.Mode m25464o = m25464o(i);
        if (m25464o == null) {
            return m24537r;
        }
        C0485a.m24539p(m24537r, m25464o);
        return m24537r;
    }

    /* renamed from: w */
    public static void m25456w(Drawable drawable, C0237e0 c0237e0, int[] iArr) {
        if (C0268r.m25545a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z = c0237e0.f1136d;
        if (z || c0237e0.f1135c) {
            drawable.setColorFilter(m25472g(z ? c0237e0.f1133a : null, c0237e0.f1135c ? c0237e0.f1134b : f1322a, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT > 23) {
            return;
        }
        drawable.invalidateSelf();
    }

    /* renamed from: j */
    public synchronized Drawable m25469j(Context context, int i) {
        return m25468k(context, i, false);
    }

    /* renamed from: k */
    public synchronized Drawable m25468k(Context context, int i, boolean z) {
        Drawable m25461r;
        m25475d(context);
        m25461r = m25461r(context, i);
        if (m25461r == null) {
            m25461r = m25473f(context, i);
        }
        if (m25461r == null) {
            m25461r = C0464b.m24645d(context, i);
        }
        if (m25461r != null) {
            m25461r = m25457v(context, i, z, m25461r);
        }
        if (m25461r != null) {
            C0268r.m25544b(m25461r);
        }
        return m25461r;
    }

    /* renamed from: m */
    public synchronized ColorStateList m25466m(Context context, int i) {
        ColorStateList m25465n;
        m25465n = m25465n(context, i);
        if (m25465n == null) {
            AbstractC0291e abstractC0291e = this.f1331j;
            m25465n = abstractC0291e == null ? null : abstractC0291e.mo25448d(context, i);
            if (m25465n != null) {
                m25476c(context, i, m25465n);
            }
        }
        return m25465n;
    }

    /* renamed from: o */
    PorterDuff.Mode m25464o(int i) {
        AbstractC0291e abstractC0291e = this.f1331j;
        if (abstractC0291e == null) {
            return null;
        }
        return abstractC0291e.mo25450b(i);
    }

    /* renamed from: s */
    public synchronized void m25460s(Context context) {
        C0931d<WeakReference<Drawable.ConstantState>> c0931d = this.f1328g.get(context);
        if (c0931d != null) {
            c0931d.m22575b();
        }
    }

    /* renamed from: t */
    public synchronized Drawable m25459t(Context context, C0256l0 c0256l0, int i) {
        Drawable m25461r = m25461r(context, i);
        if (m25461r == null) {
            m25461r = c0256l0.m25646c(i);
        }
        if (m25461r != null) {
            return m25457v(context, i, false, m25461r);
        }
        return null;
    }

    /* renamed from: u */
    public synchronized void m25458u(AbstractC0291e abstractC0291e) {
        this.f1331j = abstractC0291e;
    }

    /* renamed from: x */
    public boolean m25455x(Context context, int i, Drawable drawable) {
        AbstractC0291e abstractC0291e = this.f1331j;
        return abstractC0291e != null && abstractC0291e.mo25451a(context, i, drawable);
    }
}

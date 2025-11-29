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
import p006b.p007a.p010l.p011a.C0883a;
import p006b.p007a.p012m.C0898a;
import p006b.p020d.C0939d;
import p006b.p020d.C0940e;
import p006b.p020d.C0947g;
import p006b.p020d.C0948h;
import p006b.p059r.p060a.p061a.C1352c;
import p006b.p059r.p060a.p061a.C1362i;

/* renamed from: androidx.appcompat.widget.x */
/* loaded from: classes.dex */
public final class C0286x {

    /* renamed from: b */
    private static C0286x f1323b;

    /* renamed from: d */
    private WeakHashMap<Context, C0948h<ColorStateList>> f1325d;

    /* renamed from: e */
    private C0947g<String, AbstractC0290d> f1326e;

    /* renamed from: f */
    private C0948h<String> f1327f;

    /* renamed from: g */
    private final WeakHashMap<Context, C0939d<WeakReference<Drawable.ConstantState>>> f1328g = new WeakHashMap<>(0);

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
        public Drawable mo26481a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C0883a.m23780m(context, context.getResources(), xmlPullParser, attributeSet, theme);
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
        public Drawable mo26481a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C1352c.m21982a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
                return null;
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.x$c */
    /* loaded from: classes.dex */
    public static class C0289c extends C0940e<Integer, PorterDuffColorFilter> {
        public C0289c(int i) {
            super(i);
        }

        /* renamed from: h */
        private static int m26489h(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }

        /* renamed from: i */
        PorterDuffColorFilter m26488i(int i, PorterDuff.Mode mode) {
            return m23606c(Integer.valueOf(m26489h(i, mode)));
        }

        /* renamed from: j */
        PorterDuffColorFilter m26487j(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return m23605d(Integer.valueOf(m26489h(i, mode)), porterDuffColorFilter);
        }
    }

    /* renamed from: androidx.appcompat.widget.x$d */
    /* loaded from: classes.dex */
    public interface AbstractC0290d {
        /* renamed from: a */
        Drawable mo26481a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* renamed from: androidx.appcompat.widget.x$e */
    /* loaded from: classes.dex */
    public interface AbstractC0291e {
        /* renamed from: a */
        boolean mo26486a(Context context, int i, Drawable drawable);

        /* renamed from: b */
        PorterDuff.Mode mo26485b(int i);

        /* renamed from: c */
        Drawable mo26484c(C0286x c0286x, Context context, int i);

        /* renamed from: d */
        ColorStateList mo26483d(Context context, int i);

        /* renamed from: e */
        boolean mo26482e(Context context, int i, Drawable drawable);
    }

    /* renamed from: androidx.appcompat.widget.x$f */
    /* loaded from: classes.dex */
    public static class C0292f implements AbstractC0290d {
        C0292f() {
        }

        @Override // androidx.appcompat.widget.C0286x.AbstractC0290d
        /* renamed from: a */
        public Drawable mo26481a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C1362i.m21949c(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
                return null;
            }
        }
    }

    /* renamed from: a */
    private void m26513a(String str, AbstractC0290d abstractC0290d) {
        if (this.f1326e == null) {
            this.f1326e = new C0947g<>();
        }
        this.f1326e.put(str, abstractC0290d);
    }

    /* renamed from: b */
    private synchronized boolean m26512b(Context context, long j, Drawable drawable) {
        boolean z;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            C0939d<WeakReference<Drawable.ConstantState>> c0939d = this.f1328g.get(context);
            if (c0939d == null) {
                c0939d = new C0939d<>();
                this.f1328g.put(context, c0939d);
            }
            c0939d.m23613i(j, new WeakReference<>(constantState));
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    /* renamed from: c */
    private void m26511c(Context context, int i, ColorStateList colorStateList) {
        if (this.f1325d == null) {
            this.f1325d = new WeakHashMap<>();
        }
        C0948h<ColorStateList> c0948h = this.f1325d.get(context);
        if (c0948h == null) {
            c0948h = new C0948h<>();
            this.f1325d.put(context, c0948h);
        }
        c0948h.m23571a(i, colorStateList);
    }

    /* renamed from: d */
    private void m26510d(Context context) {
        if (this.f1330i) {
            return;
        }
        this.f1330i = true;
        Drawable m26504j = m26504j(context, C0898a.f4732a);
        if (m26504j != null && m26497q(m26504j)) {
            return;
        }
        this.f1330i = false;
        throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
    }

    /* renamed from: e */
    private static long m26509e(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    /* renamed from: f */
    private Drawable m26508f(Context context, int i) {
        if (this.f1329h == null) {
            this.f1329h = new TypedValue();
        }
        TypedValue typedValue = this.f1329h;
        context.getResources().getValue(i, typedValue, true);
        long m26509e = m26509e(typedValue);
        Drawable m26505i = m26505i(context, m26509e);
        if (m26505i != null) {
            return m26505i;
        }
        AbstractC0291e abstractC0291e = this.f1331j;
        Drawable mo26484c = abstractC0291e == null ? null : abstractC0291e.mo26484c(this, context, i);
        if (mo26484c != null) {
            mo26484c.setChangingConfigurations(typedValue.changingConfigurations);
            m26512b(context, m26509e, mo26484c);
        }
        return mo26484c;
    }

    /* renamed from: g */
    private static PorterDuffColorFilter m26507g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m26502l(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* renamed from: h */
    public static synchronized C0286x m26506h() {
        C0286x c0286x;
        synchronized (C0286x.class) {
            if (f1323b == null) {
                C0286x c0286x2 = new C0286x();
                f1323b = c0286x2;
                m26498p(c0286x2);
            }
            c0286x = f1323b;
        }
        return c0286x;
    }

    /* renamed from: i */
    private synchronized Drawable m26505i(Context context, long j) {
        C0939d<WeakReference<Drawable.ConstantState>> c0939d = this.f1328g.get(context);
        if (c0939d == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> m23617e = c0939d.m23617e(j);
        if (m23617e != null) {
            Drawable.ConstantState constantState = m23617e.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c0939d.m23612j(j);
        }
        return null;
    }

    /* renamed from: l */
    public static synchronized PorterDuffColorFilter m26502l(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter m26488i;
        synchronized (C0286x.class) {
            C0289c c0289c = f1324c;
            m26488i = c0289c.m26488i(i, mode);
            if (m26488i == null) {
                m26488i = new PorterDuffColorFilter(i, mode);
                c0289c.m26487j(i, mode, m26488i);
            }
        }
        return m26488i;
    }

    /* renamed from: n */
    private ColorStateList m26500n(Context context, int i) {
        C0948h<ColorStateList> c0948h;
        WeakHashMap<Context, C0948h<ColorStateList>> weakHashMap = this.f1325d;
        if (weakHashMap == null || (c0948h = weakHashMap.get(context)) == null) {
            return null;
        }
        return c0948h.m23567e(i);
    }

    /* renamed from: p */
    private static void m26498p(C0286x c0286x) {
        if (Build.VERSION.SDK_INT < 24) {
            c0286x.m26513a("vector", new C0292f());
            c0286x.m26513a("animated-vector", new C0288b());
            c0286x.m26513a("animated-selector", new C0287a());
        }
    }

    /* renamed from: q */
    private static boolean m26497q(Drawable drawable) {
        return (drawable instanceof C1362i) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    /* renamed from: r */
    private Drawable m26496r(Context context, int i) {
        int next;
        C0947g<String, AbstractC0290d> c0947g = this.f1326e;
        if (c0947g == null || c0947g.isEmpty()) {
            return null;
        }
        C0948h<String> c0948h = this.f1327f;
        if (c0948h != null) {
            String m23567e = c0948h.m23567e(i);
            if ("appcompat_skip_skip".equals(m23567e) || (m23567e != null && this.f1326e.get(m23567e) == null)) {
                return null;
            }
        } else {
            this.f1327f = new C0948h<>();
        }
        if (this.f1329h == null) {
            this.f1329h = new TypedValue();
        }
        TypedValue typedValue = this.f1329h;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long m26509e = m26509e(typedValue);
        Drawable m26505i = m26505i(context, m26509e);
        if (m26505i != null) {
            return m26505i;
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
                this.f1327f.m23571a(i, name);
                AbstractC0290d abstractC0290d = this.f1326e.get(name);
                if (abstractC0290d != null) {
                    m26505i = abstractC0290d.mo26481a(context, xml, asAttributeSet, context.getTheme());
                }
                if (m26505i != null) {
                    m26505i.setChangingConfigurations(typedValue.changingConfigurations);
                    m26512b(context, m26509e, m26505i);
                }
            } catch (Exception e) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e);
            }
        }
        if (m26505i == null) {
            this.f1327f.m23571a(i, "appcompat_skip_skip");
        }
        return m26505i;
    }

    /* renamed from: v */
    private Drawable m26492v(Context context, int i, boolean z, Drawable drawable) {
        ColorStateList m26501m = m26501m(context, i);
        if (m26501m == null) {
            AbstractC0291e abstractC0291e = this.f1331j;
            if ((abstractC0291e != null && abstractC0291e.mo26482e(context, i, drawable)) || m26490x(context, i, drawable) || !z) {
                return drawable;
            }
            return null;
        }
        if (C0268r.m26580a(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable m25572r = C0485a.m25572r(drawable);
        C0485a.m25575o(m25572r, m26501m);
        PorterDuff.Mode m26499o = m26499o(i);
        if (m26499o == null) {
            return m25572r;
        }
        C0485a.m25574p(m25572r, m26499o);
        return m25572r;
    }

    /* renamed from: w */
    public static void m26491w(Drawable drawable, C0237e0 c0237e0, int[] iArr) {
        if (C0268r.m26580a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z = c0237e0.f1136d;
        if (z || c0237e0.f1135c) {
            drawable.setColorFilter(m26507g(z ? c0237e0.f1133a : null, c0237e0.f1135c ? c0237e0.f1134b : f1322a, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT > 23) {
            return;
        }
        drawable.invalidateSelf();
    }

    /* renamed from: j */
    public synchronized Drawable m26504j(Context context, int i) {
        return m26503k(context, i, false);
    }

    /* renamed from: k */
    public synchronized Drawable m26503k(Context context, int i, boolean z) {
        Drawable m26496r;
        m26510d(context);
        m26496r = m26496r(context, i);
        if (m26496r == null) {
            m26496r = m26508f(context, i);
        }
        if (m26496r == null) {
            m26496r = C0464b.m25680d(context, i);
        }
        if (m26496r != null) {
            m26496r = m26492v(context, i, z, m26496r);
        }
        if (m26496r != null) {
            C0268r.m26579b(m26496r);
        }
        return m26496r;
    }

    /* renamed from: m */
    public synchronized ColorStateList m26501m(Context context, int i) {
        ColorStateList m26500n;
        m26500n = m26500n(context, i);
        if (m26500n == null) {
            AbstractC0291e abstractC0291e = this.f1331j;
            m26500n = abstractC0291e == null ? null : abstractC0291e.mo26483d(context, i);
            if (m26500n != null) {
                m26511c(context, i, m26500n);
            }
        }
        return m26500n;
    }

    /* renamed from: o */
    PorterDuff.Mode m26499o(int i) {
        AbstractC0291e abstractC0291e = this.f1331j;
        if (abstractC0291e == null) {
            return null;
        }
        return abstractC0291e.mo26485b(i);
    }

    /* renamed from: s */
    public synchronized void m26495s(Context context) {
        C0939d<WeakReference<Drawable.ConstantState>> c0939d = this.f1328g.get(context);
        if (c0939d != null) {
            c0939d.m23620b();
        }
    }

    /* renamed from: t */
    public synchronized Drawable m26494t(Context context, C0256l0 c0256l0, int i) {
        Drawable m26496r = m26496r(context, i);
        if (m26496r == null) {
            m26496r = c0256l0.m26681c(i);
        }
        if (m26496r != null) {
            return m26492v(context, i, false, m26496r);
        }
        return null;
    }

    /* renamed from: u */
    public synchronized void m26493u(AbstractC0291e abstractC0291e) {
        this.f1331j = abstractC0291e;
    }

    /* renamed from: x */
    public boolean m26490x(Context context, int i, Drawable drawable) {
        AbstractC0291e abstractC0291e = this.f1331j;
        return abstractC0291e != null && abstractC0291e.mo26486a(context, i, drawable);
    }
}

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
import androidx.core.content.C0453b;
import androidx.core.graphics.drawable.C0474a;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p006b.p007a.p010l.p011a.C0857a;
import p006b.p007a.p012m.C0872a;
import p006b.p020d.C0913d;
import p006b.p020d.C0914e;
import p006b.p020d.C0921g;
import p006b.p020d.C0922h;
import p006b.p059r.p060a.p061a.C1326c;
import p006b.p059r.p060a.p061a.C1336i;

/* renamed from: androidx.appcompat.widget.x */
/* loaded from: classes.dex */
public final class C0275x {

    /* renamed from: b */
    private static C0275x f1323b;

    /* renamed from: d */
    private WeakHashMap<Context, C0922h<ColorStateList>> f1325d;

    /* renamed from: e */
    private C0921g<String, AbstractC0279d> f1326e;

    /* renamed from: f */
    private C0922h<String> f1327f;

    /* renamed from: g */
    private final WeakHashMap<Context, C0913d<WeakReference<Drawable.ConstantState>>> f1328g = new WeakHashMap<>(0);

    /* renamed from: h */
    private TypedValue f1329h;

    /* renamed from: i */
    private boolean f1330i;

    /* renamed from: j */
    private AbstractC0280e f1331j;

    /* renamed from: a */
    private static final PorterDuff.Mode f1322a = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    private static final C0278c f1324c = new C0278c(6);

    /* renamed from: androidx.appcompat.widget.x$a */
    /* loaded from: classes.dex */
    public static class C0276a implements AbstractC0279d {
        C0276a() {
        }

        @Override // androidx.appcompat.widget.C0275x.AbstractC0279d
        /* renamed from: a */
        public Drawable mo1897a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C0857a.m4864m(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e);
                return null;
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.x$b */
    /* loaded from: classes.dex */
    public static class C0277b implements AbstractC0279d {
        C0277b() {
        }

        @Override // androidx.appcompat.widget.C0275x.AbstractC0279d
        /* renamed from: a */
        public Drawable mo1897a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C1326c.m7088a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
                return null;
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.x$c */
    /* loaded from: classes.dex */
    public static class C0278c extends C0914e<Integer, PorterDuffColorFilter> {
        public C0278c(int i) {
            super(i);
        }

        /* renamed from: h */
        private static int m1493h(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }

        /* renamed from: i */
        PorterDuffColorFilter mo1898i(int i, PorterDuff.Mode mode) {
            return mo5305c(Integer.valueOf(m1493h(i, mode)));
        }

        /* renamed from: j */
        PorterDuffColorFilter mo1899j(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return mo5306d(Integer.valueOf(m1493h(i, mode)), porterDuffColorFilter);
        }
    }

    /* renamed from: androidx.appcompat.widget.x$d */
    /* loaded from: classes.dex */
    public interface AbstractC0279d {
        /* renamed from: a */
        Drawable mo1897a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* renamed from: androidx.appcompat.widget.x$e */
    /* loaded from: classes.dex */
    public interface AbstractC0280e {
        /* renamed from: a */
        boolean mo1695a(Context context, int i, Drawable drawable);

        /* renamed from: b */
        PorterDuff.Mode mo1696b(int i);

        /* renamed from: c */
        Drawable mo1697c(C0275x c0275x, Context context, int i);

        /* renamed from: d */
        ColorStateList mo1698d(Context context, int i);

        /* renamed from: e */
        boolean mo1699e(Context context, int i, Drawable drawable);
    }

    /* renamed from: androidx.appcompat.widget.x$f */
    /* loaded from: classes.dex */
    public static class C0281f implements AbstractC0279d {
        C0281f() {
        }

        @Override // androidx.appcompat.widget.C0275x.AbstractC0279d
        /* renamed from: a */
        public Drawable mo1897a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C1336i.m7121c(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
                return null;
            }
        }
    }

    /* renamed from: a */
    private void m1467a(String str, AbstractC0279d abstractC0279d) {
        if (this.f1326e == null) {
            this.f1326e = new C0921g<>();
        }
        this.f1326e.put(str, abstractC0279d);
    }

    /* renamed from: b */
    private synchronized boolean m1468b(Context context, long j, Drawable drawable) {
        boolean z;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            C0913d<WeakReference<Drawable.ConstantState>> c0913d = this.f1328g.get(context);
            if (c0913d == null) {
                c0913d = new C0913d<>();
                this.f1328g.put(context, c0913d);
            }
            c0913d.mo5297i(j, new WeakReference<>(constantState));
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    /* renamed from: c */
    private void m1469c(Context context, int i, ColorStateList colorStateList) {
        if (this.f1325d == null) {
            this.f1325d = new WeakHashMap<>();
        }
        C0922h<ColorStateList> c0922h = this.f1325d.get(context);
        if (c0922h == null) {
            c0922h = new C0922h<>();
            this.f1325d.put(context, c0922h);
        }
        c0922h.mo5398a(i, colorStateList);
    }

    /* renamed from: d */
    private void m1470d(Context context) {
        if (this.f1330i) {
            return;
        }
        this.f1330i = true;
        Drawable mo1889j = mo1889j(context, C0872a.f4741a);
        if (mo1889j != null && m1479q(mo1889j)) {
            return;
        }
        this.f1330i = false;
        throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
    }

    /* renamed from: e */
    private static long m1471e(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    /* renamed from: f */
    private Drawable m1472f(Context context, int i) {
        if (this.f1329h == null) {
            this.f1329h = new TypedValue();
        }
        TypedValue typedValue = this.f1329h;
        context.getResources().getValue(i, typedValue, true);
        long m1471e = m1471e(typedValue);
        Drawable m1475i = m1475i(context, m1471e);
        if (m1475i != null) {
            return m1475i;
        }
        AbstractC0280e abstractC0280e = this.f1331j;
        Drawable mo1697c = abstractC0280e == null ? null : abstractC0280e.mo1697c(this, context, i);
        if (mo1697c != null) {
            mo1697c.setChangingConfigurations(typedValue.changingConfigurations);
            m1468b(context, m1471e, mo1697c);
        }
        return mo1697c;
    }

    /* renamed from: g */
    private static PorterDuffColorFilter m1473g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m1476l(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* renamed from: h */
    public static synchronized C0275x m1474h() {
        C0275x c0275x;
        synchronized (C0275x.class) {
            if (f1323b == null) {
                C0275x c0275x2 = new C0275x();
                f1323b = c0275x2;
                m1478p(c0275x2);
            }
            c0275x = f1323b;
        }
        return c0275x;
    }

    /* renamed from: i */
    private synchronized Drawable m1475i(Context context, long j) {
        C0913d<WeakReference<Drawable.ConstantState>> c0913d = this.f1328g.get(context);
        if (c0913d == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> mo5293e = c0913d.mo5293e(j);
        if (mo5293e != null) {
            Drawable.ConstantState constantState = mo5293e.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c0913d.mo5298j(j);
        }
        return null;
    }

    /* renamed from: l */
    public static synchronized PorterDuffColorFilter m1476l(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter mo1898i;
        synchronized (C0275x.class) {
            C0278c c0278c = f1324c;
            mo1898i = c0278c.mo1898i(i, mode);
            if (mo1898i == null) {
                mo1898i = new PorterDuffColorFilter(i, mode);
                c0278c.mo1899j(i, mode, mo1898i);
            }
        }
        return mo1898i;
    }

    /* renamed from: n */
    private ColorStateList m1477n(Context context, int i) {
        C0922h<ColorStateList> c0922h;
        WeakHashMap<Context, C0922h<ColorStateList>> weakHashMap = this.f1325d;
        if (weakHashMap == null || (c0922h = weakHashMap.get(context)) == null) {
            return null;
        }
        return c0922h.mo5402e(i);
    }

    /* renamed from: p */
    private static void m1478p(C0275x c0275x) {
        if (Build.VERSION.SDK_INT < 24) {
            c0275x.m1467a("vector", new C0281f());
            c0275x.m1467a("animated-vector", new C0277b());
            c0275x.m1467a("animated-selector", new C0276a());
        }
    }

    /* renamed from: q */
    private static boolean m1479q(Drawable drawable) {
        return (drawable instanceof C1336i) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    /* renamed from: r */
    private Drawable m1480r(Context context, int i) {
        int next;
        C0921g<String, AbstractC0279d> c0921g = this.f1326e;
        if (c0921g == null || c0921g.isEmpty()) {
            return null;
        }
        C0922h<String> c0922h = this.f1327f;
        if (c0922h != null) {
            String mo5402e = c0922h.mo5402e(i);
            if ("appcompat_skip_skip".equals(mo5402e) || (mo5402e != null && this.f1326e.get(mo5402e) == null)) {
                return null;
            }
        } else {
            this.f1327f = new C0922h<>();
        }
        if (this.f1329h == null) {
            this.f1329h = new TypedValue();
        }
        TypedValue typedValue = this.f1329h;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long m1471e = m1471e(typedValue);
        Drawable m1475i = m1475i(context, m1471e);
        if (m1475i != null) {
            return m1475i;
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
                this.f1327f.mo5398a(i, name);
                AbstractC0279d abstractC0279d = this.f1326e.get(name);
                if (abstractC0279d != null) {
                    m1475i = abstractC0279d.mo1897a(context, xml, asAttributeSet, context.getTheme());
                }
                if (m1475i != null) {
                    m1475i.setChangingConfigurations(typedValue.changingConfigurations);
                    m1468b(context, m1471e, m1475i);
                }
            } catch (Exception e) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e);
            }
        }
        if (m1475i == null) {
            this.f1327f.mo5398a(i, "appcompat_skip_skip");
        }
        return m1475i;
    }

    /* renamed from: v */
    private Drawable m1481v(Context context, int i, boolean z, Drawable drawable) {
        ColorStateList mo1891m = mo1891m(context, i);
        if (mo1891m == null) {
            AbstractC0280e abstractC0280e = this.f1331j;
            if ((abstractC0280e != null && abstractC0280e.mo1699e(context, i, drawable)) || mo1896x(context, i, drawable) || !z) {
                return drawable;
            }
            return null;
        }
        if (C0257r.m1400a(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable m2578r = C0474a.m2578r(drawable);
        C0474a.m2575o(m2578r, mo1891m);
        PorterDuff.Mode mo1892o = mo1892o(i);
        if (mo1892o == null) {
            return m2578r;
        }
        C0474a.m2576p(m2578r, mo1892o);
        return m2578r;
    }

    /* renamed from: w */
    public static void m1482w(Drawable drawable, C0226e0 c0226e0, int[] iArr) {
        if (C0257r.m1400a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z = c0226e0.f1136d;
        if (z || c0226e0.f1135c) {
            drawable.setColorFilter(m1473g(z ? c0226e0.f1133a : null, c0226e0.f1135c ? c0226e0.f1134b : f1322a, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT > 23) {
            return;
        }
        drawable.invalidateSelf();
    }

    /* renamed from: j */
    public synchronized Drawable mo1889j(Context context, int i) {
        return mo1890k(context, i, false);
    }

    /* renamed from: k */
    public synchronized Drawable mo1890k(Context context, int i, boolean z) {
        Drawable m1480r;
        m1470d(context);
        m1480r = m1480r(context, i);
        if (m1480r == null) {
            m1480r = m1472f(context, i);
        }
        if (m1480r == null) {
            m1480r = C0453b.m2468d(context, i);
        }
        if (m1480r != null) {
            m1480r = m1481v(context, i, z, m1480r);
        }
        if (m1480r != null) {
            C0257r.m1401b(m1480r);
        }
        return m1480r;
    }

    /* renamed from: m */
    public synchronized ColorStateList mo1891m(Context context, int i) {
        ColorStateList m1477n;
        m1477n = m1477n(context, i);
        if (m1477n == null) {
            AbstractC0280e abstractC0280e = this.f1331j;
            m1477n = abstractC0280e == null ? null : abstractC0280e.mo1698d(context, i);
            if (m1477n != null) {
                m1469c(context, i, m1477n);
            }
        }
        return m1477n;
    }

    /* renamed from: o */
    PorterDuff.Mode mo1892o(int i) {
        AbstractC0280e abstractC0280e = this.f1331j;
        if (abstractC0280e == null) {
            return null;
        }
        return abstractC0280e.mo1696b(i);
    }

    /* renamed from: s */
    public synchronized void mo1893s(Context context) {
        C0913d<WeakReference<Drawable.ConstantState>> c0913d = this.f1328g.get(context);
        if (c0913d != null) {
            c0913d.mo5290b();
        }
    }

    /* renamed from: t */
    public synchronized Drawable mo1894t(Context context, C0245l0 c0245l0, int i) {
        Drawable m1480r = m1480r(context, i);
        if (m1480r == null) {
            m1480r = c0245l0.mo1787c(i);
        }
        if (m1480r != null) {
            return m1481v(context, i, false, m1480r);
        }
        return null;
    }

    /* renamed from: u */
    public synchronized void mo1895u(AbstractC0280e abstractC0280e) {
        this.f1331j = abstractC0280e;
    }

    /* renamed from: x */
    public boolean mo1896x(Context context, int i, Drawable drawable) {
        AbstractC0280e abstractC0280e = this.f1331j;
        return abstractC0280e != null && abstractC0280e.mo1695a(context, i, drawable);
    }
}

package a.b.i;

import a.b.i.j;
import a.e.i;
import a.u.a.a.g;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import com.junge.algorithmAide.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class n0 {
    public static n0 i;

    /* renamed from: a  reason: collision with root package name */
    public WeakHashMap<Context, i<ColorStateList>> f411a;

    /* renamed from: b  reason: collision with root package name */
    public a.e.a<String, d> f412b;

    /* renamed from: c  reason: collision with root package name */
    public i<String> f413c;

    /* renamed from: d  reason: collision with root package name */
    public final WeakHashMap<Context, a.e.e<WeakReference<Drawable.ConstantState>>> f414d = new WeakHashMap<>(0);

    /* renamed from: e  reason: collision with root package name */
    public TypedValue f415e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f416f;

    /* renamed from: g  reason: collision with root package name */
    public e f417g;
    public static final PorterDuff.Mode h = PorterDuff.Mode.SRC_IN;
    public static final c j = new c(6);

    /* loaded from: classes.dex */
    public static class a implements d {
        @Override // a.b.i.n0.d
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return a.b.e.a.a.g(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e2) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e2);
                return null;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b implements d {
        @Override // a.b.i.n0.d
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                Resources resources = context.getResources();
                a.u.a.a.b bVar = new a.u.a.a.b(context, null, null);
                bVar.inflate(resources, xmlPullParser, attributeSet, theme);
                return bVar;
            } catch (Exception e2) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e2);
                return null;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c extends a.e.f<Integer, PorterDuffColorFilter> {
        public c(int i) {
            super(i);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* loaded from: classes.dex */
    public interface e {
    }

    /* loaded from: classes.dex */
    public static class f implements d {
        @Override // a.b.i.n0.d
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return g.a(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e2) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e2);
                return null;
            }
        }
    }

    public static synchronized n0 d() {
        n0 n0Var;
        synchronized (n0.class) {
            if (i == null) {
                n0 n0Var2 = new n0();
                i = n0Var2;
                if (Build.VERSION.SDK_INT < 24) {
                    n0Var2.a("vector", new f());
                    n0Var2.a("animated-vector", new b());
                    n0Var2.a("animated-selector", new a());
                }
            }
            n0Var = i;
        }
        return n0Var;
    }

    public static synchronized PorterDuffColorFilter h(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter a2;
        synchronized (n0.class) {
            c cVar = j;
            cVar.getClass();
            int i3 = (i2 + 31) * 31;
            a2 = cVar.a(Integer.valueOf(mode.hashCode() + i3));
            if (a2 == null) {
                a2 = new PorterDuffColorFilter(i2, mode);
                cVar.getClass();
                cVar.b(Integer.valueOf(mode.hashCode() + i3), a2);
            }
        }
        return a2;
    }

    public final void a(String str, d dVar) {
        if (this.f412b == null) {
            this.f412b = new a.e.a<>();
        }
        this.f412b.put(str, dVar);
    }

    public final synchronized boolean b(Context context, long j2, Drawable drawable) {
        boolean z;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            a.e.e<WeakReference<Drawable.ConstantState>> eVar = this.f414d.get(context);
            if (eVar == null) {
                eVar = new a.e.e<>();
                this.f414d.put(context, eVar);
            }
            eVar.g(j2, new WeakReference<>(constantState));
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public final Drawable c(Context context, int i2) {
        if (this.f415e == null) {
            this.f415e = new TypedValue();
        }
        TypedValue typedValue = this.f415e;
        context.getResources().getValue(i2, typedValue, true);
        long j2 = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable e2 = e(context, j2);
        if (e2 != null) {
            return e2;
        }
        e eVar = this.f417g;
        LayerDrawable layerDrawable = null;
        if (eVar != null) {
            j.a aVar = (j.a) eVar;
            if (i2 == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{f(context, R.drawable.abc_cab_background_internal_bg), f(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j2, layerDrawable);
        }
        return layerDrawable;
    }

    public final synchronized Drawable e(Context context, long j2) {
        a.e.e<WeakReference<Drawable.ConstantState>> eVar = this.f414d.get(context);
        if (eVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> f2 = eVar.f(j2, null);
        if (f2 != null) {
            Drawable.ConstantState constantState = f2.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            int b2 = a.e.d.b(eVar.f571c, eVar.f573e, j2);
            if (b2 >= 0) {
                Object[] objArr = eVar.f572d;
                Object obj = objArr[b2];
                Object obj2 = a.e.e.f569f;
                if (obj != obj2) {
                    objArr[b2] = obj2;
                    eVar.f570b = true;
                }
            }
        }
        return null;
    }

    public synchronized Drawable f(Context context, int i2) {
        return g(context, i2, false);
    }

    public synchronized Drawable g(Context context, int i2, boolean z) {
        Drawable j2;
        if (!this.f416f) {
            boolean z2 = true;
            this.f416f = true;
            Drawable f2 = f(context, R.drawable.abc_vector_test);
            if (f2 != null) {
                if (!(f2 instanceof g) && !"android.graphics.drawable.VectorDrawable".equals(f2.getClass().getName())) {
                    z2 = false;
                }
            }
            this.f416f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
        j2 = j(context, i2);
        if (j2 == null) {
            j2 = c(context, i2);
        }
        if (j2 == null) {
            j2 = a.h.c.a.b(context, i2);
        }
        if (j2 != null) {
            j2 = k(context, i2, z, j2);
        }
        if (j2 != null) {
            e0.b(j2);
        }
        return j2;
    }

    public synchronized ColorStateList i(Context context, int i2) {
        ColorStateList e2;
        i<ColorStateList> iVar;
        WeakHashMap<Context, i<ColorStateList>> weakHashMap = this.f411a;
        ColorStateList colorStateList = null;
        e2 = (weakHashMap == null || (iVar = weakHashMap.get(context)) == null) ? null : iVar.e(i2, null);
        if (e2 == null) {
            e eVar = this.f417g;
            if (eVar != null) {
                colorStateList = ((j.a) eVar).c(context, i2);
            }
            if (colorStateList != null) {
                if (this.f411a == null) {
                    this.f411a = new WeakHashMap<>();
                }
                i<ColorStateList> iVar2 = this.f411a.get(context);
                if (iVar2 == null) {
                    iVar2 = new i<>(10);
                    this.f411a.put(context, iVar2);
                }
                iVar2.a(i2, colorStateList);
            }
            e2 = colorStateList;
        }
        return e2;
    }

    public final Drawable j(Context context, int i2) {
        int next;
        a.e.a<String, d> aVar = this.f412b;
        if (aVar == null || aVar.isEmpty()) {
            return null;
        }
        i<String> iVar = this.f413c;
        if (iVar != null) {
            String e2 = iVar.e(i2, null);
            if ("appcompat_skip_skip".equals(e2) || (e2 != null && this.f412b.getOrDefault(e2, null) == null)) {
                return null;
            }
        } else {
            this.f413c = new i<>(10);
        }
        if (this.f415e == null) {
            this.f415e = new TypedValue();
        }
        TypedValue typedValue = this.f415e;
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        long j2 = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable e3 = e(context, j2);
        if (e3 != null) {
            return e3;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i2);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                while (true) {
                    next = xml.next();
                    if (next == 2 || next == 1) {
                        break;
                    }
                }
                if (next == 2) {
                    String name = xml.getName();
                    this.f413c.a(i2, name);
                    d dVar = this.f412b.get(name);
                    if (dVar != null) {
                        e3 = dVar.a(context, xml, asAttributeSet, context.getTheme());
                    }
                    if (e3 != null) {
                        e3.setChangingConfigurations(typedValue.changingConfigurations);
                        b(context, j2, e3);
                    }
                } else {
                    throw new XmlPullParserException("No start tag found");
                }
            } catch (Exception e4) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e4);
            }
        }
        if (e3 == null) {
            this.f413c.a(i2, "appcompat_skip_skip");
        }
        return e3;
    }

    public final Drawable k(Context context, int i2, boolean z, Drawable drawable) {
        ColorStateList i3 = i(context, i2);
        PorterDuff.Mode mode = null;
        if (i3 != null) {
            if (e0.a(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable f0 = a.h.b.g.f0(drawable);
            a.h.b.g.Z(f0, i3);
            e eVar = this.f417g;
            if (eVar != null) {
                j.a aVar = (j.a) eVar;
                if (i2 == R.drawable.abc_switch_thumb_material) {
                    mode = PorterDuff.Mode.MULTIPLY;
                }
            }
            if (mode == null) {
                return f0;
            }
            a.h.b.g.a0(f0, mode);
            return f0;
        }
        e eVar2 = this.f417g;
        if (eVar2 != null) {
            j.a aVar2 = (j.a) eVar2;
            aVar2.getClass();
            boolean z2 = true;
            if (i2 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908288);
                int b2 = s0.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = j.f380b;
                aVar2.d(findDrawableByLayerId, b2, mode2);
                aVar2.d(layerDrawable.findDrawableByLayerId(16908303), s0.b(context, R.attr.colorControlNormal), mode2);
                aVar2.d(layerDrawable.findDrawableByLayerId(16908301), s0.b(context, R.attr.colorControlActivated), mode2);
            } else if (i2 == R.drawable.abc_ratingbar_material || i2 == R.drawable.abc_ratingbar_indicator_material || i2 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(16908288);
                int a2 = s0.a(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = j.f380b;
                aVar2.d(findDrawableByLayerId2, a2, mode3);
                aVar2.d(layerDrawable2.findDrawableByLayerId(16908303), s0.b(context, R.attr.colorControlActivated), mode3);
                aVar2.d(layerDrawable2.findDrawableByLayerId(16908301), s0.b(context, R.attr.colorControlActivated), mode3);
            } else {
                z2 = false;
            }
            if (z2) {
                return drawable;
            }
        }
        if (l(context, i2, drawable) || !z) {
            return drawable;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean l(android.content.Context r8, int r9, android.graphics.drawable.Drawable r10) {
        /*
            r7 = this;
            a.b.i.n0$e r0 = r7.f417g
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0072
            a.b.i.j$a r0 = (a.b.i.j.a) r0
            r0.getClass()
            android.graphics.PorterDuff$Mode r3 = a.b.i.j.f380b
            int[] r4 = r0.f383a
            boolean r4 = r0.a(r4, r9)
            r5 = 16842801(0x1010031, float:2.3693695E-38)
            r6 = -1
            if (r4 == 0) goto L_0x001d
            r5 = 2130968748(0x7f0400ac, float:1.7546158E38)
            goto L_0x0049
        L_0x001d:
            int[] r4 = r0.f385c
            boolean r4 = r0.a(r4, r9)
            if (r4 == 0) goto L_0x0029
            r5 = 2130968746(0x7f0400aa, float:1.7546154E38)
            goto L_0x0049
        L_0x0029:
            int[] r4 = r0.f386d
            boolean r0 = r0.a(r4, r9)
            if (r0 == 0) goto L_0x0034
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.MULTIPLY
            goto L_0x0049
        L_0x0034:
            r0 = 2131230770(0x7f080032, float:1.8077602E38)
            if (r9 != r0) goto L_0x0044
            r9 = 16842800(0x1010030, float:2.3693693E-38)
            r0 = 1109603123(0x42233333, float:40.8)
            int r0 = java.lang.Math.round(r0)
            goto L_0x004b
        L_0x0044:
            r0 = 2131230746(0x7f08001a, float:1.8077553E38)
            if (r9 != r0) goto L_0x004d
        L_0x0049:
            r9 = r5
            r0 = -1
        L_0x004b:
            r4 = 1
            goto L_0x0050
        L_0x004d:
            r9 = 0
            r0 = -1
            r4 = 0
        L_0x0050:
            if (r4 == 0) goto L_0x006e
            boolean r4 = a.b.i.e0.a(r10)
            if (r4 == 0) goto L_0x005c
            android.graphics.drawable.Drawable r10 = r10.mutate()
        L_0x005c:
            int r8 = a.b.i.s0.b(r8, r9)
            android.graphics.PorterDuffColorFilter r8 = a.b.i.j.c(r8, r3)
            r10.setColorFilter(r8)
            if (r0 == r6) goto L_0x006c
            r10.setAlpha(r0)
        L_0x006c:
            r8 = 1
            goto L_0x006f
        L_0x006e:
            r8 = 0
        L_0x006f:
            if (r8 == 0) goto L_0x0072
            goto L_0x0073
        L_0x0072:
            r1 = 0
        L_0x0073:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: a.b.i.n0.l(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
    }
}

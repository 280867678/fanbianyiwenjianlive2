package tencent.p488p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import com.qq.ssw6.R;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import tencent.p179f0.ContextCompat;
import tencent.p490p1.VectorDrawableCompat;
import tencent.p643u.C5538f;
import tencent.p643u.LongSparseArray;
import tencent.p643u.SimpleArrayMap;
import tencent.p643u.SparseArrayCompat;

/* renamed from: tencent.p.a0 */
/* loaded from: classes.dex */
public final class ResourceManagerInternal {

    /* renamed from: i */
    public static ResourceManagerInternal f16633i;

    /* renamed from: a */
    public WeakHashMap<Context, SparseArrayCompat<ColorStateList>> f16635a;

    /* renamed from: b */
    public SimpleArrayMap<String, AbstractC4226b> f16636b;

    /* renamed from: c */
    public SparseArrayCompat<String> f16637c;

    /* renamed from: d */
    public final WeakHashMap<Context, LongSparseArray<WeakReference<Drawable.ConstantState>>> f16638d = new WeakHashMap<>(0);

    /* renamed from: e */
    public TypedValue f16639e;

    /* renamed from: f */
    public boolean f16640f;

    /* renamed from: g */
    public AbstractC4227c f16641g;

    /* renamed from: h */
    public static final PorterDuff.Mode f16632h = PorterDuff.Mode.SRC_IN;

    /* renamed from: j */
    public static final C4225a f16634j = new C4225a(6);

    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: tencent.p.a0$a */
    /* loaded from: classes.dex */
    public static class C4225a extends C5538f<Integer, PorterDuffColorFilter> {
        public C4225a(int i) {
            super(i);
        }
    }

    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: tencent.p.a0$b */
    /* loaded from: classes.dex */
    public interface AbstractC4226b {
        /* renamed from: a */
        Drawable m5233a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* compiled from: ResourceManagerInternal.java */
    /* renamed from: tencent.p.a0$c */
    /* loaded from: classes.dex */
    public interface AbstractC4227c {
    }

    /* renamed from: c */
    public static synchronized ResourceManagerInternal m5242c() {
        ResourceManagerInternal a0Var;
        synchronized (ResourceManagerInternal.class) {
            if (f16633i == null) {
                f16633i = new ResourceManagerInternal();
            }
            a0Var = f16633i;
        }
        return a0Var;
    }

    /* renamed from: g */
    public static synchronized PorterDuffColorFilter m5238g(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter b;
        synchronized (ResourceManagerInternal.class) {
            C4225a aVar = f16634j;
            Objects.requireNonNull(aVar);
            int i2 = (i + 31) * 31;
            b = aVar.m3253b(Integer.valueOf(mode.hashCode() + i2));
            if (b == null) {
                b = new PorterDuffColorFilter(i, mode);
                Objects.requireNonNull(aVar);
                aVar.m3252c(Integer.valueOf(mode.hashCode() + i2), b);
            }
        }
        return b;
    }

    /* renamed from: a */
    public final synchronized boolean m5244a(Context context, long j, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        LongSparseArray<WeakReference<Drawable.ConstantState>> eVar = this.f16638d.get(context);
        if (eVar == null) {
            eVar = new LongSparseArray<>();
            this.f16638d.put(context, eVar);
        }
        eVar.m3258i(j, new WeakReference<>(constantState));
        return true;
    }

    /* renamed from: b */
    public final Drawable m5243b(Context context, int i) {
        if (this.f16639e == null) {
            this.f16639e = new TypedValue();
        }
        TypedValue typedValue = this.f16639e;
        context.getResources().getValue(i, typedValue, true);
        long j = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable d = m5241d(context, j);
        if (d != null) {
            return d;
        }
        AbstractC4227c cVar = this.f16641g;
        LayerDrawable layerDrawable = null;
        if (cVar != null) {
            AppCompatDrawableManager.C4238a aVar = (AppCompatDrawableManager.C4238a) cVar;
            if (i == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{m5240e(context, R.drawable.abc_cab_background_internal_bg), m5240e(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else if (i == R.drawable.abc_ratingbar_material) {
                layerDrawable = aVar.m5185c(this, context, R.dimen.abc_star_big);
            } else if (i == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawable = aVar.m5185c(this, context, R.dimen.abc_star_medium);
            } else if (i == R.drawable.abc_ratingbar_small_material) {
                layerDrawable = aVar.m5185c(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            m5244a(context, j, layerDrawable);
        }
        return layerDrawable;
    }

    /* renamed from: d */
    public final synchronized Drawable m5241d(Context context, long j) {
        LongSparseArray<WeakReference<Drawable.ConstantState>> eVar = this.f16638d.get(context);
        if (eVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> f = eVar.m3261f(j, null);
        if (f != null) {
            Drawable.ConstantState constantState = f.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            eVar.m3257j(j);
        }
        return null;
    }

    /* renamed from: e */
    public synchronized Drawable m5240e(Context context, int i) {
        return m5239f(context, i, false);
    }

    /* renamed from: f */
    public synchronized Drawable m5239f(Context context, int i, boolean z) {
        Drawable i2;
        if (!this.f16640f) {
            boolean z2 = true;
            this.f16640f = true;
            Drawable e = m5240e(context, R.drawable.abc_vector_test);
            if (e != null) {
                if (!(e instanceof VectorDrawableCompat) && !"android.graphics.drawable.VectorDrawable".equals(e.getClass().getName())) {
                    z2 = false;
                }
            }
            this.f16640f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
        i2 = m5236i(context, i);
        if (i2 == null) {
            i2 = m5243b(context, i);
        }
        if (i2 == null) {
            Object obj = ContextCompat.f8603a;
            i2 = context.getDrawable(i);
        }
        if (i2 != null) {
            i2 = m5235j(context, i, z, i2);
        }
        if (i2 != null) {
            int[] iArr = DrawableUtils.f16796a;
        }
        return i2;
    }

    /* renamed from: h */
    public synchronized ColorStateList m5237h(Context context, int i) {
        ColorStateList d;
        SparseArrayCompat<ColorStateList> iVar;
        WeakHashMap<Context, SparseArrayCompat<ColorStateList>> weakHashMap = this.f16635a;
        ColorStateList colorStateList = null;
        d = (weakHashMap == null || (iVar = weakHashMap.get(context)) == null) ? null : iVar.m3222d(i, null);
        if (d == null) {
            AbstractC4227c cVar = this.f16641g;
            if (cVar != null) {
                colorStateList = ((AppCompatDrawableManager.C4238a) cVar).m5184d(context, i);
            }
            if (colorStateList != null) {
                if (this.f16635a == null) {
                    this.f16635a = new WeakHashMap<>();
                }
                SparseArrayCompat<ColorStateList> iVar2 = this.f16635a.get(context);
                if (iVar2 == null) {
                    iVar2 = new SparseArrayCompat<>();
                    this.f16635a.put(context, iVar2);
                }
                iVar2.m3225a(i, colorStateList);
            }
            d = colorStateList;
        }
        return d;
    }

    /* renamed from: i */
    public final Drawable m5236i(Context context, int i) {
        int next;
        SimpleArrayMap<String, AbstractC4226b> hVar = this.f16636b;
        if (hVar == null || hVar.isEmpty()) {
            return null;
        }
        SparseArrayCompat<String> iVar = this.f16637c;
        if (iVar != null) {
            String d = iVar.m3222d(i, null);
            if ("appcompat_skip_skip".equals(d) || (d != null && this.f16636b.getOrDefault(d, null) == null)) {
                return null;
            }
        } else {
            this.f16637c = new SparseArrayCompat<>();
        }
        if (this.f16639e == null) {
            this.f16639e = new TypedValue();
        }
        TypedValue typedValue = this.f16639e;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long j = (typedValue.assetCookie << 32) | typedValue.data;
        Drawable d2 = m5241d(context, j);
        if (d2 != null) {
            return d2;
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
                    this.f16637c.m3225a(i, name);
                    AbstractC4226b bVar = this.f16636b.get(name);
                    if (bVar != null) {
                        d2 = bVar.m5233a(context, xml, asAttributeSet, context.getTheme());
                    }
                    if (d2 != null) {
                        d2.setChangingConfigurations(typedValue.changingConfigurations);
                        m5244a(context, j, d2);
                    }
                } else {
                    throw new XmlPullParserException("No start tag found");
                }
            } catch (Exception e) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e);
            }
        }
        if (d2 == null) {
            this.f16637c.m3225a(i, "appcompat_skip_skip");
        }
        return d2;
    }

    /* renamed from: j */
    public final Drawable m5235j(Context context, int i, boolean z, Drawable drawable) {
        ColorStateList h = m5237h(context, i);
        PorterDuff.Mode mode = null;
        if (h != null) {
            if (DrawableUtils.m5083a(drawable)) {
                drawable = drawable.mutate();
            }
            drawable.setTintList(h);
            AbstractC4227c cVar = this.f16641g;
            if (cVar != null) {
                AppCompatDrawableManager.C4238a aVar = (AppCompatDrawableManager.C4238a) cVar;
                if (i == R.drawable.abc_switch_thumb_material) {
                    mode = PorterDuff.Mode.MULTIPLY;
                }
            }
            if (mode == null) {
                return drawable;
            }
            drawable.setTintMode(mode);
            return drawable;
        }
        AbstractC4227c cVar2 = this.f16641g;
        if (cVar2 != null) {
            AppCompatDrawableManager.C4238a aVar2 = (AppCompatDrawableManager.C4238a) cVar2;
            Objects.requireNonNull(aVar2);
            boolean z2 = true;
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908288);
                int c = ThemeUtils.m5195c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = AppCompatDrawableManager.f16709b;
                aVar2.m5183e(findDrawableByLayerId, c, mode2);
                aVar2.m5183e(layerDrawable.findDrawableByLayerId(16908303), ThemeUtils.m5195c(context, R.attr.colorControlNormal), mode2);
                aVar2.m5183e(layerDrawable.findDrawableByLayerId(16908301), ThemeUtils.m5195c(context, R.attr.colorControlActivated), mode2);
            } else if (i == R.drawable.abc_ratingbar_material || i == R.drawable.abc_ratingbar_indicator_material || i == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(16908288);
                int b = ThemeUtils.m5196b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = AppCompatDrawableManager.f16709b;
                aVar2.m5183e(findDrawableByLayerId2, b, mode3);
                aVar2.m5183e(layerDrawable2.findDrawableByLayerId(16908303), ThemeUtils.m5195c(context, R.attr.colorControlActivated), mode3);
                aVar2.m5183e(layerDrawable2.findDrawableByLayerId(16908301), ThemeUtils.m5195c(context, R.attr.colorControlActivated), mode3);
            } else {
                z2 = false;
            }
            if (z2) {
                return drawable;
            }
        }
        if (m5234k(context, i, drawable) || !z) {
            return drawable;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m5234k(android.content.Context r8, int r9, android.graphics.drawable.Drawable r10) {
        /*
            r7 = this;
            tencent.p.a0$c r0 = r7.f16641g
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L72
            tencent.p.g$a r0 = (tencent.p488p.AppCompatDrawableManager.C4238a) r0
            java.util.Objects.requireNonNull(r0)
            android.graphics.PorterDuff$Mode r3 = tencent.p488p.AppCompatDrawableManager.f16709b
            int[] r4 = r0.f16712a
            boolean r4 = r0.m5187a(r4, r9)
            r5 = 16842801(0x1010031, float:2.3693695E-38)
            r6 = -1
            if (r4 == 0) goto L1d
            r5 = 2130968809(0x7f0400e9, float:1.7546282E38)
            goto L49
        L1d:
            int[] r4 = r0.f16714c
            boolean r4 = r0.m5187a(r4, r9)
            if (r4 == 0) goto L29
            r5 = 2130968807(0x7f0400e7, float:1.7546278E38)
            goto L49
        L29:
            int[] r4 = r0.f16715d
            boolean r0 = r0.m5187a(r4, r9)
            if (r0 == 0) goto L34
            android.graphics.PorterDuff$Mode r3 = android.graphics.PorterDuff.Mode.MULTIPLY
            goto L49
        L34:
            r0 = 2131230763(0x7f08002b, float:1.8077588E38)
            if (r9 != r0) goto L44
            r9 = 16842800(0x1010030, float:2.3693693E-38)
            r0 = 1109603123(0x42233333, float:40.8)
            int r0 = java.lang.Math.round(r0)
            goto L4b
        L44:
            r0 = 2131230745(0x7f080019, float:1.8077551E38)
            if (r9 != r0) goto L4d
        L49:
            r9 = r5
            r0 = r6
        L4b:
            r4 = r1
            goto L50
        L4d:
            r9 = r2
            r4 = r9
            r0 = r6
        L50:
            if (r4 == 0) goto L6e
            boolean r4 = tencent.p488p.DrawableUtils.m5083a(r10)
            if (r4 == 0) goto L5c
            android.graphics.drawable.Drawable r10 = r10.mutate()
        L5c:
            int r8 = tencent.p488p.ThemeUtils.m5195c(r8, r9)
            android.graphics.PorterDuffColorFilter r8 = tencent.p488p.AppCompatDrawableManager.m5191c(r8, r3)
            r10.setColorFilter(r8)
            if (r0 == r6) goto L6c
            r10.setAlpha(r0)
        L6c:
            r8 = r1
            goto L6f
        L6e:
            r8 = r2
        L6f:
            if (r8 == 0) goto L72
            goto L73
        L72:
            r1 = r2
        L73:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p488p.ResourceManagerInternal.m5234k(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
    }
}

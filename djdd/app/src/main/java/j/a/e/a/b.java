package j.a.e.a;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.l0;
import a.b.a.p;
import a.b.v.l.j;
import a.b.v.l.k;
import a.b.w.a.a;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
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
import android.util.SparseArray;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SkinCompatDrawableManager.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: h  reason: collision with root package name */
    private static final String f12813h = "b";

    /* renamed from: i  reason: collision with root package name */
    private static final boolean f12814i = false;

    /* renamed from: k  reason: collision with root package name */
    private static final String f12816k = "appcompat_skip_skip";
    private static final String l = "android.graphics.drawable.VectorDrawable";
    private static b m;

    /* renamed from: a  reason: collision with root package name */
    private WeakHashMap<Context, SparseArray<ColorStateList>> f12817a;

    /* renamed from: b  reason: collision with root package name */
    private a.b.v.l.a<String, c> f12818b;

    /* renamed from: c  reason: collision with root package name */
    private SparseArray<String> f12819c;

    /* renamed from: d  reason: collision with root package name */
    private final Object f12820d = new Object();

    /* renamed from: e  reason: collision with root package name */
    private final WeakHashMap<Context, j<WeakReference<Drawable.ConstantState>>> f12821e = new WeakHashMap<>(0);

    /* renamed from: f  reason: collision with root package name */
    private TypedValue f12822f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f12823g;

    /* renamed from: j  reason: collision with root package name */
    private static final PorterDuff.Mode f12815j = PorterDuff.Mode.SRC_IN;
    private static final C0347b n = new C0347b(6);
    private static final int[] o = {a.f.abc_textfield_search_default_mtrl_alpha, a.f.abc_textfield_default_mtrl_alpha, a.f.abc_ab_share_pack_mtrl_alpha};
    private static final int[] p = {a.f.abc_ic_commit_search_api_mtrl_alpha, a.f.abc_seekbar_tick_mark_material, a.f.abc_ic_menu_share_mtrl_alpha, a.f.abc_ic_menu_copy_mtrl_am_alpha, a.f.abc_ic_menu_cut_mtrl_alpha, a.f.abc_ic_menu_selectall_mtrl_alpha, a.f.abc_ic_menu_paste_mtrl_am_alpha};
    private static final int[] q = {a.f.abc_textfield_activated_mtrl_alpha, a.f.abc_textfield_search_activated_mtrl_alpha, a.f.abc_cab_background_top_mtrl_alpha, a.f.abc_text_cursor_material, a.f.abc_text_select_handle_left_mtrl_dark, a.f.abc_text_select_handle_middle_mtrl_dark, a.f.abc_text_select_handle_right_mtrl_dark, a.f.abc_text_select_handle_left_mtrl_light, a.f.abc_text_select_handle_middle_mtrl_light, a.f.abc_text_select_handle_right_mtrl_light};
    private static final int[] r = {a.f.abc_popup_background_mtrl_mult, a.f.abc_cab_background_internal_bg, a.f.abc_menu_hardkey_panel_mtrl_mult};
    private static final int[] s = {a.f.abc_tab_indicator_material, a.f.abc_textfield_search_material};
    private static final int[] t = {a.f.abc_btn_check_material, a.f.abc_btn_radio_material};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SkinCompatDrawableManager.java */
    @l0(11)
    @TargetApi(11)
    /* loaded from: classes.dex */
    public static class a implements c {
        a() {
        }

        @Override // j.a.e.a.b.c
        @SuppressLint({"NewApi"})
        public Drawable a(@g0 Context context, @g0 XmlPullParser xmlPullParser, @g0 AttributeSet attributeSet, @h0 Resources.Theme theme) {
            try {
                return a.b.m.a.c.a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e2) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e2);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SkinCompatDrawableManager.java */
    /* renamed from: j.a.e.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0347b extends k<Integer, PorterDuffColorFilter> {
        public C0347b(int i2) {
            super(i2);
        }

        private static int b(int i2, PorterDuff.Mode mode) {
            return ((i2 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter a(int i2, PorterDuff.Mode mode) {
            return b((C0347b) Integer.valueOf(b(i2, mode)));
        }

        PorterDuffColorFilter a(int i2, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return a((C0347b) Integer.valueOf(b(i2, mode)), (Integer) porterDuffColorFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SkinCompatDrawableManager.java */
    /* loaded from: classes.dex */
    public interface c {
        Drawable a(@g0 Context context, @g0 XmlPullParser xmlPullParser, @g0 AttributeSet attributeSet, @h0 Resources.Theme theme);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SkinCompatDrawableManager.java */
    /* loaded from: classes.dex */
    public static class d implements c {
        d() {
        }

        @Override // j.a.e.a.b.c
        @SuppressLint({"NewApi"})
        public Drawable a(@g0 Context context, @g0 XmlPullParser xmlPullParser, @g0 AttributeSet attributeSet, @h0 Resources.Theme theme) {
            try {
                return a.b.m.a.j.createFromXmlInner(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e2) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e2);
                return null;
            }
        }
    }

    b() {
    }

    private static void a(@g0 b bVar) {
        if (Build.VERSION.SDK_INT < 24) {
            bVar.a("vector", new d());
            bVar.a("animated-vector", new a());
        }
    }

    public static b b() {
        if (m == null) {
            m = new b();
            a(m);
        }
        return m;
    }

    private ColorStateList c(@g0 Context context) {
        return c(context, 0);
    }

    private Drawable d(@g0 Context context, @p int i2) {
        if (this.f12822f == null) {
            this.f12822f = new TypedValue();
        }
        TypedValue typedValue = this.f12822f;
        j.a.e.a.d.b(context, i2, typedValue, true);
        long a2 = a(typedValue);
        Drawable a3 = a(context, a2);
        if (a3 != null) {
            return a3;
        }
        if (i2 == a.f.abc_cab_background_top_material) {
            a3 = new LayerDrawable(new Drawable[]{a(context, a.f.abc_cab_background_internal_bg), a(context, a.f.abc_cab_background_top_mtrl_alpha)});
        }
        if (a3 != null) {
            a3.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, a2, a3);
        }
        return a3;
    }

    private ColorStateList e(@g0 Context context, @p int i2) {
        SparseArray<ColorStateList> sparseArray;
        WeakHashMap<Context, SparseArray<ColorStateList>> weakHashMap = this.f12817a;
        if (weakHashMap == null || (sparseArray = weakHashMap.get(context)) == null) {
            return null;
        }
        return sparseArray.get(i2);
    }

    private Drawable f(@g0 Context context, @p int i2) {
        int next;
        a.b.v.l.a<String, c> aVar = this.f12818b;
        if (aVar == null || aVar.isEmpty()) {
            return null;
        }
        SparseArray<String> sparseArray = this.f12819c;
        if (sparseArray != null) {
            String str = sparseArray.get(i2);
            if (f12816k.equals(str) || (str != null && this.f12818b.get(str) == null)) {
                return null;
            }
        } else {
            this.f12819c = new SparseArray<>();
        }
        if (this.f12822f == null) {
            this.f12822f = new TypedValue();
        }
        TypedValue typedValue = this.f12822f;
        j.a.e.a.d.b(context, i2, typedValue, true);
        long a2 = a(typedValue);
        Drawable a3 = a(context, a2);
        if (a3 != null) {
            return a3;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser k2 = j.a.e.a.d.k(context, i2);
                AttributeSet asAttributeSet = Xml.asAttributeSet(k2);
                while (true) {
                    next = k2.next();
                    if (next == 2 || next == 1) {
                        break;
                    }
                }
                if (next == 2) {
                    String name = k2.getName();
                    this.f12819c.append(i2, name);
                    c cVar = this.f12818b.get(name);
                    if (cVar != null) {
                        a3 = cVar.a(context, k2, asAttributeSet, null);
                    }
                    if (a3 != null) {
                        a3.setChangingConfigurations(typedValue.changingConfigurations);
                        a(context, a2, a3);
                    }
                } else {
                    throw new XmlPullParserException("No start tag found");
                }
            } catch (Exception e2) {
                Log.e(f12813h, "Exception while inflating drawable", e2);
            }
        }
        if (a3 == null) {
            this.f12819c.append(i2, f12816k);
        }
        return a3;
    }

    private ColorStateList c(@g0 Context context, @a.b.a.k int i2) {
        int b2 = e.b(context, a.b.colorControlHighlight);
        return new ColorStateList(new int[][]{e.f12832b, e.f12841k, e.f12835e, e.o}, new int[]{e.a(context, a.b.colorButtonNormal), a.b.v.d.b.c(b2, i2), a.b.v.d.b.c(b2, i2), i2});
    }

    private ColorStateList e(@g0 Context context) {
        return c(context, e.b(context, a.b.colorButtonNormal));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f12821e.clear();
        SparseArray<String> sparseArray = this.f12819c;
        if (sparseArray != null) {
            sparseArray.clear();
        }
        WeakHashMap<Context, SparseArray<ColorStateList>> weakHashMap = this.f12817a;
        if (weakHashMap != null) {
            weakHashMap.clear();
        }
        n.b();
    }

    private void b(@g0 String str, @g0 c cVar) {
        a.b.v.l.a<String, c> aVar = this.f12818b;
        if (aVar != null && aVar.get(str) == cVar) {
            this.f12818b.remove(str);
        }
    }

    ColorStateList b(@g0 Context context, @p int i2) {
        ColorStateList e2 = e(context, i2);
        if (e2 == null) {
            if (i2 == a.f.abc_edit_text_material) {
                e2 = j.a.e.a.d.b(context, a.d.abc_tint_edittext);
            } else if (i2 == a.f.abc_switch_track_mtrl_alpha) {
                e2 = j.a.e.a.d.b(context, a.d.abc_tint_switch_track);
            } else if (i2 == a.f.abc_switch_thumb_material) {
                e2 = f(context);
            } else if (i2 == a.f.abc_btn_default_mtrl_shape) {
                e2 = e(context);
            } else if (i2 == a.f.abc_btn_borderless_material) {
                e2 = c(context);
            } else if (i2 == a.f.abc_btn_colored_material) {
                e2 = d(context);
            } else if (i2 == a.f.abc_spinner_mtrl_am_alpha || i2 == a.f.abc_spinner_textfield_background_material) {
                e2 = j.a.e.a.d.b(context, a.d.abc_tint_spinner);
            } else if (a(p, i2)) {
                e2 = e.c(context, a.b.colorControlNormal);
            } else if (a(s, i2)) {
                e2 = j.a.e.a.d.b(context, a.d.abc_tint_default);
            } else if (a(t, i2)) {
                e2 = j.a.e.a.d.b(context, a.d.abc_tint_btn_checkable);
            } else if (i2 == a.f.abc_seekbar_thumb_material) {
                e2 = j.a.e.a.d.b(context, a.d.abc_tint_seek_thumb);
            }
            if (e2 != null) {
                a(context, i2, e2);
            }
        }
        return e2;
    }

    public Drawable a(@g0 Context context, @p int i2) {
        return a(context, i2, false);
    }

    Drawable a(@g0 Context context, @p int i2, boolean z) {
        b(context);
        Drawable f2 = f(context, i2);
        if (f2 == null) {
            f2 = d(context, i2);
        }
        if (f2 == null) {
            f2 = j.a.e.a.d.c(context, i2);
        }
        if (f2 != null) {
            f2 = a(context, i2, z, f2);
        }
        if (f2 != null) {
            j.a.e.a.c.b(f2);
        }
        return f2;
    }

    private ColorStateList d(@g0 Context context) {
        return c(context, e.b(context, a.b.colorAccent));
    }

    public void a(@g0 Context context) {
        synchronized (this.f12820d) {
            j<WeakReference<Drawable.ConstantState>> jVar = this.f12821e.get(context);
            if (jVar != null) {
                jVar.a();
            }
        }
    }

    private static long a(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    private Drawable a(@g0 Context context, @p int i2, boolean z, @g0 Drawable drawable) {
        ColorStateList b2 = b(context, i2);
        if (b2 != null) {
            if (j.a.e.a.c.a(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable i3 = android.support.v4.graphics.drawable.a.i(drawable);
            android.support.v4.graphics.drawable.a.a(i3, b2);
            PorterDuff.Mode a2 = a(i2);
            if (a2 == null) {
                return i3;
            }
            android.support.v4.graphics.drawable.a.a(i3, a2);
            return i3;
        } else if (i2 == a.f.abc_seekbar_track_material) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            a(layerDrawable.findDrawableByLayerId(16908288), e.b(context, a.b.colorControlNormal), f12815j);
            a(layerDrawable.findDrawableByLayerId(16908303), e.b(context, a.b.colorControlNormal), f12815j);
            a(layerDrawable.findDrawableByLayerId(16908301), e.b(context, a.b.colorControlActivated), f12815j);
            return drawable;
        } else if (i2 == a.f.abc_ratingbar_material || i2 == a.f.abc_ratingbar_indicator_material || i2 == a.f.abc_ratingbar_small_material) {
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            a(layerDrawable2.findDrawableByLayerId(16908288), e.a(context, a.b.colorControlNormal), f12815j);
            a(layerDrawable2.findDrawableByLayerId(16908303), e.b(context, a.b.colorControlActivated), f12815j);
            a(layerDrawable2.findDrawableByLayerId(16908301), e.b(context, a.b.colorControlActivated), f12815j);
            return drawable;
        } else if (a(context, i2, drawable) || !z) {
            return drawable;
        } else {
            return null;
        }
    }

    private ColorStateList f(Context context) {
        int[][] iArr = new int[3];
        int[] iArr2 = new int[3];
        ColorStateList c2 = e.c(context, a.b.colorSwitchThumbNormal);
        if (c2 == null || !c2.isStateful()) {
            iArr[0] = e.f12832b;
            iArr2[0] = e.a(context, a.b.colorSwitchThumbNormal);
            iArr[1] = e.l;
            iArr2[1] = e.b(context, a.b.colorControlActivated);
            iArr[2] = e.o;
            iArr2[2] = e.b(context, a.b.colorSwitchThumbNormal);
        } else {
            iArr[0] = e.f12832b;
            iArr2[0] = c2.getColorForState(iArr[0], 0);
            iArr[1] = e.l;
            iArr2[1] = e.b(context, a.b.colorControlActivated);
            iArr[2] = e.o;
            iArr2[2] = c2.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    private void b(@g0 Context context) {
        if (!this.f12823g) {
            this.f12823g = true;
            Drawable a2 = a(context, a.f.abc_vector_test);
            if (a2 == null || !a(a2)) {
                this.f12823g = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
    }

    private Drawable a(@g0 Context context, long j2) {
        synchronized (this.f12820d) {
            j<WeakReference<Drawable.ConstantState>> jVar = this.f12821e.get(context);
            if (jVar == null) {
                return null;
            }
            WeakReference<Drawable.ConstantState> c2 = jVar.c(j2);
            if (c2 != null) {
                Drawable.ConstantState constantState = c2.get();
                if (constantState != null) {
                    return constantState.newDrawable(context.getResources());
                }
                jVar.b(j2);
            }
            return null;
        }
    }

    private boolean a(@g0 Context context, long j2, @g0 Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        synchronized (this.f12820d) {
            j<WeakReference<Drawable.ConstantState>> jVar = this.f12821e.get(context);
            if (jVar == null) {
                jVar = new j<>();
                this.f12821e.put(context, jVar);
            }
            jVar.c(j2, new WeakReference<>(constantState));
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean a(@a.b.a.g0 android.content.Context r6, @a.b.a.p int r7, @a.b.a.g0 android.graphics.drawable.Drawable r8) {
        /*
            android.graphics.PorterDuff$Mode r0 = j.a.e.a.b.f12815j
            int[] r1 = j.a.e.a.b.o
            boolean r1 = a(r1, r7)
            r2 = 16842801(0x1010031, float:2.3693695E-38)
            r3 = -1
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L_0x0015
            int r2 = a.b.w.a.a.b.colorControlNormal
        L_0x0012:
            r7 = 1
            r1 = -1
            goto L_0x0044
        L_0x0015:
            int[] r1 = j.a.e.a.b.q
            boolean r1 = a(r1, r7)
            if (r1 == 0) goto L_0x0020
            int r2 = a.b.w.a.a.b.colorControlActivated
            goto L_0x0012
        L_0x0020:
            int[] r1 = j.a.e.a.b.r
            boolean r1 = a(r1, r7)
            if (r1 == 0) goto L_0x002b
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            goto L_0x0012
        L_0x002b:
            int r1 = a.b.w.a.a.f.abc_list_divider_mtrl_alpha
            if (r7 != r1) goto L_0x003c
            r2 = 16842800(0x1010030, float:2.3693693E-38)
            r7 = 1109603123(0x42233333, float:40.8)
            int r7 = java.lang.Math.round(r7)
            r1 = r7
            r7 = 1
            goto L_0x0044
        L_0x003c:
            int r1 = a.b.w.a.a.f.abc_dialog_material_background
            if (r7 != r1) goto L_0x0041
            goto L_0x0012
        L_0x0041:
            r7 = 0
            r1 = -1
            r2 = 0
        L_0x0044:
            if (r7 == 0) goto L_0x0061
            boolean r7 = j.a.e.a.c.a(r8)
            if (r7 == 0) goto L_0x0050
            android.graphics.drawable.Drawable r8 = r8.mutate()
        L_0x0050:
            int r6 = j.a.e.a.e.b(r6, r2)
            android.graphics.PorterDuffColorFilter r6 = a(r6, r0)
            r8.setColorFilter(r6)
            if (r1 == r3) goto L_0x0060
            r8.setAlpha(r1)
        L_0x0060:
            return r5
        L_0x0061:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: j.a.e.a.b.a(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
    }

    private void a(@g0 String str, @g0 c cVar) {
        if (this.f12818b == null) {
            this.f12818b = new a.b.v.l.a<>();
        }
        this.f12818b.put(str, cVar);
    }

    private static boolean a(int[] iArr, int i2) {
        for (int i3 : iArr) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }

    static PorterDuff.Mode a(int i2) {
        if (i2 == a.f.abc_switch_thumb_material) {
            return PorterDuff.Mode.MULTIPLY;
        }
        return null;
    }

    private void a(@g0 Context context, @p int i2, @g0 ColorStateList colorStateList) {
        if (this.f12817a == null) {
            this.f12817a = new WeakHashMap<>();
        }
        SparseArray<ColorStateList> sparseArray = this.f12817a.get(context);
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
            this.f12817a.put(context, sparseArray);
        }
        sparseArray.append(i2, colorStateList);
    }

    private static PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return a(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static PorterDuffColorFilter a(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter a2 = n.a(i2, mode);
        if (a2 != null) {
            return a2;
        }
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(i2, mode);
        n.a(i2, mode, porterDuffColorFilter);
        return porterDuffColorFilter;
    }

    private static void a(Drawable drawable, int i2, PorterDuff.Mode mode) {
        if (j.a.e.a.c.a(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = f12815j;
        }
        drawable.setColorFilter(a(i2, mode));
    }

    private static boolean a(@g0 Drawable drawable) {
        return (drawable instanceof a.b.m.a.j) || l.equals(drawable.getClass().getName());
    }
}

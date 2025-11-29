package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.support.p010c.p011a.AnimatedVectorDrawableCompat;
import android.support.p010c.p011a.VectorDrawableCompat;
import android.support.p025v4.content.ContextCompat;
import android.support.p025v4.graphics.ColorUtils;
import android.support.p025v4.graphics.drawable.DrawableCompat;
import android.support.p025v4.p033f.ArrayMap;
import android.support.p025v4.p033f.LongSparseArray;
import android.support.p025v4.p033f.LruCache;
import android.support.p025v4.p033f.SparseArrayCompat;
import android.support.p036v7.p037a.C0512a;
import android.support.p036v7.p039c.p040a.AppCompatResources;
import android.support.p036v7.p041d.p042a.AnimatedStateListDrawableCompat;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* renamed from: android.support.v7.widget.l */
/* loaded from: classes.dex */
public final class AppCompatDrawableManager {

    /* renamed from: b */
    private static AppCompatDrawableManager f4278b;

    /* renamed from: j */
    private WeakHashMap<Context, SparseArrayCompat<ColorStateList>> f4286j;

    /* renamed from: k */
    private ArrayMap<String, AbstractC0794d> f4287k;

    /* renamed from: l */
    private SparseArrayCompat<String> f4288l;

    /* renamed from: m */
    private final WeakHashMap<Context, LongSparseArray<WeakReference<Drawable.ConstantState>>> f4289m = new WeakHashMap<>(0);

    /* renamed from: n */
    private TypedValue f4290n;

    /* renamed from: o */
    private boolean f4291o;

    /* renamed from: a */
    private static final PorterDuff.Mode f4277a = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    private static final C0793c f4279c = new C0793c(6);

    /* renamed from: d */
    private static final int[] f4280d = {C0512a.C0517e.abc_textfield_search_default_mtrl_alpha, C0512a.C0517e.abc_textfield_default_mtrl_alpha, C0512a.C0517e.abc_ab_share_pack_mtrl_alpha};

    /* renamed from: e */
    private static final int[] f4281e = {C0512a.C0517e.abc_ic_commit_search_api_mtrl_alpha, C0512a.C0517e.abc_seekbar_tick_mark_material, C0512a.C0517e.abc_ic_menu_share_mtrl_alpha, C0512a.C0517e.abc_ic_menu_copy_mtrl_am_alpha, C0512a.C0517e.abc_ic_menu_cut_mtrl_alpha, C0512a.C0517e.abc_ic_menu_selectall_mtrl_alpha, C0512a.C0517e.abc_ic_menu_paste_mtrl_am_alpha};

    /* renamed from: f */
    private static final int[] f4282f = {C0512a.C0517e.abc_textfield_activated_mtrl_alpha, C0512a.C0517e.abc_textfield_search_activated_mtrl_alpha, C0512a.C0517e.abc_cab_background_top_mtrl_alpha, C0512a.C0517e.abc_text_cursor_material, C0512a.C0517e.abc_text_select_handle_left_mtrl_dark, C0512a.C0517e.abc_text_select_handle_middle_mtrl_dark, C0512a.C0517e.abc_text_select_handle_right_mtrl_dark, C0512a.C0517e.abc_text_select_handle_left_mtrl_light, C0512a.C0517e.abc_text_select_handle_middle_mtrl_light, C0512a.C0517e.abc_text_select_handle_right_mtrl_light};

    /* renamed from: g */
    private static final int[] f4283g = {C0512a.C0517e.abc_popup_background_mtrl_mult, C0512a.C0517e.abc_cab_background_internal_bg, C0512a.C0517e.abc_menu_hardkey_panel_mtrl_mult};

    /* renamed from: h */
    private static final int[] f4284h = {C0512a.C0517e.abc_tab_indicator_material, C0512a.C0517e.abc_textfield_search_material};

    /* renamed from: i */
    private static final int[] f4285i = {C0512a.C0517e.abc_btn_check_material, C0512a.C0517e.abc_btn_radio_material};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatDrawableManager.java */
    /* renamed from: android.support.v7.widget.l$d */
    /* loaded from: classes.dex */
    public interface AbstractC0794d {
        /* renamed from: a */
        Drawable mo21747a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* renamed from: a */
    public static synchronized AppCompatDrawableManager m21780a() {
        AppCompatDrawableManager lVar;
        synchronized (AppCompatDrawableManager.class) {
            if (f4278b == null) {
                f4278b = new AppCompatDrawableManager();
                m21764a(f4278b);
            }
            lVar = f4278b;
        }
        return lVar;
    }

    /* renamed from: a */
    private static void m21764a(AppCompatDrawableManager lVar) {
        if (Build.VERSION.SDK_INT < 24) {
            lVar.m21762a("vector", new C0795e());
            lVar.m21762a("animated-vector", new C0792b());
            lVar.m21762a("animated-selector", new C0791a());
        }
    }

    /* renamed from: a */
    public synchronized Drawable m21776a(Context context, int i) {
        return m21773a(context, i, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized Drawable m21773a(Context context, int i, boolean z) {
        Drawable d;
        m21752f(context);
        d = m21755d(context, i);
        if (d == null) {
            d = m21757c(context, i);
        }
        if (d == null) {
            d = ContextCompat.m24404a(context, i);
        }
        if (d != null) {
            d = m21772a(context, i, z, d);
        }
        if (d != null) {
            DrawableUtils.m22303a(d);
        }
        return d;
    }

    /* renamed from: a */
    public synchronized void m21777a(Context context) {
        LongSparseArray<WeakReference<Drawable.ConstantState>> fVar = this.f4289m.get(context);
        if (fVar != null) {
            fVar.m24301c();
        }
    }

    /* renamed from: a */
    private static long m21763a(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    /* renamed from: c */
    private Drawable m21757c(Context context, int i) {
        if (this.f4290n == null) {
            this.f4290n = new TypedValue();
        }
        TypedValue typedValue = this.f4290n;
        context.getResources().getValue(i, typedValue, true);
        long a = m21763a(typedValue);
        Drawable a2 = m21771a(context, a);
        if (a2 != null) {
            return a2;
        }
        if (i == C0512a.C0517e.abc_cab_background_top_material) {
            a2 = new LayerDrawable(new Drawable[]{m21776a(context, C0512a.C0517e.abc_cab_background_internal_bg), m21776a(context, C0512a.C0517e.abc_cab_background_top_mtrl_alpha)});
        }
        if (a2 != null) {
            a2.setChangingConfigurations(typedValue.changingConfigurations);
            m21770a(context, a, a2);
        }
        return a2;
    }

    /* renamed from: a */
    private Drawable m21772a(Context context, int i, boolean z, Drawable drawable) {
        ColorStateList b = m21759b(context, i);
        if (b != null) {
            if (DrawableUtils.m22302b(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable g = DrawableCompat.m24188g(drawable);
            DrawableCompat.m24199a(g, b);
            PorterDuff.Mode a = m21779a(i);
            if (a == null) {
                return g;
            }
            DrawableCompat.m24196a(g, a);
            return g;
        } else if (i == C0512a.C0517e.abc_seekbar_track_material) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            m21766a(layerDrawable.findDrawableByLayerId(16908288), ThemeUtils.m22022a(context, C0512a.C0513a.colorControlNormal), f4277a);
            m21766a(layerDrawable.findDrawableByLayerId(16908303), ThemeUtils.m22022a(context, C0512a.C0513a.colorControlNormal), f4277a);
            m21766a(layerDrawable.findDrawableByLayerId(16908301), ThemeUtils.m22022a(context, C0512a.C0513a.colorControlActivated), f4277a);
            return drawable;
        } else if (i == C0512a.C0517e.abc_ratingbar_material || i == C0512a.C0517e.abc_ratingbar_indicator_material || i == C0512a.C0517e.abc_ratingbar_small_material) {
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m21766a(layerDrawable2.findDrawableByLayerId(16908288), ThemeUtils.m22019c(context, C0512a.C0513a.colorControlNormal), f4277a);
            m21766a(layerDrawable2.findDrawableByLayerId(16908303), ThemeUtils.m22022a(context, C0512a.C0513a.colorControlActivated), f4277a);
            m21766a(layerDrawable2.findDrawableByLayerId(16908301), ThemeUtils.m22022a(context, C0512a.C0513a.colorControlActivated), f4277a);
            return drawable;
        } else if (m21774a(context, i, drawable) || !z) {
            return drawable;
        } else {
            return null;
        }
    }

    /* renamed from: d */
    private Drawable m21755d(Context context, int i) {
        int next;
        ArrayMap<String, AbstractC0794d> aVar = this.f4287k;
        if (aVar == null || aVar.isEmpty()) {
            return null;
        }
        SparseArrayCompat<String> nVar = this.f4288l;
        if (nVar != null) {
            String a = nVar.m24252a(i);
            if ("appcompat_skip_skip".equals(a) || (a != null && this.f4287k.get(a) == null)) {
                return null;
            }
        } else {
            this.f4288l = new SparseArrayCompat<>();
        }
        if (this.f4290n == null) {
            this.f4290n = new TypedValue();
        }
        TypedValue typedValue = this.f4290n;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long a2 = m21763a(typedValue);
        Drawable a3 = m21771a(context, a2);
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
                    this.f4288l.m24245c(i, name);
                    AbstractC0794d dVar = this.f4287k.get(name);
                    if (dVar != null) {
                        a3 = dVar.mo21747a(context, xml, asAttributeSet, context.getTheme());
                    }
                    if (a3 != null) {
                        a3.setChangingConfigurations(typedValue.changingConfigurations);
                        m21770a(context, a2, a3);
                    }
                } else {
                    throw new XmlPullParserException("No start tag found");
                }
            } catch (Exception e) {
                Log.e("AppCompatDrawableManag", "Exception while inflating drawable", e);
            }
        }
        if (a3 == null) {
            this.f4288l.m24245c(i, "appcompat_skip_skip");
        }
        return a3;
    }

    /* renamed from: a */
    private synchronized Drawable m21771a(Context context, long j) {
        LongSparseArray<WeakReference<Drawable.ConstantState>> fVar = this.f4289m.get(context);
        if (fVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> a = fVar.m24307a(j);
        if (a != null) {
            Drawable.ConstantState constantState = a.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            fVar.m24303b(j);
        }
        return null;
    }

    /* renamed from: a */
    private synchronized boolean m21770a(Context context, long j, Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        LongSparseArray<WeakReference<Drawable.ConstantState>> fVar = this.f4289m.get(context);
        if (fVar == null) {
            fVar = new LongSparseArray<>();
            this.f4289m.put(context, fVar);
        }
        fVar.m24302b(j, new WeakReference<>(constantState));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized Drawable m21769a(Context context, VectorEnabledTintResources bvVar, int i) {
        Drawable d = m21755d(context, i);
        if (d == null) {
            d = bvVar.m21931a(i);
        }
        if (d == null) {
            return null;
        }
        return m21772a(context, i, false, d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m21774a(Context context, int i, Drawable drawable) {
        boolean z;
        int i2;
        PorterDuff.Mode mode = f4277a;
        int i3 = 16842801;
        if (m21761a(f4280d, i)) {
            i3 = C0512a.C0513a.colorControlNormal;
            z = true;
            i2 = -1;
        } else if (m21761a(f4282f, i)) {
            i3 = C0512a.C0513a.colorControlActivated;
            z = true;
            i2 = -1;
        } else if (m21761a(f4283g, i)) {
            mode = PorterDuff.Mode.MULTIPLY;
            z = true;
            i2 = -1;
        } else if (i == C0512a.C0517e.abc_list_divider_mtrl_alpha) {
            i3 = 16842800;
            i2 = Math.round(40.8f);
            z = true;
        } else if (i == C0512a.C0517e.abc_dialog_material_background) {
            z = true;
            i2 = -1;
        } else {
            z = false;
            i2 = -1;
            i3 = 0;
        }
        if (!z) {
            return false;
        }
        if (DrawableUtils.m22302b(drawable)) {
            drawable = drawable.mutate();
        }
        drawable.setColorFilter(m21778a(ThemeUtils.m22022a(context, i3), mode));
        if (i2 != -1) {
            drawable.setAlpha(i2);
        }
        return true;
    }

    /* renamed from: a */
    private void m21762a(String str, AbstractC0794d dVar) {
        if (this.f4287k == null) {
            this.f4287k = new ArrayMap<>();
        }
        this.f4287k.put(str, dVar);
    }

    /* renamed from: a */
    private static boolean m21761a(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    static PorterDuff.Mode m21779a(int i) {
        if (i == C0512a.C0517e.abc_switch_thumb_material) {
            return PorterDuff.Mode.MULTIPLY;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized ColorStateList m21759b(Context context, int i) {
        ColorStateList e;
        e = m21753e(context, i);
        if (e == null) {
            if (i == C0512a.C0517e.abc_edit_text_material) {
                e = AppCompatResources.m23189a(context, C0512a.C0515c.abc_tint_edittext);
            } else if (i == C0512a.C0517e.abc_switch_track_mtrl_alpha) {
                e = AppCompatResources.m23189a(context, C0512a.C0515c.abc_tint_switch_track);
            } else if (i == C0512a.C0517e.abc_switch_thumb_material) {
                e = m21754e(context);
            } else if (i == C0512a.C0517e.abc_btn_default_mtrl_shape) {
                e = m21760b(context);
            } else if (i == C0512a.C0517e.abc_btn_borderless_material) {
                e = m21758c(context);
            } else if (i == C0512a.C0517e.abc_btn_colored_material) {
                e = m21756d(context);
            } else {
                if (!(i == C0512a.C0517e.abc_spinner_mtrl_am_alpha || i == C0512a.C0517e.abc_spinner_textfield_background_material)) {
                    if (m21761a(f4281e, i)) {
                        e = ThemeUtils.m22020b(context, C0512a.C0513a.colorControlNormal);
                    } else if (m21761a(f4284h, i)) {
                        e = AppCompatResources.m23189a(context, C0512a.C0515c.abc_tint_default);
                    } else if (m21761a(f4285i, i)) {
                        e = AppCompatResources.m23189a(context, C0512a.C0515c.abc_tint_btn_checkable);
                    } else if (i == C0512a.C0517e.abc_seekbar_thumb_material) {
                        e = AppCompatResources.m23189a(context, C0512a.C0515c.abc_tint_seek_thumb);
                    }
                }
                e = AppCompatResources.m23189a(context, C0512a.C0515c.abc_tint_spinner);
            }
            if (e != null) {
                m21775a(context, i, e);
            }
        }
        return e;
    }

    /* renamed from: e */
    private ColorStateList m21753e(Context context, int i) {
        SparseArrayCompat<ColorStateList> nVar;
        WeakHashMap<Context, SparseArrayCompat<ColorStateList>> weakHashMap = this.f4286j;
        if (weakHashMap == null || (nVar = weakHashMap.get(context)) == null) {
            return null;
        }
        return nVar.m24252a(i);
    }

    /* renamed from: a */
    private void m21775a(Context context, int i, ColorStateList colorStateList) {
        if (this.f4286j == null) {
            this.f4286j = new WeakHashMap<>();
        }
        SparseArrayCompat<ColorStateList> nVar = this.f4286j.get(context);
        if (nVar == null) {
            nVar = new SparseArrayCompat<>();
            this.f4286j.put(context, nVar);
        }
        nVar.m24245c(i, colorStateList);
    }

    /* renamed from: b */
    private ColorStateList m21760b(Context context) {
        return m21751f(context, ThemeUtils.m22022a(context, C0512a.C0513a.colorButtonNormal));
    }

    /* renamed from: c */
    private ColorStateList m21758c(Context context) {
        return m21751f(context, 0);
    }

    /* renamed from: d */
    private ColorStateList m21756d(Context context) {
        return m21751f(context, ThemeUtils.m22022a(context, C0512a.C0513a.colorAccent));
    }

    /* renamed from: f */
    private ColorStateList m21751f(Context context, int i) {
        int a = ThemeUtils.m22022a(context, C0512a.C0513a.colorControlHighlight);
        return new ColorStateList(new int[][]{ThemeUtils.f4112a, ThemeUtils.f4115d, ThemeUtils.f4113b, ThemeUtils.f4119h}, new int[]{ThemeUtils.m22019c(context, C0512a.C0513a.colorButtonNormal), ColorUtils.m24234a(a, i), ColorUtils.m24234a(a, i), i});
    }

    /* renamed from: e */
    private ColorStateList m21754e(Context context) {
        int[][] iArr = new int[3];
        int[] iArr2 = new int[3];
        ColorStateList b = ThemeUtils.m22020b(context, C0512a.C0513a.colorSwitchThumbNormal);
        if (b == null || !b.isStateful()) {
            iArr[0] = ThemeUtils.f4112a;
            iArr2[0] = ThemeUtils.m22019c(context, C0512a.C0513a.colorSwitchThumbNormal);
            iArr[1] = ThemeUtils.f4116e;
            iArr2[1] = ThemeUtils.m22022a(context, C0512a.C0513a.colorControlActivated);
            iArr[2] = ThemeUtils.f4119h;
            iArr2[2] = ThemeUtils.m22022a(context, C0512a.C0513a.colorSwitchThumbNormal);
        } else {
            iArr[0] = ThemeUtils.f4112a;
            iArr2[0] = b.getColorForState(iArr[0], 0);
            iArr[1] = ThemeUtils.f4116e;
            iArr2[1] = ThemeUtils.m22022a(context, C0512a.C0513a.colorControlActivated);
            iArr[2] = ThemeUtils.f4119h;
            iArr2[2] = b.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatDrawableManager.java */
    /* renamed from: android.support.v7.widget.l$c */
    /* loaded from: classes.dex */
    public static class C0793c extends LruCache<Integer, PorterDuffColorFilter> {
        public C0793c(int i) {
            super(i);
        }

        /* renamed from: a */
        PorterDuffColorFilter m21750a(int i, PorterDuff.Mode mode) {
            return m24295a((C0793c) Integer.valueOf(m21748b(i, mode)));
        }

        /* renamed from: a */
        PorterDuffColorFilter m21749a(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return m24294a((C0793c) Integer.valueOf(m21748b(i, mode)), (Integer) porterDuffColorFilter);
        }

        /* renamed from: b */
        private static int m21748b(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m21765a(Drawable drawable, TintInfo boVar, int[] iArr) {
        if (!DrawableUtils.m22302b(drawable) || drawable.mutate() == drawable) {
            if (boVar.f4129d || boVar.f4128c) {
                drawable.setColorFilter(m21768a(boVar.f4129d ? boVar.f4126a : null, boVar.f4128c ? boVar.f4127b : f4277a, iArr));
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
                return;
            }
            return;
        }
        Log.d("AppCompatDrawableManag", "Mutated drawable is not the same instance as the input.");
    }

    /* renamed from: a */
    private static PorterDuffColorFilter m21768a(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m21778a(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* renamed from: a */
    public static synchronized PorterDuffColorFilter m21778a(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter a;
        synchronized (AppCompatDrawableManager.class) {
            a = f4279c.m21750a(i, mode);
            if (a == null) {
                a = new PorterDuffColorFilter(i, mode);
                f4279c.m21749a(i, mode, a);
            }
        }
        return a;
    }

    /* renamed from: a */
    private static void m21766a(Drawable drawable, int i, PorterDuff.Mode mode) {
        if (DrawableUtils.m22302b(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = f4277a;
        }
        drawable.setColorFilter(m21778a(i, mode));
    }

    /* renamed from: f */
    private void m21752f(Context context) {
        if (!this.f4291o) {
            this.f4291o = true;
            Drawable a = m21776a(context, C0512a.C0517e.abc_vector_test);
            if (a == null || !m21767a(a)) {
                this.f4291o = false;
                throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
            }
        }
    }

    /* renamed from: a */
    private static boolean m21767a(Drawable drawable) {
        return (drawable instanceof VectorDrawableCompat) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatDrawableManager.java */
    /* renamed from: android.support.v7.widget.l$e */
    /* loaded from: classes.dex */
    public static class C0795e implements AbstractC0794d {
        C0795e() {
        }

        @Override // android.support.p036v7.widget.AppCompatDrawableManager.AbstractC0794d
        /* renamed from: a */
        public Drawable mo21747a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return VectorDrawableCompat.m26150a(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AppCompatDrawableManager.java */
    /* renamed from: android.support.v7.widget.l$b */
    /* loaded from: classes.dex */
    public static class C0792b implements AbstractC0794d {
        C0792b() {
        }

        @Override // android.support.p036v7.widget.AppCompatDrawableManager.AbstractC0794d
        /* renamed from: a */
        public Drawable mo21747a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return AnimatedVectorDrawableCompat.m26184a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
                return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDrawableManager.java */
    /* renamed from: android.support.v7.widget.l$a */
    /* loaded from: classes.dex */
    public static class C0791a implements AbstractC0794d {
        C0791a() {
        }

        @Override // android.support.p036v7.widget.AppCompatDrawableManager.AbstractC0794d
        /* renamed from: a */
        public Drawable mo21747a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return AnimatedStateListDrawableCompat.m23182a(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e);
                return null;
            }
        }
    }
}

package cd;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.graphics.ColorUtils;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p019v4.util.ArrayMap;
import android.support.p019v4.util.LongSparseArray;
import android.support.p019v4.util.SparseArrayCompat;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import rxc.internal.operators.CryptoBox;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̖̖̖̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public final class C22666 {
    private static final boolean DEBUG = false;
    private static final String TAG = "AppCompatDrawableManag";

    /* renamed from: ̗̖̗̗̖̖̗  reason: not valid java name and contains not printable characters */
    private static C22666 f68577 = null;

    /* renamed from: ̗̗̖̖̖̗̙  reason: not valid java name and contains not printable characters */
    private static final String f68582 = "appcompat_skip_skip";

    /* renamed from: ̗̗̙̖̙̙̙  reason: not valid java name and contains not printable characters */
    private static final String f68585 = "android.graphics.drawable.VectorDrawable";

    /* renamed from: ̗̖̗̗̗̙̖  reason: not valid java name and contains not printable characters */
    private TypedValue f68587;

    /* renamed from: ̗̗̖̖̖̙̗  reason: not valid java name and contains not printable characters */
    private boolean f68588;

    /* renamed from: ̗̗̖̖̙̖̙  reason: not valid java name and contains not printable characters */
    private SparseArrayCompat<String> f68589;

    /* renamed from: ̗̗̖̙̙̙̖  reason: not valid java name and contains not printable characters */
    private ArrayMap<String, AbstractC22670> f68591;

    /* renamed from: ̗̗̙̖̖̗̙  reason: not valid java name and contains not printable characters */
    private WeakHashMap<Context, SparseArrayCompat<ColorStateList>> f68592;

    /* renamed from: ̗̖̗̗̖̗̙  reason: not valid java name and contains not printable characters */
    private static final PorterDuff.Mode f68578 = PorterDuff.Mode.SRC_IN;

    /* renamed from: ̗̖̗̗̙̙̖  reason: not valid java name and contains not printable characters */
    private static final C22671 f68581 = new C22671(6);

    /* renamed from: ̗̖̗̗̖̖̖  reason: not valid java name and contains not printable characters */
    private static final int[] f68576 = {C22900.abc_textfield_search_default_mtrl_alpha, C22900.abc_textfield_default_mtrl_alpha, C22900.abc_ab_share_pack_mtrl_alpha};

    /* renamed from: ̗̖̗̗̗̙̙  reason: not valid java name and contains not printable characters */
    private static final int[] f68580 = {C22900.abc_ic_commit_search_api_mtrl_alpha, C22900.abc_seekbar_tick_mark_material, C22900.abc_ic_menu_share_mtrl_alpha, C22900.abc_ic_menu_copy_mtrl_am_alpha, C22900.abc_ic_menu_cut_mtrl_alpha, C22900.abc_ic_menu_selectall_mtrl_alpha, C22900.abc_ic_menu_paste_mtrl_am_alpha};

    /* renamed from: ̗̗̖̖̙̙̖  reason: not valid java name and contains not printable characters */
    private static final int[] f68584 = {C22900.abc_textfield_activated_mtrl_alpha, C22900.abc_textfield_search_activated_mtrl_alpha, C22900.abc_cab_background_top_mtrl_alpha, C22900.abc_text_cursor_material, C22900.abc_text_select_handle_left_mtrl_dark, C22900.abc_text_select_handle_middle_mtrl_dark, C22900.abc_text_select_handle_right_mtrl_dark, C22900.abc_text_select_handle_left_mtrl_light, C22900.abc_text_select_handle_middle_mtrl_light, C22900.abc_text_select_handle_right_mtrl_light};

    /* renamed from: ̗̗̙̙̖̖̙  reason: not valid java name and contains not printable characters */
    private static final int[] f68586 = {C22900.abc_popup_background_mtrl_mult, C22900.abc_cab_background_internal_bg, C22900.abc_menu_hardkey_panel_mtrl_mult};

    /* renamed from: ̗̗̖̖̙̗̙  reason: not valid java name and contains not printable characters */
    private static final int[] f68583 = {C22900.abc_tab_indicator_material, C22900.abc_textfield_search_material};

    /* renamed from: ̗̖̗̗̗̙̗  reason: not valid java name and contains not printable characters */
    private static final int[] f68579 = {C22900.abc_btn_check_material, C22900.abc_btn_radio_material};

    /* renamed from: ̗̗̙̖̙̙̗  reason: not valid java name and contains not printable characters */
    private final Object f68593 = new Object();

    /* renamed from: ̗̗̖̙̖̖̙  reason: not valid java name and contains not printable characters */
    private final WeakHashMap<Context, LongSparseArray<WeakReference<Drawable.ConstantState>>> f68590 = new WeakHashMap<>(0);

    /* renamed from: ̗̖̙̗̖̗  reason: not valid java name and contains not printable characters */
    public static C22666 m73003() {
        if (f68577 == null) {
            f68577 = new C22666();
            m69241(f68577);
        }
        return f68577;
    }

    /* renamed from: ̗ */
    private static void m69241(@AbstractC22905 C22666 r2) {
        if (Build.VERSION.SDK_INT < 24) {
            r2.m69240(CryptoBox.decrypt("AA2D73B677BA6934"), new C22676());
            r2.m69240(CryptoBox.decrypt("D4ACF6AC2BEB77F407EAFBCA7D0839CD"), new C22672());
        }
    }

    public Drawable getDrawable(@AbstractC22905 Context context, @AbstractC22481 int i) {
        return m69250(context, i, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public Drawable m69250(@AbstractC22905 Context context, @AbstractC22481 int i, boolean z) {
        m69237(context);
        Drawable drawable = m73002(context, i);
        if (drawable == null) {
            drawable = m69236(context, i);
        }
        if (drawable == null) {
            drawable = ContextCompat.getDrawable(context, i);
        }
        if (drawable != null) {
            drawable = m69249(context, i, z, drawable);
        }
        if (drawable != null) {
            C22702.m73088(drawable);
        }
        return drawable;
    }

    /* renamed from: ̗̖ */
    public void m69238(@AbstractC22905 Context context) {
        synchronized (this.f68593) {
            LongSparseArray<WeakReference<Drawable.ConstantState>> longSparseArray = this.f68590.get(context);
            if (longSparseArray != null) {
                longSparseArray.clear();
            }
        }
    }

    /* renamed from: ̗ */
    private static long m69242(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    /* renamed from: ̙̖ */
    private Drawable m69236(@AbstractC22905 Context context, @AbstractC22481 int i) {
        if (this.f68587 == null) {
            this.f68587 = new TypedValue();
        }
        TypedValue typedValue = this.f68587;
        context.getResources().getValue(i, typedValue, true);
        long j = m69242(typedValue);
        Drawable drawable = m69248(context, j);
        if (drawable != null) {
            return drawable;
        }
        if (i == C22900.abc_cab_background_top_material) {
            drawable = new LayerDrawable(new Drawable[]{getDrawable(context, C22900.abc_cab_background_internal_bg), getDrawable(context, C22900.abc_cab_background_top_mtrl_alpha)});
        }
        if (drawable != null) {
            drawable.setChangingConfigurations(typedValue.changingConfigurations);
            m69247(context, j, drawable);
        }
        return drawable;
    }

    /* renamed from: ̗ */
    private Drawable m69249(@AbstractC22905 Context context, @AbstractC22481 int i, boolean z, @AbstractC22905 Drawable drawable) {
        ColorStateList colorStateList = m73005(context, i);
        if (colorStateList != null) {
            if (C22702.m73087(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable wrap = DrawableCompat.wrap(drawable);
            DrawableCompat.setTintList(wrap, colorStateList);
            PorterDuff.Mode mode = m73001(i);
            if (mode == null) {
                return wrap;
            }
            DrawableCompat.setTintMode(wrap, mode);
            return wrap;
        } else if (i == C22900.abc_seekbar_track_material) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            m69244(layerDrawable.findDrawableByLayerId(16908288), C22550.m72924(context, C22897.colorControlNormal), f68578);
            m69244(layerDrawable.findDrawableByLayerId(16908303), C22550.m72924(context, C22897.colorControlNormal), f68578);
            m69244(layerDrawable.findDrawableByLayerId(16908301), C22550.m72924(context, C22897.colorControlActivated), f68578);
            return drawable;
        } else if (i == C22900.abc_ratingbar_material || i == C22900.abc_ratingbar_indicator_material || i == C22900.abc_ratingbar_small_material) {
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m69244(layerDrawable2.findDrawableByLayerId(16908288), C22550.m72926(context, C22897.colorControlNormal), f68578);
            m69244(layerDrawable2.findDrawableByLayerId(16908303), C22550.m72924(context, C22897.colorControlActivated), f68578);
            m69244(layerDrawable2.findDrawableByLayerId(16908301), C22550.m72924(context, C22897.colorControlActivated), f68578);
            return drawable;
        } else if (m69251(context, i, drawable) || !z) {
            return drawable;
        } else {
            return null;
        }
    }

    /* renamed from: ̗̖̙  reason: not valid java name and contains not printable characters */
    private Drawable m73002(@AbstractC22905 Context context, @AbstractC22481 int i) {
        int next;
        ArrayMap<String, AbstractC22670> arrayMap = this.f68591;
        if (arrayMap == null || arrayMap.isEmpty()) {
            return null;
        }
        SparseArrayCompat<String> sparseArrayCompat = this.f68589;
        if (sparseArrayCompat != null) {
            String str = sparseArrayCompat.get(i);
            if (CryptoBox.decrypt("E351250BE29B5C3720BD7151EC48ADC0F7A4DCFF80591B6D").equals(str) || (str != null && this.f68591.get(str) == null)) {
                return null;
            }
        } else {
            this.f68589 = new SparseArrayCompat<>();
        }
        if (this.f68587 == null) {
            this.f68587 = new TypedValue();
        }
        TypedValue typedValue = this.f68587;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long j = m69242(typedValue);
        Drawable drawable = m69248(context, j);
        if (drawable != null) {
            return drawable;
        }
        if (typedValue.string != null && typedValue.string.toString().endsWith(CryptoBox.decrypt("05AD4E945875A47A"))) {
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
                    this.f68589.append(i, name);
                    AbstractC22670 r2 = this.f68591.get(name);
                    if (r2 != null) {
                        drawable = r2.mo69222(context, xml, asAttributeSet, context.getTheme());
                    }
                    if (drawable != null) {
                        drawable.setChangingConfigurations(typedValue.changingConfigurations);
                        m69247(context, j, drawable);
                    }
                } else {
                    throw new XmlPullParserException(CryptoBox.decrypt("A3A47BA375F60D4B271B98BD4812F1686BB4F48219A19A86"));
                }
            } catch (Exception e) {
                Log.e(CryptoBox.decrypt("8B3DC8AF4D499A70599A77F83E383BCEEC4986A59B27AF5C"), CryptoBox.decrypt("09C834454C4204D57A4DEF4BC7126780F056513F278959B71FB9A6C9D10B0F06E8BB676336DEE572"), e);
            }
        }
        if (drawable == null) {
            this.f68589.append(i, CryptoBox.decrypt("E351250BE29B5C3720BD7151EC48ADC0F7A4DCFF80591B6D"));
        }
        return drawable;
    }

    /* renamed from: ̗ */
    private Drawable m69248(@AbstractC22905 Context context, long j) {
        synchronized (this.f68593) {
            LongSparseArray<WeakReference<Drawable.ConstantState>> longSparseArray = this.f68590.get(context);
            if (longSparseArray == null) {
                return null;
            }
            WeakReference<Drawable.ConstantState> weakReference = longSparseArray.get(j);
            if (weakReference != null) {
                Drawable.ConstantState constantState = weakReference.get();
                if (constantState != null) {
                    return constantState.newDrawable(context.getResources());
                }
                longSparseArray.delete(j);
            }
            return null;
        }
    }

    /* renamed from: ̗ */
    private boolean m69247(@AbstractC22905 Context context, long j, @AbstractC22905 Drawable drawable) {
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState == null) {
            return false;
        }
        synchronized (this.f68593) {
            LongSparseArray<WeakReference<Drawable.ConstantState>> longSparseArray = this.f68590.get(context);
            if (longSparseArray == null) {
                longSparseArray = new LongSparseArray<>();
                this.f68590.put(context, longSparseArray);
            }
            longSparseArray.put(j, new WeakReference<>(constantState));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public Drawable m69246(@AbstractC22905 Context context, @AbstractC22905 C22579 r3, @AbstractC22481 int i) {
        Drawable drawable = m73002(context, i);
        if (drawable == null) {
            drawable = r3.m72960(i);
        }
        if (drawable != null) {
            return m69249(context, i, false, drawable);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public static boolean m69251(@AbstractC22905 Context context, @AbstractC22481 int i, @AbstractC22905 Drawable drawable) {
        boolean z;
        int i2;
        PorterDuff.Mode mode = f68578;
        int i3 = 16842801;
        if (m69239(f68576, i)) {
            i3 = C22897.colorControlNormal;
            z = true;
            i2 = -1;
        } else if (m69239(f68584, i)) {
            i3 = C22897.colorControlActivated;
            z = true;
            i2 = -1;
        } else if (m69239(f68586, i)) {
            mode = PorterDuff.Mode.MULTIPLY;
            z = true;
            i2 = -1;
        } else if (i == C22900.abc_list_divider_mtrl_alpha) {
            i3 = 16842800;
            i2 = Math.round(40.8f);
            z = true;
        } else if (i == C22900.abc_dialog_material_background) {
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
        if (C22702.m73087(drawable)) {
            drawable = drawable.mutate();
        }
        drawable.setColorFilter(m69258(C22550.m72924(context, i3), mode));
        if (i2 != -1) {
            drawable.setAlpha(i2);
        }
        return true;
    }

    /* renamed from: ̗ */
    private void m69240(@AbstractC22905 String str, @AbstractC22905 AbstractC22670 r3) {
        if (this.f68591 == null) {
            this.f68591 = new ArrayMap<>();
        }
        this.f68591.put(str, r3);
    }

    /* renamed from: ̖ */
    private void m69256(@AbstractC22905 String str, @AbstractC22905 AbstractC22670 r3) {
        ArrayMap<String, AbstractC22670> arrayMap = this.f68591;
        if (arrayMap != null && arrayMap.get(str) == r3) {
            this.f68591.remove(str);
        }
    }

    /* renamed from: ̗ */
    private static boolean m69239(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ̖̗̗̗  reason: not valid java name and contains not printable characters */
    static PorterDuff.Mode m73001(int i) {
        if (i == C22900.abc_switch_thumb_material) {
            return PorterDuff.Mode.MULTIPLY;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗̖̗  reason: not valid java name and contains not printable characters */
    public ColorStateList m73005(@AbstractC22905 Context context, @AbstractC22481 int i) {
        ColorStateList colorStateList = m69253(context, i);
        if (colorStateList == null) {
            if (i == C22900.abc_edit_text_material) {
                colorStateList = C22835.getColorStateList(context, C22902.abc_tint_edittext);
            } else if (i == C22900.abc_switch_track_mtrl_alpha) {
                colorStateList = C22835.getColorStateList(context, C22902.abc_tint_switch_track);
            } else if (i == C22900.abc_switch_thumb_material) {
                colorStateList = m69235(context);
            } else if (i == C22900.abc_btn_default_mtrl_shape) {
                colorStateList = m69252(context);
            } else if (i == C22900.abc_btn_borderless_material) {
                colorStateList = m69234(context);
            } else if (i == C22900.abc_btn_colored_material) {
                colorStateList = m69254(context);
            } else if (i == C22900.abc_spinner_mtrl_am_alpha || i == C22900.abc_spinner_textfield_background_material) {
                colorStateList = C22835.getColorStateList(context, C22902.abc_tint_spinner);
            } else if (m69239(f68580, i)) {
                colorStateList = C22550.m72927(context, C22897.colorControlNormal);
            } else if (m69239(f68583, i)) {
                colorStateList = C22835.getColorStateList(context, C22902.abc_tint_default);
            } else if (m69239(f68579, i)) {
                colorStateList = C22835.getColorStateList(context, C22902.abc_tint_btn_checkable);
            } else if (i == C22900.abc_seekbar_thumb_material) {
                colorStateList = C22835.getColorStateList(context, C22902.abc_tint_seek_thumb);
            }
            if (colorStateList != null) {
                m69257(context, i, colorStateList);
            }
        }
        return colorStateList;
    }

    /* renamed from: ̖̗ */
    private ColorStateList m69253(@AbstractC22905 Context context, @AbstractC22481 int i) {
        SparseArrayCompat<ColorStateList> sparseArrayCompat;
        WeakHashMap<Context, SparseArrayCompat<ColorStateList>> weakHashMap = this.f68592;
        if (weakHashMap == null || (sparseArrayCompat = weakHashMap.get(context)) == null) {
            return null;
        }
        return sparseArrayCompat.get(i);
    }

    /* renamed from: ̖ */
    private void m69257(@AbstractC22905 Context context, @AbstractC22481 int i, @AbstractC22905 ColorStateList colorStateList) {
        if (this.f68592 == null) {
            this.f68592 = new WeakHashMap<>();
        }
        SparseArrayCompat<ColorStateList> sparseArrayCompat = this.f68592.get(context);
        if (sparseArrayCompat == null) {
            sparseArrayCompat = new SparseArrayCompat<>();
            this.f68592.put(context, sparseArrayCompat);
        }
        sparseArrayCompat.append(i, colorStateList);
    }

    /* renamed from: ̖̙ */
    private ColorStateList m69252(@AbstractC22905 Context context) {
        return m69255(context, C22550.m72924(context, C22897.colorButtonNormal));
    }

    /* renamed from: ̙̙ */
    private ColorStateList m69234(@AbstractC22905 Context context) {
        return m69255(context, 0);
    }

    /* renamed from: ̖̗ */
    private ColorStateList m69254(@AbstractC22905 Context context) {
        return m69255(context, C22550.m72924(context, C22897.colorAccent));
    }

    /* renamed from: ̖̖ */
    private ColorStateList m69255(@AbstractC22905 Context context, @AbstractC22390 int i) {
        int i2 = C22550.m72924(context, C22897.colorControlHighlight);
        return new ColorStateList(new int[][]{C22550.f68388, C22550.PRESSED_STATE_SET, C22550.FOCUSED_STATE_SET, C22550.EMPTY_STATE_SET}, new int[]{C22550.m72926(context, C22897.colorButtonNormal), ColorUtils.compositeColors(i2, i), ColorUtils.compositeColors(i2, i), i});
    }

    /* renamed from: ̙̗ */
    private ColorStateList m69235(Context context) {
        int[][] iArr = new int[3];
        int[] iArr2 = new int[3];
        ColorStateList colorStateList = C22550.m72927(context, C22897.colorSwitchThumbNormal);
        if (colorStateList == null || !colorStateList.isStateful()) {
            iArr[0] = C22550.f68388;
            iArr2[0] = C22550.m72926(context, C22897.colorSwitchThumbNormal);
            iArr[1] = C22550.f68387;
            iArr2[1] = C22550.m72924(context, C22897.colorControlActivated);
            iArr[2] = C22550.EMPTY_STATE_SET;
            iArr2[2] = C22550.m72924(context, C22897.colorSwitchThumbNormal);
        } else {
            iArr[0] = C22550.f68388;
            iArr2[0] = colorStateList.getColorForState(iArr[0], 0);
            iArr[1] = C22550.f68387;
            iArr2[1] = C22550.m72924(context, C22897.colorControlActivated);
            iArr[2] = C22550.EMPTY_STATE_SET;
            iArr2[2] = colorStateList.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: ̗ */
    public static void m69243(Drawable drawable, C22553 r3, int[] iArr) {
        if (!C22702.m73087(drawable) || drawable.mutate() == drawable) {
            if (r3.f68395 || r3.f68394) {
                drawable.setColorFilter(m69245(r3.f68395 ? r3.f68396 : null, r3.f68394 ? r3.mTintMode : f68578, iArr));
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
                return;
            }
            return;
        }
        Log.d(CryptoBox.decrypt("8B3DC8AF4D499A70599A77F83E383BCEEC4986A59B27AF5C"), CryptoBox.decrypt("1ABC5FBF72654C8E747C47E8623C8A840E1C0B13FF2326402C5BF7CFCC69614355D4961EFDC0CF412137E251C06AD54C1792DC70AB177C72"));
    }

    /* renamed from: ̗ */
    private static PorterDuffColorFilter m69245(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m69258(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* renamed from: ̖ */
    public static PorterDuffColorFilter m69258(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter = f68581.m69229(i, mode);
        if (porterDuffColorFilter != null) {
            return porterDuffColorFilter;
        }
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, mode);
        f68581.m69231(i, mode, porterDuffColorFilter2);
        return porterDuffColorFilter2;
    }

    /* renamed from: ̗ */
    private static void m69244(Drawable drawable, int i, PorterDuff.Mode mode) {
        if (C22702.m73087(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = f68578;
        }
        drawable.setColorFilter(m69258(i, mode));
    }

    /* renamed from: ̙̖ */
    private void m69237(@AbstractC22905 Context context) {
        if (!this.f68588) {
            this.f68588 = true;
            Drawable drawable = getDrawable(context, C22900.abc_vector_test);
            if (drawable == null || !m73004(drawable)) {
                this.f68588 = false;
                throw new IllegalStateException(CryptoBox.decrypt("42E35462DA298890047D483FAC31F6A128399E209C744ED9C5E6A2C0A2DBA5152CAADDFD72AC900711DC49B5B616F869623E5BA87133DCA2B2CE7D6F4FFC54A70A79D48A1E1A58207E368FB82C8FACBDF7F8F4C646C546991A34F573371280375CFC6C7AAF61A563E5F8C0A05F2A2733"));
            }
        }
    }

    /* renamed from: ̗̙̙  reason: not valid java name and contains not printable characters */
    private static boolean m73004(@AbstractC22905 Drawable drawable) {
        return (drawable instanceof C22369) || CryptoBox.decrypt("F955D6CD6E76262AFC78CEE620126813F1E57BA9DD6D287FFB76B03E04B82D01EE459C94777BD6502B73BD0E215A32BA").equals(drawable.getClass().getName());
    }
}

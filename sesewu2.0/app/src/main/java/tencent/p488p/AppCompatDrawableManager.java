package tencent.p488p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.util.TypedValue;
import com.qq.ssw6.R;
import tencent.p241h0.ColorUtils;
import tencent.p333k.AppCompatResources;

/* renamed from: tencent.p.g */
/* loaded from: classes.dex */
public final class AppCompatDrawableManager {

    /* renamed from: b */
    public static final PorterDuff.Mode f16709b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c */
    public static AppCompatDrawableManager f16710c;

    /* renamed from: a */
    public ResourceManagerInternal f16711a;

    /* compiled from: AppCompatDrawableManager.java */
    /* renamed from: tencent.p.g$a */
    /* loaded from: classes.dex */
    public class C4238a implements ResourceManagerInternal.AbstractC4227c {

        /* renamed from: a */
        public final int[] f16712a = {R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};

        /* renamed from: b */
        public final int[] f16713b = {R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* renamed from: c */
        public final int[] f16714c = {R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl, R.drawable.abc_text_select_handle_middle_mtrl, R.drawable.abc_text_select_handle_right_mtrl};

        /* renamed from: d */
        public final int[] f16715d = {R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};

        /* renamed from: e */
        public final int[] f16716e = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};

        /* renamed from: f */
        public final int[] f16717f = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};

        /* renamed from: a */
        public final boolean m5187a(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: b */
        public final ColorStateList m5186b(Context context, int i) {
            int c = ThemeUtils.m5195c(context, R.attr.colorControlHighlight);
            return new ColorStateList(new int[][]{ThemeUtils.f16703b, ThemeUtils.f16705d, ThemeUtils.f16704c, ThemeUtils.f16707f}, new int[]{ThemeUtils.m5196b(context, R.attr.colorButtonNormal), ColorUtils.m8384a(c, i), ColorUtils.m8384a(c, i), i});
        }

        /* renamed from: c */
        public final LayerDrawable m5185c(ResourceManagerInternal a0Var, Context context, int i) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
            Drawable e = a0Var.m5240e(context, R.drawable.abc_star_black_48dp);
            Drawable e2 = a0Var.m5240e(context, R.drawable.abc_star_half_black_48dp);
            if ((e instanceof BitmapDrawable) && e.getIntrinsicWidth() == dimensionPixelSize && e.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable2 = (BitmapDrawable) e;
                bitmapDrawable = new BitmapDrawable(bitmapDrawable2.getBitmap());
            } else {
                Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                e.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                e.draw(canvas);
                bitmapDrawable2 = new BitmapDrawable(createBitmap);
                bitmapDrawable = new BitmapDrawable(createBitmap);
            }
            bitmapDrawable.setTileModeX(Shader.TileMode.REPEAT);
            if ((e2 instanceof BitmapDrawable) && e2.getIntrinsicWidth() == dimensionPixelSize && e2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) e2;
            } else {
                Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap2);
                e2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                e2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(createBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable2, bitmapDrawable3, bitmapDrawable});
            layerDrawable.setId(0, 16908288);
            layerDrawable.setId(1, 16908303);
            layerDrawable.setId(2, 16908301);
            return layerDrawable;
        }

        /* renamed from: d */
        public ColorStateList m5184d(Context context, int i) {
            if (i == R.drawable.abc_edit_text_material) {
                ThreadLocal<TypedValue> threadLocal = AppCompatResources.f12326a;
                return context.getColorStateList(R.color.abc_tint_edittext);
            } else if (i == R.drawable.abc_switch_track_mtrl_alpha) {
                ThreadLocal<TypedValue> threadLocal2 = AppCompatResources.f12326a;
                return context.getColorStateList(R.color.abc_tint_switch_track);
            } else if (i == R.drawable.abc_switch_thumb_material) {
                int[][] iArr = new int[3];
                int[] iArr2 = new int[3];
                ColorStateList d = ThemeUtils.m5194d(context, R.attr.colorSwitchThumbNormal);
                if (d == null || !d.isStateful()) {
                    iArr[0] = ThemeUtils.f16703b;
                    iArr2[0] = ThemeUtils.m5196b(context, R.attr.colorSwitchThumbNormal);
                    iArr[1] = ThemeUtils.f16706e;
                    iArr2[1] = ThemeUtils.m5195c(context, R.attr.colorControlActivated);
                    iArr[2] = ThemeUtils.f16707f;
                    iArr2[2] = ThemeUtils.m5195c(context, R.attr.colorSwitchThumbNormal);
                } else {
                    iArr[0] = ThemeUtils.f16703b;
                    iArr2[0] = d.getColorForState(iArr[0], 0);
                    iArr[1] = ThemeUtils.f16706e;
                    iArr2[1] = ThemeUtils.m5195c(context, R.attr.colorControlActivated);
                    iArr[2] = ThemeUtils.f16707f;
                    iArr2[2] = d.getDefaultColor();
                }
                return new ColorStateList(iArr, iArr2);
            } else if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return m5186b(context, ThemeUtils.m5195c(context, R.attr.colorButtonNormal));
            } else {
                if (i == R.drawable.abc_btn_borderless_material) {
                    return m5186b(context, 0);
                }
                if (i == R.drawable.abc_btn_colored_material) {
                    return m5186b(context, ThemeUtils.m5195c(context, R.attr.colorAccent));
                }
                if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                    ThreadLocal<TypedValue> threadLocal3 = AppCompatResources.f12326a;
                    return context.getColorStateList(R.color.abc_tint_spinner);
                } else if (m5187a(this.f16713b, i)) {
                    return ThemeUtils.m5194d(context, R.attr.colorControlNormal);
                } else {
                    if (m5187a(this.f16716e, i)) {
                        ThreadLocal<TypedValue> threadLocal4 = AppCompatResources.f12326a;
                        return context.getColorStateList(R.color.abc_tint_default);
                    } else if (m5187a(this.f16717f, i)) {
                        ThreadLocal<TypedValue> threadLocal5 = AppCompatResources.f12326a;
                        return context.getColorStateList(R.color.abc_tint_btn_checkable);
                    } else if (i != R.drawable.abc_seekbar_thumb_material) {
                        return null;
                    } else {
                        ThreadLocal<TypedValue> threadLocal6 = AppCompatResources.f12326a;
                        return context.getColorStateList(R.color.abc_tint_seek_thumb);
                    }
                }
            }
        }

        /* renamed from: e */
        public final void m5183e(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (DrawableUtils.m5083a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = AppCompatDrawableManager.f16709b;
            }
            drawable.setColorFilter(AppCompatDrawableManager.m5191c(i, mode));
        }
    }

    /* renamed from: a */
    public static synchronized AppCompatDrawableManager m5193a() {
        AppCompatDrawableManager gVar;
        synchronized (AppCompatDrawableManager.class) {
            if (f16710c == null) {
                m5189e();
            }
            gVar = f16710c;
        }
        return gVar;
    }

    /* renamed from: c */
    public static synchronized PorterDuffColorFilter m5191c(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter g;
        synchronized (AppCompatDrawableManager.class) {
            g = ResourceManagerInternal.m5238g(i, mode);
        }
        return g;
    }

    /* renamed from: e */
    public static synchronized void m5189e() {
        synchronized (AppCompatDrawableManager.class) {
            if (f16710c == null) {
                AppCompatDrawableManager gVar = new AppCompatDrawableManager();
                f16710c = gVar;
                gVar.f16711a = ResourceManagerInternal.m5242c();
                ResourceManagerInternal a0Var = f16710c.f16711a;
                C4238a aVar = new C4238a();
                synchronized (a0Var) {
                    a0Var.f16641g = aVar;
                }
            }
        }
    }

    /* renamed from: f */
    public static void m5188f(Drawable drawable, TintInfo i0Var, int[] iArr) {
        PorterDuff.Mode mode = ResourceManagerInternal.f16632h;
        if (!DrawableUtils.m5083a(drawable) || drawable.mutate() == drawable) {
            boolean z = i0Var.f16725d;
            if (z || i0Var.f16724c) {
                PorterDuffColorFilter porterDuffColorFilter = null;
                ColorStateList colorStateList = z ? i0Var.f16722a : null;
                PorterDuff.Mode mode2 = i0Var.f16724c ? i0Var.f16723b : ResourceManagerInternal.f16632h;
                if (!(colorStateList == null || mode2 == null)) {
                    porterDuffColorFilter = ResourceManagerInternal.m5238g(colorStateList.getColorForState(iArr, 0), mode2);
                }
                drawable.setColorFilter(porterDuffColorFilter);
                return;
            }
            drawable.clearColorFilter();
            return;
        }
        Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
    }

    /* renamed from: b */
    public synchronized Drawable m5192b(Context context, int i) {
        return this.f16711a.m5240e(context, i);
    }

    /* renamed from: d */
    public synchronized ColorStateList m5190d(Context context, int i) {
        return this.f16711a.m5237h(context, i);
    }
}

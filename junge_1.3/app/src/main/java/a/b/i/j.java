package a.b.i;

import a.b.i.n0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: b  reason: collision with root package name */
    public static final PorterDuff.Mode f380b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c  reason: collision with root package name */
    public static j f381c;

    /* renamed from: a  reason: collision with root package name */
    public n0 f382a;

    /* loaded from: classes.dex */
    public static class a implements n0.e {

        /* renamed from: a  reason: collision with root package name */
        public final int[] f383a = {R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};

        /* renamed from: b  reason: collision with root package name */
        public final int[] f384b = {R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* renamed from: c  reason: collision with root package name */
        public final int[] f385c = {R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl_dark, R.drawable.abc_text_select_handle_middle_mtrl_dark, R.drawable.abc_text_select_handle_right_mtrl_dark, R.drawable.abc_text_select_handle_left_mtrl_light, R.drawable.abc_text_select_handle_middle_mtrl_light, R.drawable.abc_text_select_handle_right_mtrl_light};

        /* renamed from: d  reason: collision with root package name */
        public final int[] f386d = {R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};

        /* renamed from: e  reason: collision with root package name */
        public final int[] f387e = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};

        /* renamed from: f  reason: collision with root package name */
        public final int[] f388f = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};

        public final boolean a(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        public final ColorStateList b(Context context, int i) {
            int b2 = s0.b(context, R.attr.colorControlHighlight);
            return new ColorStateList(new int[][]{s0.f450b, s0.f452d, s0.f451c, s0.f454f}, new int[]{s0.a(context, R.attr.colorButtonNormal), a.h.d.a.a(b2, i), a.h.d.a.a(b2, i), i});
        }

        public ColorStateList c(Context context, int i) {
            if (i == R.drawable.abc_edit_text_material) {
                return a.b.d.a.a.a(context, R.color.abc_tint_edittext);
            }
            if (i == R.drawable.abc_switch_track_mtrl_alpha) {
                return a.b.d.a.a.a(context, R.color.abc_tint_switch_track);
            }
            if (i == R.drawable.abc_switch_thumb_material) {
                int[][] iArr = new int[3];
                int[] iArr2 = new int[3];
                ColorStateList c2 = s0.c(context, R.attr.colorSwitchThumbNormal);
                if (c2 == null || !c2.isStateful()) {
                    iArr[0] = s0.f450b;
                    iArr2[0] = s0.a(context, R.attr.colorSwitchThumbNormal);
                    iArr[1] = s0.f453e;
                    iArr2[1] = s0.b(context, R.attr.colorControlActivated);
                    iArr[2] = s0.f454f;
                    iArr2[2] = s0.b(context, R.attr.colorSwitchThumbNormal);
                } else {
                    iArr[0] = s0.f450b;
                    iArr2[0] = c2.getColorForState(iArr[0], 0);
                    iArr[1] = s0.f453e;
                    iArr2[1] = s0.b(context, R.attr.colorControlActivated);
                    iArr[2] = s0.f454f;
                    iArr2[2] = c2.getDefaultColor();
                }
                return new ColorStateList(iArr, iArr2);
            } else if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return b(context, s0.b(context, R.attr.colorButtonNormal));
            } else {
                if (i == R.drawable.abc_btn_borderless_material) {
                    return b(context, 0);
                }
                if (i == R.drawable.abc_btn_colored_material) {
                    return b(context, s0.b(context, R.attr.colorAccent));
                }
                if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                    return a.b.d.a.a.a(context, R.color.abc_tint_spinner);
                }
                if (a(this.f384b, i)) {
                    return s0.c(context, R.attr.colorControlNormal);
                }
                if (a(this.f387e, i)) {
                    return a.b.d.a.a.a(context, R.color.abc_tint_default);
                }
                if (a(this.f388f, i)) {
                    return a.b.d.a.a.a(context, R.color.abc_tint_btn_checkable);
                }
                if (i == R.drawable.abc_seekbar_thumb_material) {
                    return a.b.d.a.a.a(context, R.color.abc_tint_seek_thumb);
                }
                return null;
            }
        }

        public final void d(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (e0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = j.f380b;
            }
            drawable.setColorFilter(j.c(i, mode));
        }
    }

    public static synchronized j a() {
        j jVar;
        synchronized (j.class) {
            if (f381c == null) {
                e();
            }
            jVar = f381c;
        }
        return jVar;
    }

    public static synchronized PorterDuffColorFilter c(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter h;
        synchronized (j.class) {
            h = n0.h(i, mode);
        }
        return h;
    }

    public static synchronized void e() {
        synchronized (j.class) {
            if (f381c == null) {
                j jVar = new j();
                f381c = jVar;
                jVar.f382a = n0.d();
                n0 n0Var = f381c.f382a;
                a aVar = new a();
                synchronized (n0Var) {
                    n0Var.f417g = aVar;
                }
            }
        }
    }

    public static void f(Drawable drawable, v0 v0Var, int[] iArr) {
        PorterDuff.Mode mode = n0.h;
        if (!e0.a(drawable) || drawable.mutate() == drawable) {
            boolean z = v0Var.f467d;
            if (z || v0Var.f466c) {
                PorterDuffColorFilter porterDuffColorFilter = null;
                ColorStateList colorStateList = z ? v0Var.f464a : null;
                PorterDuff.Mode mode2 = v0Var.f466c ? v0Var.f465b : n0.h;
                if (!(colorStateList == null || mode2 == null)) {
                    porterDuffColorFilter = n0.h(colorStateList.getColorForState(iArr, 0), mode2);
                }
                drawable.setColorFilter(porterDuffColorFilter);
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
                return;
            }
            return;
        }
        Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
    }

    public synchronized Drawable b(Context context, int i) {
        return this.f382a.f(context, i);
    }

    public synchronized ColorStateList d(Context context, int i) {
        return this.f382a.i(context, i);
    }
}

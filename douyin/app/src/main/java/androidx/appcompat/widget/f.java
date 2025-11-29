package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.widget.v;
import androidx.core.graphics.d;

/* compiled from: AppCompatDrawableManager.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b  reason: collision with root package name */
    private static final String f238b = "AppCompatDrawableManag";

    /* renamed from: c  reason: collision with root package name */
    private static final boolean f239c = false;

    /* renamed from: d  reason: collision with root package name */
    private static final PorterDuff.Mode f240d = PorterDuff.Mode.SRC_IN;
    private static f e;

    /* renamed from: a  reason: collision with root package name */
    private v f241a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AppCompatDrawableManager.java */
    /* loaded from: classes.dex */
    public class a implements v.e {

        /* renamed from: a  reason: collision with root package name */
        private final int[] f242a = {R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};

        /* renamed from: b  reason: collision with root package name */
        private final int[] f243b = {R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* renamed from: c  reason: collision with root package name */
        private final int[] f244c = {R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl_dark, R.drawable.abc_text_select_handle_middle_mtrl_dark, R.drawable.abc_text_select_handle_right_mtrl_dark, R.drawable.abc_text_select_handle_left_mtrl_light, R.drawable.abc_text_select_handle_middle_mtrl_light, R.drawable.abc_text_select_handle_right_mtrl_light};

        /* renamed from: d  reason: collision with root package name */
        private final int[] f245d = {R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
        private final int[] e = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        private final int[] f = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};

        a() {
        }

        private ColorStateList a(@NonNull Context context) {
            return b(context, 0);
        }

        private ColorStateList b(@NonNull Context context) {
            return b(context, a0.b(context, R.attr.colorAccent));
        }

        private ColorStateList c(@NonNull Context context) {
            return b(context, a0.b(context, R.attr.colorButtonNormal));
        }

        private ColorStateList d(Context context) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList c2 = a0.c(context, R.attr.colorSwitchThumbNormal);
            if (c2 == null || !c2.isStateful()) {
                iArr[0] = a0.f205c;
                iArr2[0] = a0.a(context, R.attr.colorSwitchThumbNormal);
                iArr[1] = a0.g;
                iArr2[1] = a0.b(context, R.attr.colorControlActivated);
                iArr[2] = a0.j;
                iArr2[2] = a0.b(context, R.attr.colorSwitchThumbNormal);
            } else {
                iArr[0] = a0.f205c;
                iArr2[0] = c2.getColorForState(iArr[0], 0);
                iArr[1] = a0.g;
                iArr2[1] = a0.b(context, R.attr.colorControlActivated);
                iArr[2] = a0.j;
                iArr2[2] = c2.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        @Override // androidx.appcompat.widget.v.e
        public Drawable a(@NonNull v vVar, @NonNull Context context, int i) {
            if (i == R.drawable.abc_cab_background_top_material) {
                return new LayerDrawable(new Drawable[]{vVar.a(context, R.drawable.abc_cab_background_internal_bg), vVar.a(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            }
            return null;
        }

        private ColorStateList b(@NonNull Context context, @ColorInt int i) {
            int b2 = a0.b(context, R.attr.colorControlHighlight);
            return new ColorStateList(new int[][]{a0.f205c, a0.f, a0.f206d, a0.j}, new int[]{a0.a(context, R.attr.colorButtonNormal), d.c(b2, i), d.c(b2, i), i});
        }

        private void a(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (p.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = f.f240d;
            }
            drawable.setColorFilter(f.a(i, mode));
        }

        private boolean a(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.appcompat.widget.v.e
        public ColorStateList a(@NonNull Context context, int i) {
            if (i == R.drawable.abc_edit_text_material) {
                return androidx.appcompat.a.a.a.b(context, R.color.abc_tint_edittext);
            }
            if (i == R.drawable.abc_switch_track_mtrl_alpha) {
                return androidx.appcompat.a.a.a.b(context, R.color.abc_tint_switch_track);
            }
            if (i == R.drawable.abc_switch_thumb_material) {
                return d(context);
            }
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return c(context);
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return a(context);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return b(context);
            }
            if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
                return androidx.appcompat.a.a.a.b(context, R.color.abc_tint_spinner);
            }
            if (a(this.f243b, i)) {
                return a0.c(context, R.attr.colorControlNormal);
            }
            if (a(this.e, i)) {
                return androidx.appcompat.a.a.a.b(context, R.color.abc_tint_default);
            }
            if (a(this.f, i)) {
                return androidx.appcompat.a.a.a.b(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return androidx.appcompat.a.a.a.b(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.v.e
        public boolean b(@NonNull Context context, int i, @NonNull Drawable drawable) {
            if (i == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                a(layerDrawable.findDrawableByLayerId(16908288), a0.b(context, R.attr.colorControlNormal), f.f240d);
                a(layerDrawable.findDrawableByLayerId(16908303), a0.b(context, R.attr.colorControlNormal), f.f240d);
                a(layerDrawable.findDrawableByLayerId(16908301), a0.b(context, R.attr.colorControlActivated), f.f240d);
                return true;
            } else if (i != R.drawable.abc_ratingbar_material && i != R.drawable.abc_ratingbar_indicator_material && i != R.drawable.abc_ratingbar_small_material) {
                return false;
            } else {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                a(layerDrawable2.findDrawableByLayerId(16908288), a0.a(context, R.attr.colorControlNormal), f.f240d);
                a(layerDrawable2.findDrawableByLayerId(16908303), a0.b(context, R.attr.colorControlActivated), f.f240d);
                a(layerDrawable2.findDrawableByLayerId(16908301), a0.b(context, R.attr.colorControlActivated), f.f240d);
                return true;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0066 A[RETURN] */
        @Override // androidx.appcompat.widget.v.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean a(@androidx.annotation.NonNull android.content.Context r7, int r8, @androidx.annotation.NonNull android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.f.a()
                int[] r1 = r6.f242a
                boolean r1 = r6.a(r1, r8)
                r2 = 16842801(0x1010031, float:2.3693695E-38)
                r3 = -1
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L_0x0018
                int r2 = androidx.appcompat.R.attr.colorControlNormal
            L_0x0014:
                r1 = r0
                r8 = 1
                r0 = -1
                goto L_0x0049
            L_0x0018:
                int[] r1 = r6.f244c
                boolean r1 = r6.a(r1, r8)
                if (r1 == 0) goto L_0x0023
                int r2 = androidx.appcompat.R.attr.colorControlActivated
                goto L_0x0014
            L_0x0023:
                int[] r1 = r6.f245d
                boolean r1 = r6.a(r1, r8)
                if (r1 == 0) goto L_0x002e
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
                goto L_0x0014
            L_0x002e:
                int r1 = androidx.appcompat.R.drawable.abc_list_divider_mtrl_alpha
                if (r8 != r1) goto L_0x0040
                r2 = 16842800(0x1010030, float:2.3693693E-38)
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                r1 = r0
                r0 = r8
                r8 = 1
                goto L_0x0049
            L_0x0040:
                int r1 = androidx.appcompat.R.drawable.abc_dialog_material_background
                if (r8 != r1) goto L_0x0045
                goto L_0x0014
            L_0x0045:
                r1 = r0
                r8 = 0
                r0 = -1
                r2 = 0
            L_0x0049:
                if (r8 == 0) goto L_0x0066
                boolean r8 = androidx.appcompat.widget.p.a(r9)
                if (r8 == 0) goto L_0x0055
                android.graphics.drawable.Drawable r9 = r9.mutate()
            L_0x0055:
                int r7 = androidx.appcompat.widget.a0.b(r7, r2)
                android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.f.a(r7, r1)
                r9.setColorFilter(r7)
                if (r0 == r3) goto L_0x0065
                r9.setAlpha(r0)
            L_0x0065:
                return r5
            L_0x0066:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.f.a.a(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // androidx.appcompat.widget.v.e
        public PorterDuff.Mode a(int i) {
            if (i == R.drawable.abc_switch_thumb_material) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }
    }

    public static synchronized f b() {
        f fVar;
        synchronized (f.class) {
            if (e == null) {
                c();
            }
            fVar = e;
        }
        return fVar;
    }

    public static synchronized void c() {
        synchronized (f.class) {
            if (e == null) {
                e = new f();
                e.f241a = v.a();
                e.f241a.a(new a());
            }
        }
    }

    public synchronized Drawable a(@NonNull Context context, @DrawableRes int i) {
        return this.f241a.a(context, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized Drawable a(@NonNull Context context, @DrawableRes int i, boolean z) {
        return this.f241a.a(context, i, z);
    }

    public synchronized void a(@NonNull Context context) {
        this.f241a.a(context);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized ColorStateList b(@NonNull Context context, @DrawableRes int i) {
        return this.f241a.b(context, i);
    }

    synchronized Drawable a(@NonNull Context context, @NonNull k0 k0Var, @DrawableRes int i) {
        return this.f241a.a(context, k0Var, i);
    }

    boolean a(@NonNull Context context, @DrawableRes int i, @NonNull Drawable drawable) {
        return this.f241a.a(context, i, drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Drawable drawable, d0 d0Var, int[] iArr) {
        v.a(drawable, d0Var, iArr);
    }

    public static synchronized PorterDuffColorFilter a(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter a2;
        synchronized (f.class) {
            a2 = v.a(i, mode);
        }
        return a2;
    }
}

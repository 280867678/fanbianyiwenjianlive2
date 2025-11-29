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
import androidx.appcompat.C0060R;
import androidx.appcompat.p009a.p010a.AppCompatResources;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.core.graphics.ColorUtils;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.widget.f */
/* loaded from: classes.dex */
public final class AppCompatDrawableManager {

    /* renamed from: a */
    private static final String f1576a = "AppCompatDrawableManag";

    /* renamed from: b */
    private static final boolean f1577b = false;

    /* renamed from: c */
    private static final PorterDuff.Mode f1578c = PorterDuff.Mode.SRC_IN;

    /* renamed from: d */
    private static AppCompatDrawableManager f1579d;

    /* renamed from: e */
    private ResourceManagerInternal f1580e;

    /* renamed from: a */
    public static synchronized void m42612a() {
        synchronized (AppCompatDrawableManager.class) {
            if (f1579d == null) {
                f1579d = new AppCompatDrawableManager();
                f1579d.f1580e = ResourceManagerInternal.m42388a();
                f1579d.f1580e.m42372a(new ResourceManagerInternal.AbstractC0273e() { // from class: androidx.appcompat.widget.f.1

                    /* renamed from: a */
                    private final int[] f1581a = {C0060R.C0061drawable.abc_textfield_search_default_mtrl_alpha, C0060R.C0061drawable.abc_textfield_default_mtrl_alpha, C0060R.C0061drawable.abc_ab_share_pack_mtrl_alpha};

                    /* renamed from: b */
                    private final int[] f1582b = {C0060R.C0061drawable.abc_ic_commit_search_api_mtrl_alpha, C0060R.C0061drawable.abc_seekbar_tick_mark_material, C0060R.C0061drawable.abc_ic_menu_share_mtrl_alpha, C0060R.C0061drawable.abc_ic_menu_copy_mtrl_am_alpha, C0060R.C0061drawable.abc_ic_menu_cut_mtrl_alpha, C0060R.C0061drawable.abc_ic_menu_selectall_mtrl_alpha, C0060R.C0061drawable.abc_ic_menu_paste_mtrl_am_alpha};

                    /* renamed from: c */
                    private final int[] f1583c = {C0060R.C0061drawable.abc_textfield_activated_mtrl_alpha, C0060R.C0061drawable.abc_textfield_search_activated_mtrl_alpha, C0060R.C0061drawable.abc_cab_background_top_mtrl_alpha, C0060R.C0061drawable.abc_text_cursor_material, C0060R.C0061drawable.abc_text_select_handle_left_mtrl_dark, C0060R.C0061drawable.abc_text_select_handle_middle_mtrl_dark, C0060R.C0061drawable.abc_text_select_handle_right_mtrl_dark, C0060R.C0061drawable.abc_text_select_handle_left_mtrl_light, C0060R.C0061drawable.abc_text_select_handle_middle_mtrl_light, C0060R.C0061drawable.abc_text_select_handle_right_mtrl_light};

                    /* renamed from: d */
                    private final int[] f1584d = {C0060R.C0061drawable.abc_popup_background_mtrl_mult, C0060R.C0061drawable.abc_cab_background_internal_bg, C0060R.C0061drawable.abc_menu_hardkey_panel_mtrl_mult};

                    /* renamed from: e */
                    private final int[] f1585e = {C0060R.C0061drawable.abc_tab_indicator_material, C0060R.C0061drawable.abc_textfield_search_material};

                    /* renamed from: f */
                    private final int[] f1586f = {C0060R.C0061drawable.abc_btn_check_material, C0060R.C0061drawable.abc_btn_radio_material, C0060R.C0061drawable.abc_btn_check_material_anim, C0060R.C0061drawable.abc_btn_radio_material_anim};

                    /* renamed from: a */
                    private ColorStateList m42601a(@NonNull Context context) {
                        return m42597b(context, ThemeUtils.m42732a(context, C0060R.attr.colorButtonNormal));
                    }

                    /* renamed from: b */
                    private ColorStateList m42598b(@NonNull Context context) {
                        return m42597b(context, 0);
                    }

                    /* renamed from: c */
                    private ColorStateList m42596c(@NonNull Context context) {
                        return m42597b(context, ThemeUtils.m42732a(context, C0060R.attr.colorAccent));
                    }

                    /* renamed from: b */
                    private ColorStateList m42597b(@NonNull Context context, @ColorInt int i) {
                        int a = ThemeUtils.m42732a(context, C0060R.attr.colorControlHighlight);
                        return new ColorStateList(new int[][]{ThemeUtils.f1445a, ThemeUtils.f1448d, ThemeUtils.f1446b, ThemeUtils.f1452h}, new int[]{ThemeUtils.m42728c(context, C0060R.attr.colorButtonNormal), ColorUtils.m39549a(a, i), ColorUtils.m39549a(a, i), i});
                    }

                    /* renamed from: d */
                    private ColorStateList m42595d(Context context) {
                        int[][] iArr = new int[3];
                        int[] iArr2 = new int[3];
                        ColorStateList b = ThemeUtils.m42729b(context, C0060R.attr.colorSwitchThumbNormal);
                        if (b == null || !b.isStateful()) {
                            iArr[0] = ThemeUtils.f1445a;
                            iArr2[0] = ThemeUtils.m42728c(context, C0060R.attr.colorSwitchThumbNormal);
                            iArr[1] = ThemeUtils.f1449e;
                            iArr2[1] = ThemeUtils.m42732a(context, C0060R.attr.colorControlActivated);
                            iArr[2] = ThemeUtils.f1452h;
                            iArr2[2] = ThemeUtils.m42732a(context, C0060R.attr.colorSwitchThumbNormal);
                        } else {
                            iArr[0] = ThemeUtils.f1445a;
                            iArr2[0] = b.getColorForState(iArr[0], 0);
                            iArr[1] = ThemeUtils.f1449e;
                            iArr2[1] = ThemeUtils.m42732a(context, C0060R.attr.colorControlActivated);
                            iArr[2] = ThemeUtils.f1452h;
                            iArr2[2] = b.getDefaultColor();
                        }
                        return new ColorStateList(iArr, iArr2);
                    }

                    @Override // androidx.appcompat.widget.ResourceManagerInternal.AbstractC0273e
                    /* renamed from: a */
                    public Drawable mo42358a(@NonNull ResourceManagerInternal vVar, @NonNull Context context, int i) {
                        if (i == C0060R.C0061drawable.abc_cab_background_top_material) {
                            return new LayerDrawable(new Drawable[]{vVar.m42384a(context, C0060R.C0061drawable.abc_cab_background_internal_bg), vVar.m42384a(context, C0060R.C0061drawable.abc_cab_background_top_mtrl_alpha)});
                        }
                        return null;
                    }

                    /* renamed from: a */
                    private void m42600a(Drawable drawable, int i, PorterDuff.Mode mode) {
                        if (DrawableUtils.m42431c(drawable)) {
                            drawable = drawable.mutate();
                        }
                        if (mode == null) {
                            mode = AppCompatDrawableManager.f1578c;
                        }
                        drawable.setColorFilter(AppCompatDrawableManager.m42611a(i, mode));
                    }

                    @Override // androidx.appcompat.widget.ResourceManagerInternal.AbstractC0273e
                    /* renamed from: a */
                    public boolean mo42359a(@NonNull Context context, int i, @NonNull Drawable drawable) {
                        if (i == C0060R.C0061drawable.abc_seekbar_track_material) {
                            LayerDrawable layerDrawable = (LayerDrawable) drawable;
                            m42600a(layerDrawable.findDrawableByLayerId(16908288), ThemeUtils.m42732a(context, C0060R.attr.colorControlNormal), AppCompatDrawableManager.f1578c);
                            m42600a(layerDrawable.findDrawableByLayerId(16908303), ThemeUtils.m42732a(context, C0060R.attr.colorControlNormal), AppCompatDrawableManager.f1578c);
                            m42600a(layerDrawable.findDrawableByLayerId(16908301), ThemeUtils.m42732a(context, C0060R.attr.colorControlActivated), AppCompatDrawableManager.f1578c);
                            return true;
                        } else if (i != C0060R.C0061drawable.abc_ratingbar_material && i != C0060R.C0061drawable.abc_ratingbar_indicator_material && i != C0060R.C0061drawable.abc_ratingbar_small_material) {
                            return false;
                        } else {
                            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                            m42600a(layerDrawable2.findDrawableByLayerId(16908288), ThemeUtils.m42728c(context, C0060R.attr.colorControlNormal), AppCompatDrawableManager.f1578c);
                            m42600a(layerDrawable2.findDrawableByLayerId(16908303), ThemeUtils.m42732a(context, C0060R.attr.colorControlActivated), AppCompatDrawableManager.f1578c);
                            m42600a(layerDrawable2.findDrawableByLayerId(16908301), ThemeUtils.m42732a(context, C0060R.attr.colorControlActivated), AppCompatDrawableManager.f1578c);
                            return true;
                        }
                    }

                    /* renamed from: a */
                    private boolean m42599a(int[] iArr, int i) {
                        for (int i2 : iArr) {
                            if (i2 == i) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // androidx.appcompat.widget.ResourceManagerInternal.AbstractC0273e
                    /* renamed from: a */
                    public ColorStateList mo42360a(@NonNull Context context, int i) {
                        if (i == C0060R.C0061drawable.abc_edit_text_material) {
                            return AppCompatResources.m43836a(context, C0060R.color.abc_tint_edittext);
                        }
                        if (i == C0060R.C0061drawable.abc_switch_track_mtrl_alpha) {
                            return AppCompatResources.m43836a(context, C0060R.color.abc_tint_switch_track);
                        }
                        if (i == C0060R.C0061drawable.abc_switch_thumb_material) {
                            return m42595d(context);
                        }
                        if (i == C0060R.C0061drawable.abc_btn_default_mtrl_shape) {
                            return m42601a(context);
                        }
                        if (i == C0060R.C0061drawable.abc_btn_borderless_material) {
                            return m42598b(context);
                        }
                        if (i == C0060R.C0061drawable.abc_btn_colored_material) {
                            return m42596c(context);
                        }
                        if (i == C0060R.C0061drawable.abc_spinner_mtrl_am_alpha || i == C0060R.C0061drawable.abc_spinner_textfield_background_material) {
                            return AppCompatResources.m43836a(context, C0060R.color.abc_tint_spinner);
                        }
                        if (m42599a(this.f1582b, i)) {
                            return ThemeUtils.m42729b(context, C0060R.attr.colorControlNormal);
                        }
                        if (m42599a(this.f1585e, i)) {
                            return AppCompatResources.m43836a(context, C0060R.color.abc_tint_default);
                        }
                        if (m42599a(this.f1586f, i)) {
                            return AppCompatResources.m43836a(context, C0060R.color.abc_tint_btn_checkable);
                        }
                        if (i == C0060R.C0061drawable.abc_seekbar_thumb_material) {
                            return AppCompatResources.m43836a(context, C0060R.color.abc_tint_seek_thumb);
                        }
                        return null;
                    }

                    @Override // androidx.appcompat.widget.ResourceManagerInternal.AbstractC0273e
                    /* renamed from: b */
                    public boolean mo42357b(@NonNull Context context, int i, @NonNull Drawable drawable) {
                        boolean z;
                        PorterDuff.Mode mode;
                        int i2;
                        PorterDuff.Mode mode2 = AppCompatDrawableManager.f1578c;
                        int i3 = 16842801;
                        if (m42599a(this.f1581a, i)) {
                            i3 = C0060R.attr.colorControlNormal;
                            mode = mode2;
                            z = true;
                            i2 = -1;
                        } else if (m42599a(this.f1583c, i)) {
                            i3 = C0060R.attr.colorControlActivated;
                            mode = mode2;
                            z = true;
                            i2 = -1;
                        } else if (m42599a(this.f1584d, i)) {
                            mode = PorterDuff.Mode.MULTIPLY;
                            z = true;
                            i2 = -1;
                        } else if (i == C0060R.C0061drawable.abc_list_divider_mtrl_alpha) {
                            i3 = 16842800;
                            mode = mode2;
                            i2 = Math.round(40.8f);
                            z = true;
                        } else if (i == C0060R.C0061drawable.abc_dialog_material_background) {
                            mode = mode2;
                            z = true;
                            i2 = -1;
                        } else {
                            mode = mode2;
                            z = false;
                            i2 = -1;
                            i3 = 0;
                        }
                        if (!z) {
                            return false;
                        }
                        if (DrawableUtils.m42431c(drawable)) {
                            drawable = drawable.mutate();
                        }
                        drawable.setColorFilter(AppCompatDrawableManager.m42611a(ThemeUtils.m42732a(context, i3), mode));
                        if (i2 != -1) {
                            drawable.setAlpha(i2);
                        }
                        return true;
                    }

                    @Override // androidx.appcompat.widget.ResourceManagerInternal.AbstractC0273e
                    /* renamed from: a */
                    public PorterDuff.Mode mo42361a(int i) {
                        if (i == C0060R.C0061drawable.abc_switch_thumb_material) {
                            return PorterDuff.Mode.MULTIPLY;
                        }
                        return null;
                    }
                });
            }
        }
    }

    /* renamed from: b */
    public static synchronized AppCompatDrawableManager m42604b() {
        AppCompatDrawableManager fVar;
        synchronized (AppCompatDrawableManager.class) {
            if (f1579d == null) {
                m42612a();
            }
            fVar = f1579d;
        }
        return fVar;
    }

    /* renamed from: a */
    public synchronized Drawable m42609a(@NonNull Context context, @DrawableRes int i) {
        return this.f1580e.m42384a(context, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized Drawable m42607a(@NonNull Context context, @DrawableRes int i, boolean z) {
        return this.f1580e.m42381a(context, i, z);
    }

    /* renamed from: a */
    public synchronized void m42610a(@NonNull Context context) {
        this.f1580e.m42385a(context);
    }

    /* renamed from: a */
    synchronized Drawable m42606a(@NonNull Context context, @NonNull VectorEnabledTintResources akVar, @DrawableRes int i) {
        return this.f1580e.m42377a(context, akVar, i);
    }

    /* renamed from: a */
    boolean m42608a(@NonNull Context context, @DrawableRes int i, @NonNull Drawable drawable) {
        return this.f1580e.m42382a(context, i, drawable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized ColorStateList m42603b(@NonNull Context context, @DrawableRes int i) {
        return this.f1580e.m42368b(context, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m42605a(Drawable drawable, TintInfo adVar, int[] iArr) {
        ResourceManagerInternal.m42374a(drawable, adVar, iArr);
    }

    /* renamed from: a */
    public static synchronized PorterDuffColorFilter m42611a(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter a;
        synchronized (AppCompatDrawableManager.class) {
            a = ResourceManagerInternal.m42386a(i, mode);
        }
        return a;
    }
}

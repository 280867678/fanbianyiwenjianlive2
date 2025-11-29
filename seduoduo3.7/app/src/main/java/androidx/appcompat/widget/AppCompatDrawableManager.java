package androidx.appcompat.widget;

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
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.appcompat.C0072R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.ResourceManagerInternal;
import androidx.core.graphics.ColorUtils;

/* loaded from: classes.dex */
public final class AppCompatDrawableManager {

    /* renamed from: a */
    public static final PorterDuff.Mode f961a = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    public static AppCompatDrawableManager f962b;

    /* renamed from: c */
    public ResourceManagerInternal f963c;

    /* renamed from: b */
    public static synchronized AppCompatDrawableManager m42055b() {
        AppCompatDrawableManager appCompatDrawableManager;
        synchronized (AppCompatDrawableManager.class) {
            if (f962b == null) {
                m42053c();
            }
            appCompatDrawableManager = f962b;
        }
        return appCompatDrawableManager;
    }

    /* renamed from: c */
    public static synchronized void m42053c() {
        synchronized (AppCompatDrawableManager.class) {
            if (f962b == null) {
                f962b = new AppCompatDrawableManager();
                f962b.f963c = ResourceManagerInternal.m41828a();
                f962b.f963c.m41812a(new ResourceManagerInternal.ResourceManagerHooks() { // from class: androidx.appcompat.widget.AppCompatDrawableManager.1

                    /* renamed from: a */
                    public final int[] f964a = {C0072R.C0075drawable.abc_textfield_search_default_mtrl_alpha, C0072R.C0075drawable.abc_textfield_default_mtrl_alpha, C0072R.C0075drawable.abc_ab_share_pack_mtrl_alpha};

                    /* renamed from: b */
                    public final int[] f965b = {C0072R.C0075drawable.abc_ic_commit_search_api_mtrl_alpha, C0072R.C0075drawable.abc_seekbar_tick_mark_material, C0072R.C0075drawable.abc_ic_menu_share_mtrl_alpha, C0072R.C0075drawable.abc_ic_menu_copy_mtrl_am_alpha, C0072R.C0075drawable.abc_ic_menu_cut_mtrl_alpha, C0072R.C0075drawable.abc_ic_menu_selectall_mtrl_alpha, C0072R.C0075drawable.abc_ic_menu_paste_mtrl_am_alpha};

                    /* renamed from: c */
                    public final int[] f966c = {C0072R.C0075drawable.abc_textfield_activated_mtrl_alpha, C0072R.C0075drawable.abc_textfield_search_activated_mtrl_alpha, C0072R.C0075drawable.abc_cab_background_top_mtrl_alpha, C0072R.C0075drawable.abc_text_cursor_material, C0072R.C0075drawable.abc_text_select_handle_left_mtrl, C0072R.C0075drawable.abc_text_select_handle_middle_mtrl, C0072R.C0075drawable.abc_text_select_handle_right_mtrl};

                    /* renamed from: d */
                    public final int[] f967d = {C0072R.C0075drawable.abc_popup_background_mtrl_mult, C0072R.C0075drawable.abc_cab_background_internal_bg, C0072R.C0075drawable.abc_menu_hardkey_panel_mtrl_mult};

                    /* renamed from: e */
                    public final int[] f968e = {C0072R.C0075drawable.abc_tab_indicator_material, C0072R.C0075drawable.abc_textfield_search_material};

                    /* renamed from: f */
                    public final int[] f969f = {C0072R.C0075drawable.abc_btn_check_material, C0072R.C0075drawable.abc_btn_radio_material, C0072R.C0075drawable.abc_btn_check_material_anim, C0072R.C0075drawable.abc_btn_radio_material_anim};

                    /* renamed from: a */
                    public final ColorStateList m42052a(@NonNull Context context) {
                        return m42048b(context, 0);
                    }

                    /* renamed from: b */
                    public final ColorStateList m42049b(@NonNull Context context) {
                        return m42048b(context, ThemeUtils.m41692b(context, C0072R.attr.colorAccent));
                    }

                    /* renamed from: c */
                    public final ColorStateList m42046c(@NonNull Context context) {
                        return m42048b(context, ThemeUtils.m41692b(context, C0072R.attr.colorButtonNormal));
                    }

                    /* renamed from: d */
                    public final ColorStateList m42045d(Context context) {
                        int[][] iArr = new int[3];
                        int[] iArr2 = new int[3];
                        ColorStateList c = ThemeUtils.m41691c(context, C0072R.attr.colorSwitchThumbNormal);
                        if (c == null || !c.isStateful()) {
                            iArr[0] = ThemeUtils.f1335b;
                            iArr2[0] = ThemeUtils.m41695a(context, C0072R.attr.colorSwitchThumbNormal);
                            iArr[1] = ThemeUtils.f1339f;
                            iArr2[1] = ThemeUtils.m41692b(context, C0072R.attr.colorControlActivated);
                            iArr[2] = ThemeUtils.f1342i;
                            iArr2[2] = ThemeUtils.m41692b(context, C0072R.attr.colorSwitchThumbNormal);
                        } else {
                            iArr[0] = ThemeUtils.f1335b;
                            iArr2[0] = c.getColorForState(iArr[0], 0);
                            iArr[1] = ThemeUtils.f1339f;
                            iArr2[1] = ThemeUtils.m41692b(context, C0072R.attr.colorControlActivated);
                            iArr[2] = ThemeUtils.f1342i;
                            iArr2[2] = c.getDefaultColor();
                        }
                        return new ColorStateList(iArr, iArr2);
                    }

                    @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                    /* renamed from: a */
                    public Drawable mo41798a(@NonNull ResourceManagerInternal resourceManagerInternal, @NonNull Context context, int i) {
                        if (i == C0072R.C0075drawable.abc_cab_background_top_material) {
                            return new LayerDrawable(new Drawable[]{resourceManagerInternal.m41808b(context, C0072R.C0075drawable.abc_cab_background_internal_bg), resourceManagerInternal.m41808b(context, C0072R.C0075drawable.abc_cab_background_top_mtrl_alpha)});
                        }
                        if (i == C0072R.C0075drawable.abc_ratingbar_material) {
                            return m42047b(resourceManagerInternal, context, C0072R.dimen.abc_star_big);
                        }
                        if (i == C0072R.C0075drawable.abc_ratingbar_indicator_material) {
                            return m42047b(resourceManagerInternal, context, C0072R.dimen.abc_star_medium);
                        }
                        if (i == C0072R.C0075drawable.abc_ratingbar_small_material) {
                            return m42047b(resourceManagerInternal, context, C0072R.dimen.abc_star_small);
                        }
                        return null;
                    }

                    /* renamed from: b */
                    public final ColorStateList m42048b(@NonNull Context context, @ColorInt int i) {
                        int b = ThemeUtils.m41692b(context, C0072R.attr.colorControlHighlight);
                        return new ColorStateList(new int[][]{ThemeUtils.f1335b, ThemeUtils.f1338e, ThemeUtils.f1336c, ThemeUtils.f1342i}, new int[]{ThemeUtils.m41695a(context, C0072R.attr.colorButtonNormal), ColorUtils.m40047b(b, i), ColorUtils.m40047b(b, i), i});
                    }

                    /* renamed from: a */
                    public final void m42051a(Drawable drawable, int i, PorterDuff.Mode mode) {
                        if (DrawableUtils.m41919a(drawable)) {
                            drawable = drawable.mutate();
                        }
                        if (mode == null) {
                            mode = AppCompatDrawableManager.f961a;
                        }
                        drawable.setColorFilter(AppCompatDrawableManager.m42060a(i, mode));
                    }

                    /* renamed from: a */
                    public final boolean m42050a(int[] iArr, int i) {
                        for (int i2 : iArr) {
                            if (i2 == i) {
                                return true;
                            }
                        }
                        return false;
                    }

                    /* renamed from: b */
                    public final LayerDrawable m42047b(@NonNull ResourceManagerInternal resourceManagerInternal, @NonNull Context context, @DimenRes int i) {
                        BitmapDrawable bitmapDrawable;
                        BitmapDrawable bitmapDrawable2;
                        BitmapDrawable bitmapDrawable3;
                        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
                        Drawable b = resourceManagerInternal.m41808b(context, C0072R.C0075drawable.abc_star_black_48dp);
                        Drawable b2 = resourceManagerInternal.m41808b(context, C0072R.C0075drawable.abc_star_half_black_48dp);
                        if ((b instanceof BitmapDrawable) && b.getIntrinsicWidth() == dimensionPixelSize && b.getIntrinsicHeight() == dimensionPixelSize) {
                            bitmapDrawable2 = (BitmapDrawable) b;
                            bitmapDrawable = new BitmapDrawable(bitmapDrawable2.getBitmap());
                        } else {
                            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                            Canvas canvas = new Canvas(createBitmap);
                            b.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                            b.draw(canvas);
                            bitmapDrawable2 = new BitmapDrawable(createBitmap);
                            bitmapDrawable = new BitmapDrawable(createBitmap);
                        }
                        bitmapDrawable.setTileModeX(Shader.TileMode.REPEAT);
                        if ((b2 instanceof BitmapDrawable) && b2.getIntrinsicWidth() == dimensionPixelSize && b2.getIntrinsicHeight() == dimensionPixelSize) {
                            bitmapDrawable3 = (BitmapDrawable) b2;
                        } else {
                            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                            Canvas canvas2 = new Canvas(createBitmap2);
                            b2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                            b2.draw(canvas2);
                            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
                        }
                        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable2, bitmapDrawable3, bitmapDrawable});
                        layerDrawable.setId(0, 16908288);
                        layerDrawable.setId(1, 16908303);
                        layerDrawable.setId(2, 16908301);
                        return layerDrawable;
                    }

                    @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                    /* renamed from: a */
                    public ColorStateList mo41800a(@NonNull Context context, int i) {
                        if (i == C0072R.C0075drawable.abc_edit_text_material) {
                            return AppCompatResources.m42476b(context, C0072R.C0074color.abc_tint_edittext);
                        }
                        if (i == C0072R.C0075drawable.abc_switch_track_mtrl_alpha) {
                            return AppCompatResources.m42476b(context, C0072R.C0074color.abc_tint_switch_track);
                        }
                        if (i == C0072R.C0075drawable.abc_switch_thumb_material) {
                            return m42045d(context);
                        }
                        if (i == C0072R.C0075drawable.abc_btn_default_mtrl_shape) {
                            return m42046c(context);
                        }
                        if (i == C0072R.C0075drawable.abc_btn_borderless_material) {
                            return m42052a(context);
                        }
                        if (i == C0072R.C0075drawable.abc_btn_colored_material) {
                            return m42049b(context);
                        }
                        if (i == C0072R.C0075drawable.abc_spinner_mtrl_am_alpha || i == C0072R.C0075drawable.abc_spinner_textfield_background_material) {
                            return AppCompatResources.m42476b(context, C0072R.C0074color.abc_tint_spinner);
                        }
                        if (m42050a(this.f965b, i)) {
                            return ThemeUtils.m41691c(context, C0072R.attr.colorControlNormal);
                        }
                        if (m42050a(this.f968e, i)) {
                            return AppCompatResources.m42476b(context, C0072R.C0074color.abc_tint_default);
                        }
                        if (m42050a(this.f969f, i)) {
                            return AppCompatResources.m42476b(context, C0072R.C0074color.abc_tint_btn_checkable);
                        }
                        if (i == C0072R.C0075drawable.abc_seekbar_thumb_material) {
                            return AppCompatResources.m42476b(context, C0072R.C0074color.abc_tint_seek_thumb);
                        }
                        return null;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
                    /* JADX WARN: Removed duplicated region for block: B:26:0x0066 A[RETURN] */
                    @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                    /* renamed from: a */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public boolean mo41799a(@androidx.annotation.NonNull android.content.Context r7, int r8, @androidx.annotation.NonNull android.graphics.drawable.Drawable r9) {
                        /*
                            r6 = this;
                            android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.AppCompatDrawableManager.m42061a()
                            int[] r1 = r6.f964a
                            boolean r1 = r6.m42050a(r1, r8)
                            r2 = 16842801(0x1010031, float:2.3693695E-38)
                            r3 = -1
                            r4 = 0
                            r5 = 1
                            if (r1 == 0) goto L18
                            int r2 = androidx.appcompat.C0072R.attr.colorControlNormal
                        L14:
                            r1 = r0
                            r8 = 1
                            r0 = -1
                            goto L49
                        L18:
                            int[] r1 = r6.f966c
                            boolean r1 = r6.m42050a(r1, r8)
                            if (r1 == 0) goto L23
                            int r2 = androidx.appcompat.C0072R.attr.colorControlActivated
                            goto L14
                        L23:
                            int[] r1 = r6.f967d
                            boolean r1 = r6.m42050a(r1, r8)
                            if (r1 == 0) goto L2e
                            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
                            goto L14
                        L2e:
                            int r1 = androidx.appcompat.C0072R.C0075drawable.abc_list_divider_mtrl_alpha
                            if (r8 != r1) goto L40
                            r2 = 16842800(0x1010030, float:2.3693693E-38)
                            r8 = 1109603123(0x42233333, float:40.8)
                            int r8 = java.lang.Math.round(r8)
                            r1 = r0
                            r0 = r8
                            r8 = 1
                            goto L49
                        L40:
                            int r1 = androidx.appcompat.C0072R.C0075drawable.abc_dialog_material_background
                            if (r8 != r1) goto L45
                            goto L14
                        L45:
                            r1 = r0
                            r8 = 0
                            r0 = -1
                            r2 = 0
                        L49:
                            if (r8 == 0) goto L66
                            boolean r8 = androidx.appcompat.widget.DrawableUtils.m41919a(r9)
                            if (r8 == 0) goto L55
                            android.graphics.drawable.Drawable r9 = r9.mutate()
                        L55:
                            int r7 = androidx.appcompat.widget.ThemeUtils.m41692b(r7, r2)
                            android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.AppCompatDrawableManager.m42060a(r7, r1)
                            r9.setColorFilter(r7)
                            if (r0 == r3) goto L65
                            r9.setAlpha(r0)
                        L65:
                            return r5
                        L66:
                            return r4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatDrawableManager.C01381.mo41799a(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
                    }

                    @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                    /* renamed from: b */
                    public boolean mo41797b(@NonNull Context context, int i, @NonNull Drawable drawable) {
                        if (i == C0072R.C0075drawable.abc_seekbar_track_material) {
                            LayerDrawable layerDrawable = (LayerDrawable) drawable;
                            m42051a(layerDrawable.findDrawableByLayerId(16908288), ThemeUtils.m41692b(context, C0072R.attr.colorControlNormal), AppCompatDrawableManager.f961a);
                            m42051a(layerDrawable.findDrawableByLayerId(16908303), ThemeUtils.m41692b(context, C0072R.attr.colorControlNormal), AppCompatDrawableManager.f961a);
                            m42051a(layerDrawable.findDrawableByLayerId(16908301), ThemeUtils.m41692b(context, C0072R.attr.colorControlActivated), AppCompatDrawableManager.f961a);
                            return true;
                        } else if (i != C0072R.C0075drawable.abc_ratingbar_material && i != C0072R.C0075drawable.abc_ratingbar_indicator_material && i != C0072R.C0075drawable.abc_ratingbar_small_material) {
                            return false;
                        } else {
                            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                            m42051a(layerDrawable2.findDrawableByLayerId(16908288), ThemeUtils.m41695a(context, C0072R.attr.colorControlNormal), AppCompatDrawableManager.f961a);
                            m42051a(layerDrawable2.findDrawableByLayerId(16908303), ThemeUtils.m41692b(context, C0072R.attr.colorControlActivated), AppCompatDrawableManager.f961a);
                            m42051a(layerDrawable2.findDrawableByLayerId(16908301), ThemeUtils.m41692b(context, C0072R.attr.colorControlActivated), AppCompatDrawableManager.f961a);
                            return true;
                        }
                    }

                    @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
                    /* renamed from: a */
                    public PorterDuff.Mode mo41801a(int i) {
                        if (i == C0072R.C0075drawable.abc_switch_thumb_material) {
                            return PorterDuff.Mode.MULTIPLY;
                        }
                        return null;
                    }
                });
            }
        }
    }

    /* renamed from: a */
    public synchronized Drawable m42058a(@NonNull Context context, @DrawableRes int i) {
        return this.f963c.m41808b(context, i);
    }

    /* renamed from: a */
    public synchronized Drawable m42057a(@NonNull Context context, @DrawableRes int i, boolean z) {
        return this.f963c.m41821a(context, i, z);
    }

    /* renamed from: a */
    public synchronized void m42059a(@NonNull Context context) {
        this.f963c.m41809b(context);
    }

    /* renamed from: b */
    public synchronized ColorStateList m42054b(@NonNull Context context, @DrawableRes int i) {
        return this.f963c.m41807c(context, i);
    }

    /* renamed from: a */
    public static void m42056a(Drawable drawable, TintInfo tintInfo, int[] iArr) {
        ResourceManagerInternal.m41814a(drawable, tintInfo, iArr);
    }

    /* renamed from: a */
    public static synchronized PorterDuffColorFilter m42060a(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter a;
        synchronized (AppCompatDrawableManager.class) {
            a = ResourceManagerInternal.m41826a(i, mode);
        }
        return a;
    }
}

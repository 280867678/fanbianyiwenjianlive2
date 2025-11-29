package com.google.android.material.elevation;

import android.content.Context;
import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import com.google.android.material.C3162R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.resources.MaterialAttributes;

/* loaded from: classes.dex */
public class ElevationOverlayProvider {

    /* renamed from: a */
    public final boolean f22797a;

    /* renamed from: b */
    public final int f22798b;

    /* renamed from: c */
    public final int f22799c;

    /* renamed from: d */
    public final float f22800d;

    public ElevationOverlayProvider(@NonNull Context context) {
        this.f22797a = MaterialAttributes.m20259a(context, C3162R.attr.elevationOverlayEnabled, false);
        this.f22798b = MaterialColors.m21058a(context, C3162R.attr.elevationOverlayColor, 0);
        this.f22799c = MaterialColors.m21058a(context, C3162R.attr.colorSurface, 0);
        this.f22800d = context.getResources().getDisplayMetrics().density;
    }

    @ColorInt
    /* renamed from: a */
    public int m20862a(@ColorInt int i, float f) {
        float a = m20864a(f);
        return ColorUtils.m40046c(MaterialColors.m21059a(ColorUtils.m40046c(i, 255), this.f22798b, a), Color.alpha(i));
    }

    @ColorInt
    /* renamed from: b */
    public int m20861b(float f) {
        return m20860b(this.f22799c, f);
    }

    @ColorInt
    /* renamed from: b */
    public int m20860b(@ColorInt int i, float f) {
        return (!this.f22797a || !m20863a(i)) ? i : m20862a(i, f);
    }

    /* renamed from: a */
    public float m20864a(float f) {
        float f2 = this.f22800d;
        if (f2 <= 0.0f || f <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f / f2)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    /* renamed from: a */
    public boolean m20865a() {
        return this.f22797a;
    }

    /* renamed from: a */
    public final boolean m20863a(@ColorInt int i) {
        return ColorUtils.m40046c(i, 255) == this.f22799c;
    }
}

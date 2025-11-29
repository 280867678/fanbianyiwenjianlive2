package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import com.google.android.material.C3162R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;

/* loaded from: classes.dex */
public abstract class BaseProgressIndicatorSpec {
    @AbstractC0070Px

    /* renamed from: a */
    public int f23209a;
    @AbstractC0070Px

    /* renamed from: b */
    public int f23210b;
    @NonNull

    /* renamed from: c */
    public int[] f23211c = new int[0];
    @ColorInt

    /* renamed from: d */
    public int f23212d;

    /* renamed from: e */
    public int f23213e;

    /* renamed from: f */
    public int f23214f;

    public BaseProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C3162R.dimen.mtrl_progress_track_thickness);
        TypedArray c = ThemeEnforcement.m20497c(context, attributeSet, C3162R.styleable.BaseProgressIndicator, i, i2, new int[0]);
        this.f23209a = MaterialResources.m20255a(context, c, C3162R.styleable.BaseProgressIndicator_trackThickness, dimensionPixelSize);
        this.f23210b = Math.min(MaterialResources.m20255a(context, c, C3162R.styleable.BaseProgressIndicator_trackCornerRadius, 0), this.f23209a / 2);
        this.f23213e = c.getInt(C3162R.styleable.BaseProgressIndicator_showAnimationBehavior, 0);
        this.f23214f = c.getInt(C3162R.styleable.BaseProgressIndicator_hideAnimationBehavior, 0);
        m20377a(context, c);
        m20375b(context, c);
        c.recycle();
    }

    /* renamed from: a */
    public final void m20377a(@NonNull Context context, @NonNull TypedArray typedArray) {
        if (!typedArray.hasValue(C3162R.styleable.BaseProgressIndicator_indicatorColor)) {
            this.f23211c = new int[]{MaterialColors.m21058a(context, C3162R.attr.colorPrimary, -1)};
        } else if (typedArray.peekValue(C3162R.styleable.BaseProgressIndicator_indicatorColor).type != 1) {
            this.f23211c = new int[]{typedArray.getColor(C3162R.styleable.BaseProgressIndicator_indicatorColor, -1)};
        } else {
            this.f23211c = context.getResources().getIntArray(typedArray.getResourceId(C3162R.styleable.BaseProgressIndicator_indicatorColor, -1));
            if (this.f23211c.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
    }

    /* renamed from: b */
    public final void m20375b(@NonNull Context context, @NonNull TypedArray typedArray) {
        if (typedArray.hasValue(C3162R.styleable.BaseProgressIndicator_trackColor)) {
            this.f23212d = typedArray.getColor(C3162R.styleable.BaseProgressIndicator_trackColor, -1);
            return;
        }
        this.f23212d = this.f23211c[0];
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{16842803});
        float f = obtainStyledAttributes.getFloat(0, 0.2f);
        obtainStyledAttributes.recycle();
        this.f23212d = MaterialColors.m21060a(this.f23212d, (int) (f * 255.0f));
    }

    /* renamed from: c */
    public abstract void mo20266c();

    /* renamed from: b */
    public boolean m20376b() {
        return this.f23213e != 0;
    }

    /* renamed from: a */
    public boolean m20378a() {
        return this.f23214f != 0;
    }
}

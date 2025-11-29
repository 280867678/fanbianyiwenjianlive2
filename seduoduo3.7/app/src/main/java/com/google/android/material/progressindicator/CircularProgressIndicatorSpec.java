package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import com.google.android.material.C3162R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;

/* loaded from: classes.dex */
public final class CircularProgressIndicatorSpec extends BaseProgressIndicatorSpec {
    @AbstractC0070Px

    /* renamed from: g */
    public int f23233g;
    @AbstractC0070Px

    /* renamed from: h */
    public int f23234h;

    /* renamed from: i */
    public int f23235i;

    public CircularProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.circularProgressIndicatorStyle);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicatorSpec
    /* renamed from: c */
    public void mo20266c() {
    }

    public CircularProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, CircularProgressIndicator.f23232p);
    }

    public CircularProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        super(context, attributeSet, i, i2);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C3162R.dimen.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(C3162R.dimen.mtrl_progress_circular_inset_medium);
        TypedArray c = ThemeEnforcement.m20497c(context, attributeSet, C3162R.styleable.CircularProgressIndicator, i, i2, new int[0]);
        this.f23233g = Math.max(MaterialResources.m20255a(context, c, C3162R.styleable.CircularProgressIndicator_indicatorSize, dimensionPixelSize), this.f23209a * 2);
        this.f23234h = MaterialResources.m20255a(context, c, C3162R.styleable.CircularProgressIndicator_indicatorInset, dimensionPixelSize2);
        this.f23235i = c.getInt(C3162R.styleable.CircularProgressIndicator_indicatorDirectionCircular, 0);
        c.recycle();
        mo20266c();
    }
}

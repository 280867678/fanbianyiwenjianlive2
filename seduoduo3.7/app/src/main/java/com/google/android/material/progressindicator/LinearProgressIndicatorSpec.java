package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StyleRes;
import com.google.android.material.C3162R;
import com.google.android.material.internal.ThemeEnforcement;

/* loaded from: classes.dex */
public final class LinearProgressIndicatorSpec extends BaseProgressIndicatorSpec {

    /* renamed from: g */
    public int f23286g;

    /* renamed from: h */
    public int f23287h;

    /* renamed from: i */
    public boolean f23288i;

    public LinearProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.linearProgressIndicatorStyle);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicatorSpec
    /* renamed from: c */
    public void mo20266c() {
        if (this.f23286g != 0) {
            return;
        }
        if (this.f23210b > 0) {
            throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
        } else if (this.f23211c.length < 3) {
            throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
        }
    }

    public LinearProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        this(context, attributeSet, i, LinearProgressIndicator.f23285p);
    }

    public LinearProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i, @StyleRes int i2) {
        super(context, attributeSet, i, i2);
        boolean z = false;
        TypedArray c = ThemeEnforcement.m20497c(context, attributeSet, C3162R.styleable.LinearProgressIndicator, C3162R.attr.linearProgressIndicatorStyle, LinearProgressIndicator.f23285p, new int[0]);
        this.f23286g = c.getInt(C3162R.styleable.LinearProgressIndicator_indeterminateAnimationType, 1);
        this.f23287h = c.getInt(C3162R.styleable.LinearProgressIndicator_indicatorDirectionLinear, 0);
        c.recycle();
        mo20266c();
        this.f23288i = this.f23287h == 1 ? true : z;
    }
}

package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AbstractC0070Px;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.C3162R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class CircularProgressIndicator extends BaseProgressIndicator<CircularProgressIndicatorSpec> {

    /* renamed from: p */
    public static final int f23232p = C3162R.C3169style.Widget_MaterialComponents_CircularProgressIndicator;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface IndicatorDirection {
    }

    public CircularProgressIndicator(@NonNull Context context) {
        this(context, null);
    }

    public int getIndicatorDirection() {
        return ((CircularProgressIndicatorSpec) this.f23195b).f23235i;
    }

    @AbstractC0070Px
    public int getIndicatorInset() {
        return ((CircularProgressIndicatorSpec) this.f23195b).f23234h;
    }

    @AbstractC0070Px
    public int getIndicatorSize() {
        return ((CircularProgressIndicatorSpec) this.f23195b).f23233g;
    }

    /* renamed from: h */
    public final void m20354h() {
        setIndeterminateDrawable(IndeterminateDrawable.m20317a(getContext(), (CircularProgressIndicatorSpec) this.f23195b));
        setProgressDrawable(DeterminateDrawable.m20353a(getContext(), (CircularProgressIndicatorSpec) this.f23195b));
    }

    public void setIndicatorDirection(int i) {
        ((CircularProgressIndicatorSpec) this.f23195b).f23235i = i;
        invalidate();
    }

    public void setIndicatorInset(@AbstractC0070Px int i) {
        S s = this.f23195b;
        if (((CircularProgressIndicatorSpec) s).f23234h != i) {
            ((CircularProgressIndicatorSpec) s).f23234h = i;
            invalidate();
        }
    }

    public void setIndicatorSize(@AbstractC0070Px int i) {
        int max = Math.max(i, getTrackThickness() * 2);
        S s = this.f23195b;
        if (((CircularProgressIndicatorSpec) s).f23233g != max) {
            ((CircularProgressIndicatorSpec) s).f23233g = max;
            ((CircularProgressIndicatorSpec) s).mo20266c();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i) {
        super.setTrackThickness(i);
        ((CircularProgressIndicatorSpec) this.f23195b).mo20266c();
    }

    public CircularProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.circularProgressIndicatorStyle);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public CircularProgressIndicatorSpec mo20268a(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        return new CircularProgressIndicatorSpec(context, attributeSet);
    }

    public CircularProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i, f23232p);
        m20354h();
    }
}

package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.C3162R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public final class LinearProgressIndicator extends BaseProgressIndicator<LinearProgressIndicatorSpec> {

    /* renamed from: p */
    public static final int f23285p = C3162R.C3169style.Widget_MaterialComponents_LinearProgressIndicator;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface IndeterminateAnimationType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface IndicatorDirection {
    }

    public LinearProgressIndicator(@NonNull Context context) {
        this(context, null);
    }

    public int getIndeterminateAnimationType() {
        return ((LinearProgressIndicatorSpec) this.f23195b).f23286g;
    }

    public int getIndicatorDirection() {
        return ((LinearProgressIndicatorSpec) this.f23195b).f23287h;
    }

    /* renamed from: h */
    public final void m20267h() {
        setIndeterminateDrawable(IndeterminateDrawable.m20316a(getContext(), (LinearProgressIndicatorSpec) this.f23195b));
        setProgressDrawable(DeterminateDrawable.m20352a(getContext(), (LinearProgressIndicatorSpec) this.f23195b));
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        S s = this.f23195b;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) s;
        boolean z2 = true;
        if (!(((LinearProgressIndicatorSpec) s).f23287h == 1 || ((ViewCompat.m39591r(this) == 1 && ((LinearProgressIndicatorSpec) this.f23195b).f23287h == 2) || (ViewCompat.m39591r(this) == 0 && ((LinearProgressIndicatorSpec) this.f23195b).f23287h == 3)))) {
            z2 = false;
        }
        linearProgressIndicatorSpec.f23288i = z2;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int paddingLeft = i - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i2 - (getPaddingTop() + getPaddingBottom());
        IndeterminateDrawable<LinearProgressIndicatorSpec> indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        DeterminateDrawable<LinearProgressIndicatorSpec> progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    public void setIndeterminateAnimationType(int i) {
        if (((LinearProgressIndicatorSpec) this.f23195b).f23286g != i) {
            if (!m20380g() || !isIndeterminate()) {
                S s = this.f23195b;
                ((LinearProgressIndicatorSpec) s).f23286g = i;
                ((LinearProgressIndicatorSpec) s).mo20266c();
                if (i == 0) {
                    getIndeterminateDrawable().m20314a(new LinearIndeterminateContiguousAnimatorDelegate((LinearProgressIndicatorSpec) this.f23195b));
                } else {
                    getIndeterminateDrawable().m20314a(new LinearIndeterminateDisjointAnimatorDelegate(getContext(), (LinearProgressIndicatorSpec) this.f23195b));
                }
                invalidate();
                return;
            }
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(@NonNull int... iArr) {
        super.setIndicatorColor(iArr);
        ((LinearProgressIndicatorSpec) this.f23195b).mo20266c();
    }

    public void setIndicatorDirection(int i) {
        S s = this.f23195b;
        ((LinearProgressIndicatorSpec) s).f23287h = i;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) s;
        boolean z = true;
        if (!(i == 1 || ((ViewCompat.m39591r(this) == 1 && ((LinearProgressIndicatorSpec) this.f23195b).f23287h == 2) || (ViewCompat.m39591r(this) == 0 && i == 3)))) {
            z = false;
        }
        linearProgressIndicatorSpec.f23288i = z;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i) {
        super.setTrackCornerRadius(i);
        ((LinearProgressIndicatorSpec) this.f23195b).mo20266c();
        invalidate();
    }

    public LinearProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, C3162R.attr.linearProgressIndicatorStyle);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public LinearProgressIndicatorSpec mo20268a(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        return new LinearProgressIndicatorSpec(context, attributeSet);
    }

    public LinearProgressIndicator(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i, f23285p);
        m20267h();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: a */
    public void mo20269a(int i, boolean z) {
        S s = this.f23195b;
        if (s == 0 || ((LinearProgressIndicatorSpec) s).f23286g != 0 || !isIndeterminate()) {
            super.mo20269a(i, z);
        }
    }
}

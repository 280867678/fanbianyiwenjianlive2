package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import p006b.p028g.p038l.C1158w;
import p063c.p120j.p121a.p168b.C2573b;
import p063c.p120j.p121a.p168b.C2582k;

/* loaded from: classes.dex */
public final class LinearProgressIndicator extends BaseProgressIndicator<C5002n> {

    /* renamed from: p */
    public static final int f19165p = C2582k.f11171C;

    public LinearProgressIndicator(Context context) {
        this(context, null);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2573b.f10948z);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, f19165p);
        m10153s();
    }

    /* renamed from: s */
    private void m10153s() {
        setIndeterminateDrawable(C4994j.m10089t(getContext(), (C5002n) this.f19146b));
        setProgressDrawable(C4986f.m10123v(getContext(), (C5002n) this.f19146b));
    }

    public int getIndeterminateAnimationType() {
        return ((C5002n) this.f19146b).f19248g;
    }

    public int getIndicatorDirection() {
        return ((C5002n) this.f19146b).f19249h;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: o */
    public void mo10155o(int i, boolean z) {
        S s = this.f19146b;
        if (s == 0 || ((C5002n) s).f19248g != 0 || !isIndeterminate()) {
            super.mo10155o(i, z);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        S s = this.f19146b;
        C5002n c5002n = (C5002n) s;
        boolean z2 = true;
        if (((C5002n) s).f19249h != 1 && ((C1158w.m22644B(this) != 1 || ((C5002n) this.f19146b).f19249h != 2) && (C1158w.m22644B(this) != 0 || ((C5002n) this.f19146b).f19249h != 3))) {
            z2 = false;
        }
        c5002n.f19250i = z2;
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        int paddingLeft = i - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i2 - (getPaddingTop() + getPaddingBottom());
        C4994j<C5002n> indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        C4986f<C5002n> progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: r */
    public C5002n mo10156i(Context context, AttributeSet attributeSet) {
        return new C5002n(context, attributeSet);
    }

    public void setIndeterminateAnimationType(int i) {
        C4994j<C5002n> indeterminateDrawable;
        AbstractC4993i<ObjectAnimator> c4999m;
        if (((C5002n) this.f19146b).f19248g == i) {
            return;
        }
        if (m10161q() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        S s = this.f19146b;
        ((C5002n) s).f19248g = i;
        ((C5002n) s).mo10043e();
        if (i == 0) {
            indeterminateDrawable = getIndeterminateDrawable();
            c4999m = new C4996l((C5002n) this.f19146b);
        } else {
            indeterminateDrawable = getIndeterminateDrawable();
            c4999m = new C4999m(getContext(), (C5002n) this.f19146b);
        }
        indeterminateDrawable.m10086w(c4999m);
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((C5002n) this.f19146b).mo10043e();
    }

    public void setIndicatorDirection(int i) {
        S s = this.f19146b;
        ((C5002n) s).f19249h = i;
        C5002n c5002n = (C5002n) s;
        boolean z = true;
        if (i != 1 && ((C1158w.m22644B(this) != 1 || ((C5002n) this.f19146b).f19249h != 2) && (C1158w.m22644B(this) != 0 || i != 3))) {
            z = false;
        }
        c5002n.f19250i = z;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i) {
        super.setTrackCornerRadius(i);
        ((C5002n) this.f19146b).mo10043e();
        invalidate();
    }
}

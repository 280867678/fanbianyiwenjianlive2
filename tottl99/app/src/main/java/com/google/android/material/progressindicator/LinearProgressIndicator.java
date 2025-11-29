package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import p006b.p028g.p038l.C1132w;
import p063c.p118i.p119a.p166b.C2531b;
import p063c.p118i.p119a.p166b.C2540k;

/* loaded from: classes.dex */
public final class LinearProgressIndicator extends BaseProgressIndicator<C4905n> {

    /* renamed from: p */
    public static final int f18979p = C2540k.f11137C;

    public LinearProgressIndicator(Context context) {
        this(context, null);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2531b.f10914z);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, f18979p);
        m21782s();
    }

    /* renamed from: s */
    private void m21782s() {
        setIndeterminateDrawable(C4897j.m21880t(getContext(), (C4905n) this.f18960b));
        setProgressDrawable(C4889f.m21827v(getContext(), (C4905n) this.f18960b));
    }

    public int getIndeterminateAnimationType() {
        return ((C4905n) this.f18960b).f19062g;
    }

    public int getIndicatorDirection() {
        return ((C4905n) this.f18960b).f19063h;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: o */
    public void mo17646o(int i, boolean z) {
        S s = this.f18960b;
        if (s == 0 || ((C4905n) s).f19062g != 0 || !isIndeterminate()) {
            super.mo17646o(i, z);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        S s = this.f18960b;
        C4905n c4905n = (C4905n) s;
        boolean z2 = true;
        if (((C4905n) s).f19063h != 1 && ((C1132w.m6249B(this) != 1 || ((C4905n) this.f18960b).f19063h != 2) && (C1132w.m6249B(this) != 0 || ((C4905n) this.f18960b).f19063h != 3))) {
            z2 = false;
        }
        c4905n.f19064i = z2;
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        int paddingLeft = i - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i2 - (getPaddingTop() + getPaddingBottom());
        C4897j<C4905n> indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        C4889f<C4905n> progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: r */
    public C4905n mo17643i(Context context, AttributeSet attributeSet) {
        return new C4905n(context, attributeSet);
    }

    public void setIndeterminateAnimationType(int i) {
        C4897j<C4905n> indeterminateDrawable;
        AbstractC4896i<ObjectAnimator> c4902m;
        if (((C4905n) this.f18960b).f19062g == i) {
            return;
        }
        if (mo17653q() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        S s = this.f18960b;
        ((C4905n) s).f19062g = i;
        ((C4905n) s).mo17685e();
        if (i == 0) {
            indeterminateDrawable = getIndeterminateDrawable();
            c4902m = new C4899l((C4905n) this.f18960b);
        } else {
            indeterminateDrawable = getIndeterminateDrawable();
            c4902m = new C4902m(getContext(), (C4905n) this.f18960b);
        }
        indeterminateDrawable.mo17751w(c4902m);
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((C4905n) this.f18960b).mo17685e();
    }

    public void setIndicatorDirection(int i) {
        S s = this.f18960b;
        ((C4905n) s).f19063h = i;
        C4905n c4905n = (C4905n) s;
        boolean z = true;
        if (i != 1 && ((C1132w.m6249B(this) != 1 || ((C4905n) this.f18960b).f19063h != 2) && (C1132w.m6249B(this) != 0 || i != 3))) {
            z = false;
        }
        c4905n.f19064i = z;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i) {
        super.setTrackCornerRadius(i);
        ((C4905n) this.f18960b).mo17685e();
        invalidate();
    }
}

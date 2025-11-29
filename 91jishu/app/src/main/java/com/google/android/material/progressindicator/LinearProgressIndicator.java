package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import p006b.p028g.p038l.C1150w;
import p063c.p118i.p119a.p166b.C2549b;
import p063c.p118i.p119a.p166b.C2558k;

/* loaded from: classes.dex */
public final class LinearProgressIndicator extends BaseProgressIndicator<C4929n> {

    /* renamed from: p */
    public static final int f18992p = C2558k.f11143C;

    public LinearProgressIndicator(Context context) {
        this(context, null);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C2549b.f10920z);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, f18992p);
        m9243s();
    }

    /* renamed from: s */
    private void m9243s() {
        setIndeterminateDrawable(C4921j.m9179t(getContext(), (C4929n) this.f18973b));
        setProgressDrawable(C4913f.m9213v(getContext(), (C4929n) this.f18973b));
    }

    public int getIndeterminateAnimationType() {
        return ((C4929n) this.f18973b).f19075g;
    }

    public int getIndicatorDirection() {
        return ((C4929n) this.f18973b).f19076h;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: o */
    public void mo9245o(int i, boolean z) {
        S s = this.f18973b;
        if (s == 0 || ((C4929n) s).f19075g != 0 || !isIndeterminate()) {
            super.mo9245o(i, z);
        }
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        S s = this.f18973b;
        C4929n c4929n = (C4929n) s;
        boolean z2 = true;
        if (((C4929n) s).f19076h != 1 && ((C1150w.m21599B(this) != 1 || ((C4929n) this.f18973b).f19076h != 2) && (C1150w.m21599B(this) != 0 || ((C4929n) this.f18973b).f19076h != 3))) {
            z2 = false;
        }
        c4929n.f19077i = z2;
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        int paddingLeft = i - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i2 - (getPaddingTop() + getPaddingBottom());
        C4921j<C4929n> indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        C4913f<C4929n> progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: r */
    public C4929n mo9246i(Context context, AttributeSet attributeSet) {
        return new C4929n(context, attributeSet);
    }

    public void setIndeterminateAnimationType(int i) {
        C4921j<C4929n> indeterminateDrawable;
        AbstractC4920i<ObjectAnimator> c4926m;
        if (((C4929n) this.f18973b).f19075g == i) {
            return;
        }
        if (m9251q() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        S s = this.f18973b;
        ((C4929n) s).f19075g = i;
        ((C4929n) s).mo9133e();
        if (i == 0) {
            indeterminateDrawable = getIndeterminateDrawable();
            c4926m = new C4923l((C4929n) this.f18973b);
        } else {
            indeterminateDrawable = getIndeterminateDrawable();
            c4926m = new C4926m(getContext(), (C4929n) this.f18973b);
        }
        indeterminateDrawable.m9176w(c4926m);
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((C4929n) this.f18973b).mo9133e();
    }

    public void setIndicatorDirection(int i) {
        S s = this.f18973b;
        ((C4929n) s).f19076h = i;
        C4929n c4929n = (C4929n) s;
        boolean z = true;
        if (i != 1 && ((C1150w.m21599B(this) != 1 || ((C4929n) this.f18973b).f19076h != 2) && (C1150w.m21599B(this) != 0 || i != 3))) {
            z = false;
        }
        c4929n.f19077i = z;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i) {
        super.setTrackCornerRadius(i);
        ((C4929n) this.f18973b).mo9133e();
        invalidate();
    }
}

package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import com.qq.ssw6.R;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p435n8.C3423q;
import tencent.p435n8.C3425s;
import tencent.p435n8.DeterminateDrawable;
import tencent.p435n8.IndeterminateDrawable;
import tencent.p435n8.LinearDrawingDelegate;
import tencent.p435n8.LinearProgressIndicatorSpec;
import tencent.p458o0.ViewCompat;

/* loaded from: classes.dex */
public final class LinearProgressIndicator extends BaseProgressIndicator<LinearProgressIndicatorSpec> {

    /* renamed from: n */
    public static final /* synthetic */ int f2357n = 0;

    public LinearProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: b */
    public LinearProgressIndicatorSpec mo11734b(Context context, AttributeSet attributeSet) {
        return new LinearProgressIndicatorSpec(context, attributeSet);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: c */
    public void mo11733c(int i, boolean z) {
        S s = this.f2344a;
        if (s == 0 || ((LinearProgressIndicatorSpec) s).f14742g != 0 || !isIndeterminate()) {
            super.mo11733c(i, z);
        }
    }

    public int getIndeterminateAnimationType() {
        return ((LinearProgressIndicatorSpec) this.f2344a).f14742g;
    }

    public int getIndicatorDirection() {
        return ((LinearProgressIndicatorSpec) this.f2344a).f14743h;
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        S s = this.f2344a;
        LinearProgressIndicatorSpec tVar = (LinearProgressIndicatorSpec) s;
        boolean z2 = true;
        if (((LinearProgressIndicatorSpec) s).f14743h != 1) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (!((getLayoutDirection() == 1 && ((LinearProgressIndicatorSpec) this.f2344a).f14743h == 2) || (getLayoutDirection() == 0 && ((LinearProgressIndicatorSpec) this.f2344a).f14743h == 3))) {
                z2 = false;
            }
        }
        tVar.f14744i = z2;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int paddingRight = i - (getPaddingRight() + getPaddingLeft());
        int paddingBottom = i2 - (getPaddingBottom() + getPaddingTop());
        IndeterminateDrawable<LinearProgressIndicatorSpec> indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
        DeterminateDrawable<LinearProgressIndicatorSpec> progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingRight, paddingBottom);
        }
    }

    public void setIndeterminateAnimationType(int i) {
        if (((LinearProgressIndicatorSpec) this.f2344a).f14742g != i) {
            if (!m11735d() || !isIndeterminate()) {
                LinearProgressIndicatorSpec tVar = (LinearProgressIndicatorSpec) this.f2344a;
                tVar.f14742g = i;
                tVar.mo6793a();
                if (i == 0) {
                    IndeterminateDrawable<LinearProgressIndicatorSpec> indeterminateDrawable = getIndeterminateDrawable();
                    C3423q qVar = new C3423q((LinearProgressIndicatorSpec) this.f2344a);
                    indeterminateDrawable.f14720m = qVar;
                    qVar.f14716a = indeterminateDrawable;
                } else {
                    IndeterminateDrawable<LinearProgressIndicatorSpec> indeterminateDrawable2 = getIndeterminateDrawable();
                    C3425s sVar = new C3425s(getContext(), (LinearProgressIndicatorSpec) this.f2344a);
                    indeterminateDrawable2.f14720m = sVar;
                    sVar.f14716a = indeterminateDrawable2;
                }
                invalidate();
                return;
            }
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((LinearProgressIndicatorSpec) this.f2344a).mo6793a();
    }

    public void setIndicatorDirection(int i) {
        S s = this.f2344a;
        ((LinearProgressIndicatorSpec) s).f14743h = i;
        LinearProgressIndicatorSpec tVar = (LinearProgressIndicatorSpec) s;
        boolean z = true;
        if (i != 1) {
            AtomicInteger atomicInteger = ViewCompat.f15283a;
            if (!((getLayoutDirection() == 1 && ((LinearProgressIndicatorSpec) this.f2344a).f14743h == 2) || (getLayoutDirection() == 0 && i == 3))) {
                z = false;
            }
        }
        tVar.f14744i = z;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i) {
        super.setTrackCornerRadius(i);
        ((LinearProgressIndicatorSpec) this.f2344a).mo6793a();
        invalidate();
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 2131755776);
        Context context2 = getContext();
        LinearProgressIndicatorSpec tVar = (LinearProgressIndicatorSpec) this.f2344a;
        setIndeterminateDrawable(new IndeterminateDrawable(context2, tVar, new LinearDrawingDelegate(tVar), tVar.f14742g == 0 ? new C3423q(tVar) : new C3425s(context2, tVar)));
        Context context3 = getContext();
        LinearProgressIndicatorSpec tVar2 = (LinearProgressIndicatorSpec) this.f2344a;
        setProgressDrawable(new DeterminateDrawable(context3, tVar2, new LinearDrawingDelegate(tVar2)));
    }
}

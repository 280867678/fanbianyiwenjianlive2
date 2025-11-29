package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import com.qq.ssw6.R;
import java.util.Objects;
import tencent.p435n8.C3416f;
import tencent.p435n8.CircularDrawingDelegate;
import tencent.p435n8.CircularProgressIndicatorSpec;
import tencent.p435n8.DeterminateDrawable;
import tencent.p435n8.IndeterminateDrawable;

/* loaded from: classes.dex */
public final class CircularProgressIndicator extends BaseProgressIndicator<CircularProgressIndicatorSpec> {

    /* renamed from: n */
    public static final /* synthetic */ int f2356n = 0;

    public CircularProgressIndicator(Context context) {
        this(context, null);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* renamed from: b */
    public CircularProgressIndicatorSpec mo11734b(Context context, AttributeSet attributeSet) {
        return new CircularProgressIndicatorSpec(context, attributeSet);
    }

    public int getIndicatorDirection() {
        return ((CircularProgressIndicatorSpec) this.f2344a).f14696i;
    }

    public int getIndicatorInset() {
        return ((CircularProgressIndicatorSpec) this.f2344a).f14695h;
    }

    public int getIndicatorSize() {
        return ((CircularProgressIndicatorSpec) this.f2344a).f14694g;
    }

    public void setIndicatorDirection(int i) {
        ((CircularProgressIndicatorSpec) this.f2344a).f14696i = i;
        invalidate();
    }

    public void setIndicatorInset(int i) {
        S s = this.f2344a;
        if (((CircularProgressIndicatorSpec) s).f14695h != i) {
            ((CircularProgressIndicatorSpec) s).f14695h = i;
            invalidate();
        }
    }

    public void setIndicatorSize(int i) {
        int max = Math.max(i, getTrackThickness() * 2);
        S s = this.f2344a;
        if (((CircularProgressIndicatorSpec) s).f14694g != max) {
            ((CircularProgressIndicatorSpec) s).f14694g = max;
            Objects.requireNonNull((CircularProgressIndicatorSpec) s);
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i) {
        super.setTrackThickness(i);
        Objects.requireNonNull((CircularProgressIndicatorSpec) this.f2344a);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 2131755764);
        Context context2 = getContext();
        CircularProgressIndicatorSpec gVar = (CircularProgressIndicatorSpec) this.f2344a;
        setIndeterminateDrawable(new IndeterminateDrawable(context2, gVar, new CircularDrawingDelegate(gVar), new C3416f(gVar)));
        Context context3 = getContext();
        CircularProgressIndicatorSpec gVar2 = (CircularProgressIndicatorSpec) this.f2344a;
        setProgressDrawable(new DeterminateDrawable(context3, gVar2, new CircularDrawingDelegate(gVar2)));
    }
}

package com.transitionseverywhere.utils;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.graphics.PointF;
import java.lang.ref.WeakReference;

/* compiled from: BasePointFAnimator.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public abstract class b extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    private WeakReference o0;
    private h p0;
    private PointF q0 = new PointF();

    /* JADX INFO: Access modifiers changed from: protected */
    public b(Object obj, h hVar) {
        this.o0 = new WeakReference(obj);
        this.p0 = hVar;
        setFloatValues(0.0f, 1.0f);
        addUpdateListener(this);
    }

    protected abstract void a(PointF pointF, float f);

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.o0.get();
        if (obj == null) {
            cancel();
            return;
        }
        a(this.q0, valueAnimator.getAnimatedFraction());
        this.p0.set(obj, this.q0);
    }
}

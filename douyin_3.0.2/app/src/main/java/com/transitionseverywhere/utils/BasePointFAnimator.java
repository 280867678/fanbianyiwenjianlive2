package com.transitionseverywhere.utils;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.graphics.PointF;
import java.lang.ref.WeakReference;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.b */
/* loaded from: classes2.dex */
public abstract class BasePointFAnimator extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    private WeakReference f31116a;

    /* renamed from: b */
    private PointFProperty f31117b;

    /* renamed from: c */
    private PointF f31118c = new PointF();

    /* renamed from: a */
    protected abstract void mo4535a(PointF pointF, float f);

    /* JADX INFO: Access modifiers changed from: protected */
    public BasePointFAnimator(Object obj, PointFProperty hVar) {
        this.f31116a = new WeakReference(obj);
        this.f31117b = hVar;
        setFloatValues(0.0f, 1.0f);
        addUpdateListener(this);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.f31116a.get();
        if (obj == null) {
            cancel();
            return;
        }
        mo4535a(this.f31118c, valueAnimator.getAnimatedFraction());
        this.f31117b.set(obj, this.f31118c);
    }
}

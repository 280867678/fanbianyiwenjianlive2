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
    private WeakReference f34749a;

    /* renamed from: b */
    private PointFProperty f34750b;

    /* renamed from: c */
    private PointF f34751c = new PointF();

    /* renamed from: a */
    protected abstract void mo4451a(PointF pointF, float f);

    /* JADX INFO: Access modifiers changed from: protected */
    public BasePointFAnimator(Object obj, PointFProperty hVar) {
        this.f34749a = new WeakReference(obj);
        this.f34750b = hVar;
        setFloatValues(0.0f, 1.0f);
        addUpdateListener(this);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.f34749a.get();
        if (obj == null) {
            cancel();
            return;
        }
        mo4451a(this.f34751c, valueAnimator.getAnimatedFraction());
        this.f34750b.set(obj, this.f34751c);
    }
}

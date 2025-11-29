package com.transitionseverywhere.utils;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.graphics.PointF;
import java.lang.ref.WeakReference;

@TargetApi(14)
/* renamed from: com.transitionseverywhere.utils.b */
/* loaded from: classes5.dex */
public abstract class AbstractC15903b extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    private WeakReference f49420a;

    /* renamed from: b */
    private AbstractC15913h f49421b;

    /* renamed from: c */
    private PointF f49422c = new PointF();

    /* renamed from: a */
    protected abstract void mo24853a(PointF pointF, float f);

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC15903b(Object obj, AbstractC15913h hVar) {
        this.f49420a = new WeakReference(obj);
        this.f49421b = hVar;
        setFloatValues(0.0f, 1.0f);
        addUpdateListener(this);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.f49420a.get();
        if (obj == null) {
            cancel();
            return;
        }
        mo24853a(this.f49422c, valueAnimator.getAnimatedFraction());
        this.f49421b.set(obj, this.f49422c);
    }
}

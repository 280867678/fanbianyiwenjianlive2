package p067e.p471v.p472g;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.graphics.PointF;
import java.lang.ref.WeakReference;

@TargetApi(14)
/* renamed from: e.v.g.b */
/* loaded from: classes2.dex */
public abstract class BasePointFAnimator extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: b */
    public WeakReference f20436b;

    /* renamed from: c */
    public PointFProperty f20437c;

    /* renamed from: d */
    public PointF f20438d = new PointF();

    public BasePointFAnimator(Object obj, PointFProperty eVar) {
        this.f20436b = new WeakReference(obj);
        this.f20437c = eVar;
        setFloatValues(0.0f, 1.0f);
        addUpdateListener(this);
    }

    /* renamed from: a */
    public abstract void mo892a(PointF pointF, float f);

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.f20436b.get();
        if (obj == null) {
            cancel();
            return;
        }
        mo892a(this.f20438d, valueAnimator.getAnimatedFraction());
        this.f20437c.set(obj, this.f20438d);
    }
}

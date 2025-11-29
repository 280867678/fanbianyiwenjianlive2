package e.v.g;

import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.graphics.PointF;
import java.lang.ref.WeakReference;

/* compiled from: BasePointFAnimator.java */
@TargetApi(14)
/* loaded from: classes2.dex */
public abstract class b extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: b  reason: collision with root package name */
    public WeakReference f14173b;

    /* renamed from: c  reason: collision with root package name */
    public e f14174c;

    /* renamed from: d  reason: collision with root package name */
    public PointF f14175d = new PointF();

    public b(Object obj, e eVar) {
        this.f14173b = new WeakReference(obj);
        this.f14174c = eVar;
        setFloatValues(0.0f, 1.0f);
        addUpdateListener(this);
    }

    public abstract void a(PointF pointF, float f2);

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        Object obj = this.f14173b.get();
        if (obj == null) {
            cancel();
            return;
        }
        a(this.f14175d, valueAnimator.getAnimatedFraction());
        this.f14174c.set(obj, this.f14175d);
    }
}

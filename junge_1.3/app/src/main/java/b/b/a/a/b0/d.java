package b.b.a.a.b0;

import android.animation.ValueAnimator;

/* loaded from: classes.dex */
public class d implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f1984a;

    public d(a aVar) {
        this.f1984a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f1984a.f2005c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}

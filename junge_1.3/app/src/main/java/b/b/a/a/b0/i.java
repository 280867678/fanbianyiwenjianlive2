package b.b.a.a.b0;

import android.animation.ValueAnimator;

/* loaded from: classes.dex */
public class i implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f1998a;

    public i(h hVar) {
        this.f1998a = hVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f1998a.f2005c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}

package tencent.p428n1;

import android.animation.ValueAnimator;
import tencent.p428n1.C3333d;

/* renamed from: tencent.n1.b */
/* loaded from: classes.dex */
public class CircularProgressDrawable implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ C3333d.C3334a f14148a;
    public final /* synthetic */ C3333d this$0;

    public CircularProgressDrawable(C3333d dVar, C3333d.C3334a aVar) {
        this.this$0 = dVar;
        this.f14148a = aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.this$0.m6906d(floatValue, this.f14148a);
        this.this$0.m6909a(floatValue, this.f14148a, false);
        this.this$0.invalidateSelf();
    }
}

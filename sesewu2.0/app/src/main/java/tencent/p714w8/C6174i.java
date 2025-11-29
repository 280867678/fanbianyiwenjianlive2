package tencent.p714w8;

import android.animation.ValueAnimator;

/* compiled from: DropdownMenuEndIconDelegate.java */
/* renamed from: tencent.w8.i */
/* loaded from: classes.dex */
public class C6174i implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ DropdownMenuEndIconDelegate this$0;

    public C6174i(DropdownMenuEndIconDelegate hVar) {
        this.this$0 = hVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.f23633c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}

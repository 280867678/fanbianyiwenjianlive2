package cd;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: cd.̖̗̗̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22503 extends Animatable2.AnimationCallback {

    /* renamed from: ̖̙̙̗̙̖  reason: not valid java name and contains not printable characters */
    final /* synthetic */ AbstractC22482 f68326;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C22503(AbstractC22482 r1) {
        this.f68326 = r1;
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public void onAnimationStart(Drawable drawable) {
        this.f68326.onAnimationStart(drawable);
    }

    @Override // android.graphics.drawable.Animatable2.AnimationCallback
    public void onAnimationEnd(Drawable drawable) {
        this.f68326.onAnimationEnd(drawable);
    }
}

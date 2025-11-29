package cd;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* renamed from: cd.̖̗̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public abstract class AbstractC22482 {

    /* renamed from: ̙̙̙̗̙̗  reason: not valid java name and contains not printable characters */
    Animatable2.AnimationCallback f68193;

    public void onAnimationEnd(Drawable drawable) {
    }

    public void onAnimationStart(Drawable drawable) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC22935(23)
    /* renamed from: ̙̙̙̙̗  reason: not valid java name and contains not printable characters */
    public Animatable2.AnimationCallback m72869() {
        if (this.f68193 == null) {
            this.f68193 = new C22503(this);
        }
        return this.f68193;
    }
}

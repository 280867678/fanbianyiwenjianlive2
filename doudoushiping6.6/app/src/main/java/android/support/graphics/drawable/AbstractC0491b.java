package android.support.graphics.drawable;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;

/* renamed from: android.support.graphics.drawable.b */
/* loaded from: classes3.dex */
public interface AbstractC0491b extends Animatable {
    void clearAnimationCallbacks();

    void registerAnimationCallback(@AbstractC0208af AbstractC0492a aVar);

    boolean unregisterAnimationCallback(@AbstractC0208af AbstractC0492a aVar);

    /* renamed from: android.support.graphics.drawable.b$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC0492a {

        /* renamed from: a */
        Animatable2.AnimationCallback f2257a;

        /* renamed from: a */
        public void m70971a(Drawable drawable) {
        }

        /* renamed from: b */
        public void m70970b(Drawable drawable) {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @AbstractC0213ak(m72229a = 23)
        /* renamed from: a */
        public Animatable2.AnimationCallback m70972a() {
            if (this.f2257a == null) {
                this.f2257a = new Animatable2.AnimationCallback() { // from class: android.support.graphics.drawable.b.a.1
                    @Override // android.graphics.drawable.Animatable2.AnimationCallback
                    public void onAnimationStart(Drawable drawable) {
                        AbstractC0492a.this.m70971a(drawable);
                    }

                    @Override // android.graphics.drawable.Animatable2.AnimationCallback
                    public void onAnimationEnd(Drawable drawable) {
                        AbstractC0492a.this.m70970b(drawable);
                    }
                };
            }
            return this.f2257a;
        }
    }
}

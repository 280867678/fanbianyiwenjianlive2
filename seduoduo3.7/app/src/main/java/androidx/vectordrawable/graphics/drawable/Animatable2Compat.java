package androidx.vectordrawable.graphics.drawable;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public interface Animatable2Compat extends Animatable {

    /* loaded from: classes.dex */
    public static abstract class AnimationCallback {

        /* renamed from: androidx.vectordrawable.graphics.drawable.Animatable2Compat$AnimationCallback$1 */
        /* loaded from: classes.dex */
        public class C06941 extends Animatable2.AnimationCallback {
            public final /* synthetic */ AnimationCallback this$0;

            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public void onAnimationEnd(Drawable drawable) {
                this.this$0.mo20379a(drawable);
            }

            @Override // android.graphics.drawable.Animatable2.AnimationCallback
            public void onAnimationStart(Drawable drawable) {
                this.this$0.m36400b(drawable);
            }
        }

        /* renamed from: a */
        public void mo20379a(Drawable drawable) {
        }

        /* renamed from: b */
        public void m36400b(Drawable drawable) {
        }
    }
}

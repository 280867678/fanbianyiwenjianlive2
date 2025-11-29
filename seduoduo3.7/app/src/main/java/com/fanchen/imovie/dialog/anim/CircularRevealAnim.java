package com.fanchen.imovie.dialog.anim;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* loaded from: classes.dex */
public class CircularRevealAnim {

    /* renamed from: a */
    public AnimListener f12807a;

    /* renamed from: com.fanchen.imovie.dialog.anim.CircularRevealAnim$1 */
    /* loaded from: classes.dex */
    public class C29221 extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ boolean f12808a;

        /* renamed from: b */
        public final /* synthetic */ View f12809b;
        public final /* synthetic */ CircularRevealAnim this$0;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.f12808a) {
                this.f12809b.setVisibility(0);
                if (this.this$0.f12807a != null) {
                    this.this$0.f12807a.m31578b();
                    return;
                }
                return;
            }
            this.f12809b.setVisibility(8);
            if (this.this$0.f12807a != null) {
                this.this$0.f12807a.m31579a();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface AnimListener {
        /* renamed from: a */
        void m31579a();

        /* renamed from: b */
        void m31578b();
    }
}

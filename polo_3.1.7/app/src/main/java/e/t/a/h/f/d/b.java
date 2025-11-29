package e.t.a.h.f.d;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import com.slzhibo.library.R$anim;
import com.slzhibo.library.R$id;
import com.slzhibo.library.ui.view.gift.GiftFrameLayout;

/* compiled from: CustomAnimImpl.java */
/* loaded from: classes2.dex */
public class b implements f {

    /* compiled from: CustomAnimImpl.java */
    /* loaded from: classes2.dex */
    public class a implements Animation.AnimationListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ GiftFrameLayout f13015b;

        public a(b bVar, GiftFrameLayout giftFrameLayout) {
            this.f13015b = giftFrameLayout;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f13015b.b(true);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f13015b.f();
        }
    }

    /* compiled from: CustomAnimImpl.java */
    /* renamed from: e.t.a.h.f.d.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0130b extends AnimatorListenerAdapter {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ GiftFrameLayout f13016b;

        public C0130b(b bVar, GiftFrameLayout giftFrameLayout) {
            this.f13016b = giftFrameLayout;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f13016b.c();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    @Override // e.t.a.h.f.d.f
    public AnimatorSet a(GiftFrameLayout giftFrameLayout, View view, boolean z) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.ll_gift_num_bg);
        if (z) {
            linearLayout.setVisibility(0);
            giftFrameLayout.a(String.valueOf(giftFrameLayout.getCombo()));
            giftFrameLayout.c();
            return null;
        }
        ObjectAnimator a2 = e.a(linearLayout);
        a2.addListener(new C0130b(this, giftFrameLayout));
        a2.start();
        return null;
    }

    @Override // e.t.a.h.f.d.f
    public AnimatorSet b(GiftFrameLayout giftFrameLayout, View view) {
        Animation loadAnimation = AnimationUtils.loadAnimation(view.getContext(), R$anim.anim_jump_enter_left);
        giftFrameLayout.setAnimation(loadAnimation);
        loadAnimation.setAnimationListener(new a(this, giftFrameLayout));
        giftFrameLayout.u.setAnimation(AnimationUtils.loadAnimation(view.getContext(), R$anim.anim_jump_icon_left));
        return null;
    }

    @Override // e.t.a.h.f.d.f
    public AnimatorSet a(GiftFrameLayout giftFrameLayout, View view) {
        return e.a(e.a(giftFrameLayout, 0.0f, -80.0f, 300, 0), e.a(giftFrameLayout, 100.0f, 0.0f, 0, 0));
    }
}

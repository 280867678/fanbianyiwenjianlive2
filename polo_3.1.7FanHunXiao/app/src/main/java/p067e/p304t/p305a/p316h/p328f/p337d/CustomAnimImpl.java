package p067e.p304t.p305a.p316h.p328f.p337d;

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
import com.slzhibo.library.p018ui.view.gift.GiftFrameLayout;

/* renamed from: e.t.a.h.f.d.b */
/* loaded from: classes2.dex */
public class CustomAnimImpl implements ICustomAnim {

    /* compiled from: CustomAnimImpl.java */
    /* renamed from: e.t.a.h.f.d.b$a  reason: invalid class name */
    /* loaded from: classes2.dex */
    public class animationAnimation$AnimationListenerC5757a implements Animation.AnimationListener {

        /* renamed from: b */
        public final /* synthetic */ GiftFrameLayout f18887b;

        public animationAnimation$AnimationListenerC5757a(CustomAnimImpl bVar, GiftFrameLayout giftFrameLayout) {
            this.f18887b = giftFrameLayout;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f18887b.m14596b(true);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f18887b.m14589f();
        }
    }

    /* compiled from: CustomAnimImpl.java */
    /* renamed from: e.t.a.h.f.d.b$b */
    /* loaded from: classes2.dex */
    public class C5758b extends AnimatorListenerAdapter {

        /* renamed from: b */
        public final /* synthetic */ GiftFrameLayout f18888b;

        public C5758b(CustomAnimImpl bVar, GiftFrameLayout giftFrameLayout) {
            this.f18888b = giftFrameLayout;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f18888b.m14595c();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p337d.ICustomAnim
    /* renamed from: a */
    public AnimatorSet mo3240a(GiftFrameLayout giftFrameLayout, View view, boolean z) {
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R$id.ll_gift_num_bg);
        if (z) {
            linearLayout.setVisibility(0);
            giftFrameLayout.m14602a(String.valueOf(giftFrameLayout.getCombo()));
            giftFrameLayout.m14595c();
            return null;
        }
        ObjectAnimator a = GiftAnimationUtil.m3244a(linearLayout);
        a.addListener(new C5758b(this, giftFrameLayout));
        a.start();
        return null;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p337d.ICustomAnim
    /* renamed from: b */
    public AnimatorSet mo3239b(GiftFrameLayout giftFrameLayout, View view) {
        Animation loadAnimation = AnimationUtils.loadAnimation(view.getContext(), R$anim.anim_jump_enter_left);
        giftFrameLayout.setAnimation(loadAnimation);
        loadAnimation.setAnimationListener(new animationAnimation$AnimationListenerC5757a(this, giftFrameLayout));
        giftFrameLayout.f7782u.setAnimation(AnimationUtils.loadAnimation(view.getContext(), R$anim.anim_jump_icon_left));
        return null;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p337d.ICustomAnim
    /* renamed from: a */
    public AnimatorSet mo3241a(GiftFrameLayout giftFrameLayout, View view) {
        return GiftAnimationUtil.m3245a(GiftAnimationUtil.m3243a(giftFrameLayout, 0.0f, -80.0f, 300, 0), GiftAnimationUtil.m3243a(giftFrameLayout, 100.0f, 0.0f, 0, 0));
    }
}

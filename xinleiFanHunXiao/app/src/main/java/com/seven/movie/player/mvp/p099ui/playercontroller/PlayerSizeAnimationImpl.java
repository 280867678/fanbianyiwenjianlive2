package com.seven.movie.player.mvp.p099ui.playercontroller;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.player.mvp.p099ui.widget.interpolator.EaseInOutCubicInterpolator;
import com.seven.movie.player.mvp.p099ui.widget.interpolator.EaseOutCubicInterpolator;
import com.seven.movie.player.mvp.p099ui.widget.listener.MiniSizeUpdate;
import com.seven.movie.player.mvp.p099ui.widget.listener.PlayerMiniSizeUpdate;

/* renamed from: com.seven.movie.player.mvp.ui.playercontroller.PlayerSizeAnimationImpl */
/* loaded from: classes2.dex */
public class PlayerSizeAnimationImpl implements IPlayerSizeAnimation {
    private FragmentActivity mActivity;

    public PlayerSizeAnimationImpl(FragmentActivity fragmentActivity) {
        this.mActivity = fragmentActivity;
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IPlayerSizeAnimation
    public void miniSize(View view, View view2, final AnimEndCallBack animEndCallBack) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        PlayerMiniSizeUpdate playerMiniSizeUpdate = new PlayerMiniSizeUpdate(view, view2);
        playerMiniSizeUpdate.fromHeight = view.getHeight();
        playerMiniSizeUpdate.toHeight = DeviceUtils.dpToPixel(this.mActivity, 70.0f);
        playerMiniSizeUpdate.fromWidth = view.getWidth();
        playerMiniSizeUpdate.toWidth = DeviceUtils.dpToPixel(this.mActivity, 125.0f);
        ofFloat.addUpdateListener(playerMiniSizeUpdate);
        ofFloat.setInterpolator(new EaseOutCubicInterpolator());
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.seven.movie.player.mvp.ui.playercontroller.PlayerSizeAnimationImpl.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                AnimEndCallBack animEndCallBack2 = animEndCallBack;
                if (animEndCallBack2 != null) {
                    animEndCallBack2.onAnimEnd();
                }
            }
        });
        ofFloat.start();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IPlayerSizeAnimation
    public void playerMiniSize(final IVideoViewController iVideoViewController, final View view, final AnimEndCallBack animEndCallBack) {
        iVideoViewController.onViewDidDisappear();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        MiniSizeUpdate miniSizeUpdate = new MiniSizeUpdate(view);
        miniSizeUpdate.fromHeight = view.getHeight();
        miniSizeUpdate.fromWidth = view.getWidth();
        miniSizeUpdate.toHeight = DeviceUtils.dpToPixel(this.mActivity, 70.0f);
        miniSizeUpdate.toWidth = DeviceUtils.dpToPixel(this.mActivity, 350.0f);
        miniSizeUpdate.fromMarginHeight = 0.0f;
        miniSizeUpdate.toMarginHeight = DeviceUtils.dpToPixel(this.mActivity, 65.0f);
        miniSizeUpdate.fromMarginWidth = 0.0f;
        miniSizeUpdate.toMarginWidth = 0.0f;
        ofFloat.addUpdateListener(miniSizeUpdate);
        final boolean z = iVideoViewController.getCurrentStatusHeight() > 0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(iVideoViewController.provideContent().getAlpha(), 0.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.player.mvp.ui.playercontroller.-$$Lambda$PlayerSizeAnimationImpl$Lv_FAtf51TFpziUePVYvBqT4L_E
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                IVideoViewController.this.provideContent().setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.player.mvp.ui.playercontroller.-$$Lambda$PlayerSizeAnimationImpl$KT4dtOztdefumHF-OKF2vfBo504
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                PlayerSizeAnimationImpl.lambda$playerMiniSize$1(z, iVideoViewController, view, valueAnimator);
            }
        });
        ofFloat.start();
        ofFloat2.start();
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.seven.movie.player.mvp.ui.playercontroller.PlayerSizeAnimationImpl.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                iVideoViewController.onMiniSize(animEndCallBack);
                iVideoViewController.showStatusView(0);
            }
        });
        ofFloat.setInterpolator(new EaseInOutCubicInterpolator());
        iVideoViewController.onViewWillDisappear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$playerMiniSize$1(boolean z, IVideoViewController iVideoViewController, View view, ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (z) {
            iVideoViewController.showStatusView((int) ((1.0f - floatValue) * iVideoViewController.provideStatusHeight(view.getContext())));
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IPlayerSizeAnimation
    public void playerMiniSize(IVideoViewController iVideoViewController, View view) {
        playerMiniSize(iVideoViewController, view, null);
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IPlayerSizeAnimation
    public void miniSizeToNormal(float f, float f2, final View view, View view2, final AnimEndCallBack animEndCallBack) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        PlayerMiniSizeUpdate playerMiniSizeUpdate = new PlayerMiniSizeUpdate(view, view2);
        playerMiniSizeUpdate.fromHeight = view.getHeight();
        playerMiniSizeUpdate.toHeight = f;
        playerMiniSizeUpdate.fromWidth = view.getWidth();
        playerMiniSizeUpdate.toWidth = f2;
        ofFloat.addUpdateListener(playerMiniSizeUpdate);
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.seven.movie.player.mvp.ui.playercontroller.PlayerSizeAnimationImpl.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.width = -1;
                view.setLayoutParams(layoutParams);
                animEndCallBack.onAnimEnd();
            }
        });
        ofFloat.start();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IPlayerSizeAnimation
    public void initEntryPlay(final AddressInfoq addressInfoq, final IVideoViewController iVideoViewController, final View view) {
        int screenWidth = (int) DeviceUtils.getScreenWidth(this.mActivity);
        iVideoViewController.updateLayoutSize(screenWidth, (screenWidth * 9) / 16);
        iVideoViewController.onViewWillAppear();
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, (int) DeviceUtils.getScreenHeight(this.mActivity), 0.0f);
        translateAnimation.setDuration(300L);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.player.mvp.ui.playercontroller.-$$Lambda$PlayerSizeAnimationImpl$jEO_9tvwGPZl7MloOZJAGq3wAeQ
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                IVideoViewController iVideoViewController2 = IVideoViewController.this;
                View view2 = view;
                iVideoViewController2.showStatusView((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * iVideoViewController2.provideStatusHeight(view2.getContext())));
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(iVideoViewController.provideContent().getAlpha(), 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.player.mvp.ui.playercontroller.-$$Lambda$PlayerSizeAnimationImpl$8CNTqS_bRGERROxviBXzjxoVjXI
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                IVideoViewController.this.provideContent().setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat2.setDuration(300L);
        ofFloat2.start();
        ofFloat.setDuration(300L);
        ofFloat.start();
        iVideoViewController.resetUI();
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.seven.movie.player.mvp.ui.playercontroller.PlayerSizeAnimationImpl.4
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.setMargins(0, 0, 0, 0);
                iVideoViewController.onStartPlay(addressInfoq);
                view.setLayoutParams(layoutParams);
                iVideoViewController.onViewDidAppear();
            }
        });
        view.setVisibility(0);
        view.startAnimation(translateAnimation);
        iVideoViewController.onNormalSize();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IPlayerSizeAnimation
    public void playerMiniToNormal(final AddressInfoq addressInfoq, final IVideoViewController iVideoViewController, final View view) {
        iVideoViewController.onViewWillAppear();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        MiniSizeUpdate miniSizeUpdate = new MiniSizeUpdate(view);
        miniSizeUpdate.fromHeight = view.getHeight();
        miniSizeUpdate.fromWidth = view.getWidth();
        miniSizeUpdate.toHeight = DeviceUtils.getScreenHeight(this.mActivity);
        miniSizeUpdate.toWidth = DeviceUtils.getScreenWidth(this.mActivity);
        miniSizeUpdate.fromMarginHeight = DeviceUtils.dpToPixel(this.mActivity, 65.0f);
        miniSizeUpdate.toMarginHeight = 0.0f;
        miniSizeUpdate.fromMarginWidth = 0.0f;
        miniSizeUpdate.toMarginWidth = 0.0f;
        ofFloat.addUpdateListener(miniSizeUpdate);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.player.mvp.ui.playercontroller.-$$Lambda$PlayerSizeAnimationImpl$j55K6m5_gyl4LqVFBkaj6l9inTE
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                IVideoViewController iVideoViewController2 = IVideoViewController.this;
                View view2 = view;
                iVideoViewController2.showStatusView((int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * iVideoViewController2.provideStatusHeight(view2.getContext())));
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(iVideoViewController.provideContent().getAlpha(), 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.seven.movie.player.mvp.ui.playercontroller.-$$Lambda$PlayerSizeAnimationImpl$R56ZrVQro3GiVJluP_ouVFojXfQ
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                IVideoViewController.this.provideContent().setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        ofFloat2.start();
        ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.seven.movie.player.mvp.ui.playercontroller.PlayerSizeAnimationImpl.5
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                iVideoViewController.onNormalSize();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ImmersionBar.with(PlayerSizeAnimationImpl.this.mActivity).init();
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.setMargins(0, 0, 0, 0);
                view.setLayoutParams(layoutParams);
                if (addressInfoq.getVodId() != -1) {
                    iVideoViewController.onStartPlay(addressInfoq);
                }
                iVideoViewController.onViewDidAppear();
            }
        });
        ofFloat.start();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IPlayerSizeAnimation
    public void closeVideo(int i, final IVideoViewController iVideoViewController, final View view) {
        FragmentActivity fragmentActivity = this.mActivity;
        float dpToPixel = i == 3 ? DeviceUtils.dpToPixel(fragmentActivity, 140.0f) : DeviceUtils.getScreenHeight(fragmentActivity);
        iVideoViewController.onCloseVideo();
        if (i != 3) {
            iVideoViewController.onViewWillDisappear();
        }
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, dpToPixel);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.seven.movie.player.mvp.ui.playercontroller.PlayerSizeAnimationImpl.6
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.setMargins(0, 0, 0, 0);
                view.setLayoutParams(layoutParams);
                view.setVisibility(8);
                iVideoViewController.onViewDidDisappear();
            }
        });
        translateAnimation.setDuration(300L);
        view.startAnimation(translateAnimation);
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IPlayerSizeAnimation
    public void fullToNormal(int i, IVideoViewController iVideoViewController) {
        iVideoViewController.onViewNormal();
    }
}

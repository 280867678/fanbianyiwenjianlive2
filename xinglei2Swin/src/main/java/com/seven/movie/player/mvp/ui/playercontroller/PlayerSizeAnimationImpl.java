package com.seven.movie.player.mvp.ui.playercontroller;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.TranslateAnimation;
import android.widget.RelativeLayout.LayoutParams;
import androidx.fragment.app.FragmentActivity;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.player.mvp.ui.widget.interpolator.EaseInOutCubicInterpolator;
import com.seven.movie.player.mvp.ui.widget.interpolator.EaseOutCubicInterpolator;
import com.seven.movie.player.mvp.ui.widget.listener.MiniSizeUpdate;
import com.seven.movie.player.mvp.ui.widget.listener.PlayerMiniSizeUpdate;

public class PlayerSizeAnimationImpl implements IPlayerSizeAnimation {
    private FragmentActivity mActivity;

    public PlayerSizeAnimationImpl(FragmentActivity fragmentActivity) {
        this.mActivity = fragmentActivity;
    }

    public void miniSize(View view, View view2, final AnimEndCallBack animEndCallBack) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        AnimatorUpdateListener playerMiniSizeUpdate = new PlayerMiniSizeUpdate(view, view2);
        playerMiniSizeUpdate.fromHeight = (float) view.getHeight();
        playerMiniSizeUpdate.toHeight = DeviceUtils.dpToPixel(this.mActivity, 70.0f);
        playerMiniSizeUpdate.fromWidth = (float) view.getWidth();
        playerMiniSizeUpdate.toWidth = DeviceUtils.dpToPixel(this.mActivity, 125.0f);
        ofFloat.addUpdateListener(playerMiniSizeUpdate);
        ofFloat.setInterpolator(new EaseOutCubicInterpolator());
        ofFloat.addListener(new AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                animator = animEndCallBack;
                if (animator != null) {
                    animator.onAnimEnd();
                }
            }
        });
        ofFloat.start();
    }

    public void playerMiniSize(final IVideoViewController iVideoViewController, View view, final AnimEndCallBack animEndCallBack) {
        iVideoViewController.onViewDidDisappear();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        AnimatorUpdateListener miniSizeUpdate = new MiniSizeUpdate(view);
        miniSizeUpdate.fromHeight = (float) view.getHeight();
        miniSizeUpdate.fromWidth = (float) view.getWidth();
        miniSizeUpdate.toHeight = DeviceUtils.dpToPixel(this.mActivity, 70.0f);
        miniSizeUpdate.toWidth = DeviceUtils.dpToPixel(this.mActivity, 350.0f);
        miniSizeUpdate.fromMarginHeight = 0.0f;
        miniSizeUpdate.toMarginHeight = DeviceUtils.dpToPixel(this.mActivity, 65.0f);
        miniSizeUpdate.fromMarginWidth = 0.0f;
        miniSizeUpdate.toMarginWidth = 0.0f;
        ofFloat.addUpdateListener(miniSizeUpdate);
        boolean z = iVideoViewController.getCurrentStatusHeight() > 0;
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{iVideoViewController.provideContent().getAlpha(), 0.0f});
        ofFloat2.addUpdateListener(new -$$Lambda$PlayerSizeAnimationImpl$Lv_FAtf51TFpziUePVYvBqT4L_E(iVideoViewController));
        ofFloat.addUpdateListener(new -$$Lambda$PlayerSizeAnimationImpl$KT4dtOztdefumHF-OKF2vfBo504(z, iVideoViewController, view));
        ofFloat.start();
        ofFloat2.start();
        ofFloat.addListener(new AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                iVideoViewController.onMiniSize(animEndCallBack);
                iVideoViewController.showStatusView(0);
            }
        });
        ofFloat.setInterpolator(new EaseInOutCubicInterpolator());
        iVideoViewController.onViewWillDisappear();
    }

    static /* synthetic */ void lambda$playerMiniSize$1(boolean z, IVideoViewController iVideoViewController, View view, ValueAnimator valueAnimator) {
        valueAnimator = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (z) {
            iVideoViewController.showStatusView((int) ((true - valueAnimator) * ((float) iVideoViewController.provideStatusHeight(view.getContext()))));
        }
    }

    public void playerMiniSize(IVideoViewController iVideoViewController, View view) {
        playerMiniSize(iVideoViewController, view, null);
    }

    public void miniSizeToNormal(float f, float f2, final View view, View view2, final AnimEndCallBack animEndCallBack) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        AnimatorUpdateListener playerMiniSizeUpdate = new PlayerMiniSizeUpdate(view, view2);
        playerMiniSizeUpdate.fromHeight = (float) view.getHeight();
        playerMiniSizeUpdate.toHeight = f;
        playerMiniSizeUpdate.fromWidth = (float) view.getWidth();
        playerMiniSizeUpdate.toWidth = f2;
        ofFloat.addUpdateListener(playerMiniSizeUpdate);
        ofFloat.addListener(new AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                animator = view.getLayoutParams();
                animator.width = -1;
                view.setLayoutParams(animator);
                animEndCallBack.onAnimEnd();
            }
        });
        ofFloat.start();
    }

    public void initEntryPlay(final AddressInfoq addressInfoq, final IVideoViewController iVideoViewController, final View view) {
        int screenWidth = (int) DeviceUtils.getScreenWidth(this.mActivity);
        iVideoViewController.updateLayoutSize((float) screenWidth, (float) ((screenWidth * 9) / 16));
        screenWidth = (int) DeviceUtils.getScreenHeight(this.mActivity);
        iVideoViewController.onViewWillAppear();
        Animation translateAnimation = new TranslateAnimation(0.0f, 0.0f, (float) screenWidth, 0.0f);
        translateAnimation.setDuration(300);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(new -$$Lambda$PlayerSizeAnimationImpl$jEO_9tvwGPZl7MloOZJAGq3wAeQ(iVideoViewController, view));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{iVideoViewController.provideContent().getAlpha(), 1.0f});
        ofFloat2.addUpdateListener(new -$$Lambda$PlayerSizeAnimationImpl$8CNTqS_bRGERROxviBXzjxoVjXI(iVideoViewController));
        ofFloat2.setDuration(300);
        ofFloat2.start();
        ofFloat.setDuration(300);
        ofFloat.start();
        iVideoViewController.resetUI();
        translateAnimation.setAnimationListener(new AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }

            public void onAnimationEnd(Animation animation) {
                LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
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

    public void playerMiniToNormal(final AddressInfoq addressInfoq, final IVideoViewController iVideoViewController, final View view) {
        iVideoViewController.onViewWillAppear();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        AnimatorUpdateListener miniSizeUpdate = new MiniSizeUpdate(view);
        miniSizeUpdate.fromHeight = (float) view.getHeight();
        miniSizeUpdate.fromWidth = (float) view.getWidth();
        miniSizeUpdate.toHeight = DeviceUtils.getScreenHeight(this.mActivity);
        miniSizeUpdate.toWidth = DeviceUtils.getScreenWidth(this.mActivity);
        miniSizeUpdate.fromMarginHeight = DeviceUtils.dpToPixel(this.mActivity, 65.0f);
        miniSizeUpdate.toMarginHeight = 0.0f;
        miniSizeUpdate.fromMarginWidth = 0.0f;
        miniSizeUpdate.toMarginWidth = 0.0f;
        ofFloat.addUpdateListener(miniSizeUpdate);
        ofFloat.addUpdateListener(new -$$Lambda$PlayerSizeAnimationImpl$j55K6m5_gyl4LqVFBkaj6l9inTE(iVideoViewController, view));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{iVideoViewController.provideContent().getAlpha(), 1.0f});
        ofFloat2.addUpdateListener(new -$$Lambda$PlayerSizeAnimationImpl$R56ZrVQro3GiVJluP_ouVFojXfQ(iVideoViewController));
        ofFloat2.start();
        ofFloat.addListener(new AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
                iVideoViewController.onNormalSize();
            }

            public void onAnimationEnd(Animator animator) {
                ImmersionBar.with(PlayerSizeAnimationImpl.this.mActivity).init();
                LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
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

    public void closeVideo(int i, final IVideoViewController iVideoViewController, final View view) {
        Context context = this.mActivity;
        float dpToPixel = i == 3 ? DeviceUtils.dpToPixel(context, 140.0f) : DeviceUtils.getScreenHeight(context);
        iVideoViewController.onCloseVideo();
        if (i != 3) {
            iVideoViewController.onViewWillDisappear();
        }
        i = new TranslateAnimation(0.0f, 0.0f, 0.0f, dpToPixel);
        i.setAnimationListener(new AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }

            public void onAnimationEnd(Animation animation) {
                LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                layoutParams.setMargins(0, 0, 0, 0);
                view.setLayoutParams(layoutParams);
                view.setVisibility(8);
                iVideoViewController.onViewDidDisappear();
            }
        });
        i.setDuration(300);
        view.startAnimation(i);
    }

    public void fullToNormal(int i, IVideoViewController iVideoViewController) {
        iVideoViewController.onViewNormal();
    }
}

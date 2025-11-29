package com.seven.movie.mvp.p094ui.activity;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.launcher.ARouter;
import com.flyco.roundview.RoundTextView;
import com.movie.hlww.R;
import com.seven.movie.common.HFragmentMgr;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.live.mvp.p091ui.fragment.HLiveHomeFragment;
import com.seven.movie.lvideo.mvp.p093ui.fragment.LVideoFragment;

/* renamed from: com.seven.movie.mvp.ui.activity.NavItemView */
/* loaded from: classes14.dex */
public class NavItemView {
    private ImageView ivMsgRed;
    private ImageView ivVideoLoading;
    private PageNav mPageNav;
    private MenuItem menuItem;
    private PayPwService payPwService;
    private RelativeLayout rlNavContainer;
    private RoundTextView rtvVip;
    private ObjectAnimator videoLoadingAnimator;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$showPage$0() {
    }

    public NavItemView(MenuItem menuItem, RelativeLayout relativeLayout, ImageView imageView, ImageView imageView2, RoundTextView roundTextView) {
        this.menuItem = menuItem;
        this.rlNavContainer = relativeLayout;
        this.ivVideoLoading = imageView;
        this.ivMsgRed = imageView2;
        this.rtvVip = roundTextView;
    }

    public PageNav getmPageNav() {
        return this.mPageNav;
    }

    public void setmPageNav(PageNav pageNav) {
        this.mPageNav = pageNav;
    }

    public void showNavItem() {
        this.rlNavContainer.setVisibility(0);
        this.menuItem.setVisible(true);
        this.menuItem.setIcon(this.mPageNav.getTabIconRes());
        this.menuItem.setTitle(this.mPageNav.getTabName());
    }

    public void hiddenItem() {
        this.rlNavContainer.setVisibility(8);
        this.menuItem.setVisible(false);
    }

    public void showPage(FragmentManager fragmentManager) {
        boolean z = true;
        this.menuItem.setChecked(true);
        Fragment fragment = this.mPageNav.getmFragment();
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        if (fragment == null) {
            fragment = (Fragment) ARouter.getInstance().build(this.mPageNav.getRouterFragmentTag()).navigation();
            beginTransaction.add(R.id.ll_fragment_container, fragment, this.mPageNav.getmTag());
            this.mPageNav.setmFragment(fragment);
            z = false;
        }
        HFragmentMgr.getInstance().changeMenuFragment(fragment);
        beginTransaction.show(fragment);
        beginTransaction.commitAllowingStateLoss();
        if (z) {
            fragment.onResume();
        }
        if (fragment instanceof LVideoFragment) {
            ((LVideoFragment) fragment).videoResume();
        }
        if (fragment instanceof HLiveHomeFragment) {
            if (this.payPwService == null) {
                this.payPwService = (PayPwService) ARouterUtils.convertServiceForUri(RouterHub.MODULE_PAY.PAY_PW_SERVICE);
            }
            this.payPwService.onPwLFOnClick($$Lambda$NavItemView$WhRPuzDLSnTp8RCatJkWd9d2dkM.INSTANCE);
        }
    }

    public void showMsgRed(boolean z) {
        this.ivMsgRed.setVisibility(z ? 0 : 8);
    }

    public void showVipSign(boolean z) {
        this.rtvVip.setVisibility(z ? 0 : 8);
    }

    public void showRefreshAnimation() {
        ObjectAnimator objectAnimator = this.videoLoadingAnimator;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            this.menuItem.setIcon(0);
            this.menuItem.setTitle("");
            this.ivVideoLoading.setVisibility(0);
            this.videoLoadingAnimator = ObjectAnimator.ofFloat(this.ivVideoLoading, "rotation", 0.0f, 360.0f);
            this.videoLoadingAnimator.setDuration(1000L);
            this.videoLoadingAnimator.setRepeatCount(1);
            this.videoLoadingAnimator.addListener(new Animator.AnimatorListener() { // from class: com.seven.movie.mvp.ui.activity.NavItemView.1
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
                    NavItemView.this.hiddenHomeRefreshAnimation();
                }
            });
            this.videoLoadingAnimator.start();
            return;
        }
        hiddenHomeRefreshAnimation();
    }

    public void hiddenHomeRefreshAnimation() {
        ObjectAnimator objectAnimator = this.videoLoadingAnimator;
        if (objectAnimator != null) {
            if (objectAnimator.isRunning()) {
                this.videoLoadingAnimator.cancel();
            }
            this.ivVideoLoading.setVisibility(4);
            this.menuItem.setIcon(this.mPageNav.getTabIconRes());
            this.menuItem.setTitle(this.mPageNav.getTabName());
        }
    }
}

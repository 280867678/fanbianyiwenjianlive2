package com.seven.movie.mvp.ui.activity;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.animation.ObjectAnimator;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.alibaba.android.arouter.launcher.ARouter;
import com.flyco.roundview.RoundTextView;
import com.seven.movie.R;
import com.seven.movie.common.HFragmentMgr;
import com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment;

public class NavItemView {
    private ImageView ivMsgRed;
    private ImageView ivVideoLoading;
    private PageNav mPageNav;
    private MenuItem menuItem;
    private RelativeLayout rlNavContainer;
    private RoundTextView rtvVip;
    private ObjectAnimator videoLoadingAnimator;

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
        fragmentManager = fragmentManager.beginTransaction();
        if (fragment == null) {
            fragment = (Fragment) ARouter.getInstance().build(this.mPageNav.getRouterFragmentTag()).navigation();
            fragmentManager.add(R.id.ll_fragment_container, fragment, this.mPageNav.getmTag());
            this.mPageNav.setmFragment(fragment);
            z = false;
        }
        HFragmentMgr.getInstance().changeMenuFragment(fragment);
        fragmentManager.show(fragment);
        fragmentManager.commitAllowingStateLoss();
        if (z) {
            fragment.onResume();
        }
        if ((fragment instanceof LVideoFragment) != null) {
            ((LVideoFragment) fragment).videoResume();
        }
    }

    public void showMsgRed(boolean z) {
        this.ivMsgRed.setVisibility(z ? false : true);
    }

    public void showVipSign(boolean z) {
        this.rtvVip.setVisibility(z ? false : true);
    }

    public void showRefreshAnimation() {
        ObjectAnimator objectAnimator = this.videoLoadingAnimator;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            this.menuItem.setIcon(0);
            this.menuItem.setTitle("");
            this.ivVideoLoading.setVisibility(0);
            this.videoLoadingAnimator = ObjectAnimator.ofFloat(this.ivVideoLoading, "rotation", new float[]{0.0f, 360.0f});
            this.videoLoadingAnimator.setDuration(1000);
            this.videoLoadingAnimator.setRepeatCount(1);
            this.videoLoadingAnimator.addListener(new AnimatorListener() {
                public void onAnimationCancel(Animator animator) {
                }

                public void onAnimationRepeat(Animator animator) {
                }

                public void onAnimationStart(Animator animator) {
                }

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

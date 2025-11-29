package me.listenzz.navigation;

import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import me.listenzz.navigation.SwipeBackLayout;

public class NavigationFragment extends AwesomeFragment implements SwipeBackLayout.SwipeListener {
    private AwesomeFragment rootFragment;
    private SwipeBackLayout swipeBackLayout;

    @Override // me.listenzz.navigation.AwesomeFragment
    public boolean isParentFragment() {
        return true;
    }

    public void setChildFragments(List<AwesomeFragment> list) {
    }

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (!this.style.isSwipeBackEnabled()) {
            return layoutInflater.inflate(R.layout.nav_fragment_navigation, viewGroup, false);
        }
        View inflate = layoutInflater.inflate(R.layout.nav_fragment_navigation_swipe_back, viewGroup, false);
        this.swipeBackLayout = (SwipeBackLayout) inflate.findViewById(R.id.navigation_content);
        this.swipeBackLayout.setSwipeListener(this);
        return inflate;
    }

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle == null) {
            AwesomeFragment awesomeFragment = this.rootFragment;
            if (awesomeFragment != null) {
                setRootFragmentInternal(awesomeFragment);
                this.rootFragment = null;
                return;
            }
            throw new IllegalArgumentException("必须通过 `setRootFragment` 指定 rootFragment");
        }
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    @Nullable
    public AwesomeFragment childFragmentForAppearance() {
        return getTopFragment();
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public boolean onBackPressed() {
        if (getChildFragmentManager().getBackStackEntryCount() <= 1) {
            return super.onBackPressed();
        }
        AwesomeFragment topFragment = getTopFragment();
        if (topFragment != null && topFragment.isBackInteractive()) {
            popFragment();
        }
        return true;
    }

    public void setRootFragment(@NonNull AwesomeFragment awesomeFragment) {
        if (!isAdded()) {
            this.rootFragment = awesomeFragment;
            return;
        }
        throw new IllegalStateException("NavigationFragment 已经出于 added 状态，不可以再设置 rootFragment");
    }

    @Nullable
    public AwesomeFragment getRootFragment() {
        if (isAdded()) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            if (childFragmentManager.getBackStackEntryCount() > 0) {
                return (AwesomeFragment) childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(0).getName());
            }
        }
        return this.rootFragment;
    }

    private void setRootFragmentInternal(AwesomeFragment awesomeFragment) {
        FragmentHelper.addFragmentToBackStack(getChildFragmentManager(), R.id.navigation_content, awesomeFragment, PresentAnimation.None);
    }

    public void pushFragment(@NonNull AwesomeFragment awesomeFragment) {
        pushFragment(awesomeFragment, true);
    }

    public void pushFragment(@NonNull final AwesomeFragment awesomeFragment, final boolean z) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.NavigationFragment.AnonymousClass1 */

            public void run() {
                NavigationFragment.this.pushFragmentInternal(awesomeFragment, z);
            }
        }, z);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void pushFragmentInternal(AwesomeFragment awesomeFragment, boolean z) {
        FragmentHelper.addFragmentToBackStack(getChildFragmentManager(), R.id.navigation_content, awesomeFragment, z ? PresentAnimation.Push : PresentAnimation.None);
    }

    public void popToFragment(@NonNull AwesomeFragment awesomeFragment) {
        popToFragment(awesomeFragment, true);
    }

    public void popToFragment(@NonNull final AwesomeFragment awesomeFragment, final boolean z) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.NavigationFragment.AnonymousClass2 */

            public void run() {
                NavigationFragment.this.popToFragmentInternal(awesomeFragment, z);
            }
        }, z);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void popToFragmentInternal(AwesomeFragment awesomeFragment, boolean z) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        FragmentHelper.executePendingTransactionsSafe(childFragmentManager);
        AwesomeFragment topFragment = getTopFragment();
        if (topFragment != null && topFragment != awesomeFragment) {
            topFragment.setAnimation(z ? PresentAnimation.Push : PresentAnimation.None);
            awesomeFragment.setAnimation(z ? PresentAnimation.Push : PresentAnimation.None);
            topFragment.setUserVisibleHint(false);
            childFragmentManager.popBackStack(awesomeFragment.getSceneId(), 0);
            FragmentHelper.executePendingTransactionsSafe(childFragmentManager);
            awesomeFragment.onFragmentResult(topFragment.getRequestCode(), topFragment.getResultCode(), topFragment.getResultData());
        }
    }

    public void popFragment() {
        popFragment(true);
    }

    public void popFragment(final boolean z) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.NavigationFragment.AnonymousClass3 */

            public void run() {
                NavigationFragment.this.popFragmentInternal(z);
            }
        }, z);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void popFragmentInternal(boolean z) {
        AwesomeFragment topFragment = getTopFragment();
        if (topFragment != null) {
            if (FragmentHelper.getLatterFragment(getChildFragmentManager(), topFragment) != null) {
                popToFragmentInternal(this, z);
                return;
            }
            AwesomeFragment aheadFragment = FragmentHelper.getAheadFragment(getChildFragmentManager(), topFragment);
            if (aheadFragment != null) {
                popToFragmentInternal(aheadFragment, z);
            }
        }
    }

    public void popToRootFragment() {
        popToRootFragment(true);
    }

    public void popToRootFragment(final boolean z) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.NavigationFragment.AnonymousClass4 */

            public void run() {
                NavigationFragment.this.popToRootFragmentInternal(z);
            }
        }, z);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void popToRootFragmentInternal(boolean z) {
        if (getRootFragment() != null) {
            popToFragmentInternal(getRootFragment(), z);
        }
    }

    public void replaceFragment(@NonNull final AwesomeFragment awesomeFragment) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.NavigationFragment.AnonymousClass5 */

            public void run() {
                NavigationFragment.this.replaceFragmentInternal(awesomeFragment, null);
            }
        }, true);
    }

    public void replaceFragment(@NonNull final AwesomeFragment awesomeFragment, @NonNull final AwesomeFragment awesomeFragment2) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.NavigationFragment.AnonymousClass6 */

            public void run() {
                NavigationFragment.this.replaceFragmentInternal(awesomeFragment, awesomeFragment2);
            }
        }, true);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void replaceFragmentInternal(AwesomeFragment awesomeFragment, AwesomeFragment awesomeFragment2) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        FragmentHelper.executePendingTransactionsSafe(childFragmentManager);
        AwesomeFragment topFragment = getTopFragment();
        if (topFragment != null) {
            if (awesomeFragment2 == null) {
                awesomeFragment2 = topFragment;
            }
            AwesomeFragment aheadFragment = FragmentHelper.getAheadFragment(childFragmentManager, awesomeFragment2);
            topFragment.setAnimation(PresentAnimation.Fade);
            topFragment.setUserVisibleHint(false);
            if (aheadFragment != null) {
                aheadFragment.setAnimation(PresentAnimation.Fade);
            }
            childFragmentManager.popBackStack(awesomeFragment2.getSceneId(), 1);
            FragmentTransaction beginTransaction = childFragmentManager.beginTransaction();
            beginTransaction.setReorderingAllowed(true);
            beginTransaction.setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            if (aheadFragment != null && aheadFragment.isAdded()) {
                beginTransaction.hide(aheadFragment);
            }
            awesomeFragment.setAnimation(PresentAnimation.None);
            beginTransaction.add(R.id.navigation_content, awesomeFragment, awesomeFragment.getSceneId());
            beginTransaction.addToBackStack(awesomeFragment.getSceneId());
            beginTransaction.commit();
        }
    }

    public void replaceToRootFragment(@NonNull final AwesomeFragment awesomeFragment) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.NavigationFragment.AnonymousClass7 */

            public void run() {
                NavigationFragment.this.replaceToRootFragmentInternal(awesomeFragment);
            }
        }, true);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void replaceToRootFragmentInternal(AwesomeFragment awesomeFragment) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        FragmentHelper.executePendingTransactionsSafe(childFragmentManager);
        AwesomeFragment topFragment = getTopFragment();
        AwesomeFragment rootFragment2 = getRootFragment();
        if (topFragment != null && rootFragment2 != null) {
            topFragment.setAnimation(PresentAnimation.Fade);
            rootFragment2.setAnimation(PresentAnimation.Fade);
            topFragment.setUserVisibleHint(false);
            childFragmentManager.popBackStack(rootFragment2.getSceneId(), 1);
            FragmentTransaction beginTransaction = childFragmentManager.beginTransaction();
            beginTransaction.setReorderingAllowed(true);
            beginTransaction.setTransition(FragmentTransaction.TRANSIT_FRAGMENT_OPEN);
            awesomeFragment.setAnimation(PresentAnimation.None);
            beginTransaction.add(R.id.navigation_content, awesomeFragment, awesomeFragment.getSceneId());
            beginTransaction.addToBackStack(awesomeFragment.getSceneId());
            beginTransaction.commit();
        }
    }

    @Nullable
    public AwesomeFragment getTopFragment() {
        if (isAdded()) {
            return (AwesomeFragment) getChildFragmentManager().findFragmentById(R.id.navigation_content);
        }
        return null;
    }

    @Override // me.listenzz.navigation.AwesomeFragment
    @Nullable
    public NavigationFragment getNavigationFragment() {
        NavigationFragment navigationFragment = super.getNavigationFragment();
        if (navigationFragment != null) {
            for (AwesomeFragment parentAwesomeFragment = navigationFragment.getParentAwesomeFragment(); parentAwesomeFragment != null; parentAwesomeFragment = parentAwesomeFragment.getParentAwesomeFragment()) {
                if ((parentAwesomeFragment instanceof NavigationFragment) && parentAwesomeFragment.getWindow() == navigationFragment.getWindow()) {
                    throw new IllegalStateException("should not nest NavigationFragment in the same window.");
                }
            }
        }
        return navigationFragment;
    }

    public SwipeBackLayout getSwipeBackLayout() {
        return this.swipeBackLayout;
    }

    @Override // me.listenzz.navigation.SwipeBackLayout.SwipeListener
    public void onViewDragStateChanged(int i, float f) {
        TabBarFragment tabBarFragment;
        AwesomeFragment topFragment = getTopFragment();
        if (topFragment != null) {
            if (i == 1) {
                AwesomeFragment aheadFragment = FragmentHelper.getAheadFragment(getChildFragmentManager(), topFragment);
                if (aheadFragment != null && shouldTransitionWithStatusBar(aheadFragment, topFragment)) {
                    AppUtils.setStatusBarColor(getWindow(), topFragment.preferredStatusBarColor(), false);
                }
                if (!(aheadFragment == null || aheadFragment.getView() == null)) {
                    aheadFragment.getView().setVisibility(0);
                }
                if (aheadFragment != null && aheadFragment == getRootFragment() && aheadFragment.shouldHideTabBarWhenPushed() && (tabBarFragment = getTabBarFragment()) != null && tabBarFragment.getTabBar() != null && tabBarFragment.getView() != null) {
                    View tabBar = tabBarFragment.getTabBar();
                    if (tabBar.getMeasuredWidth() == 0) {
                        tabBar.measure(View.MeasureSpec.makeMeasureSpec(tabBarFragment.getView().getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
                        tabBar.layout(0, 0, tabBar.getMeasuredWidth(), tabBar.getMeasuredHeight());
                    }
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), AppUtils.createBitmapFromView(tabBar));
                    bitmapDrawable.setBounds(0, tabBarFragment.getView().getHeight() - tabBar.getHeight(), tabBar.getMeasuredWidth(), tabBarFragment.getView().getHeight());
                    this.swipeBackLayout.setTabBar(bitmapDrawable);
                }
            } else if (i == 0) {
                AwesomeFragment aheadFragment2 = FragmentHelper.getAheadFragment(getChildFragmentManager(), topFragment);
                if (!(aheadFragment2 == null || aheadFragment2.getView() == null)) {
                    aheadFragment2.getView().setVisibility(8);
                }
                if (aheadFragment2 != null && f >= 1.0f) {
                    FragmentManager childFragmentManager = getChildFragmentManager();
                    FragmentHelper.executePendingTransactionsSafe(childFragmentManager);
                    topFragment.setAnimation(PresentAnimation.None);
                    aheadFragment2.setAnimation(PresentAnimation.None);
                    topFragment.setUserVisibleHint(false);
                    childFragmentManager.popBackStack(aheadFragment2.getSceneId(), 0);
                    FragmentHelper.executePendingTransactionsSafe(childFragmentManager);
                    aheadFragment2.onFragmentResult(topFragment.getRequestCode(), topFragment.getResultCode(), topFragment.getResultData());
                }
                if (aheadFragment2 != null && shouldTransitionWithStatusBar(aheadFragment2, topFragment)) {
                    setNeedsStatusBarAppearanceUpdate(false);
                }
                this.swipeBackLayout.setTabBar(null);
            }
        }
    }

    @Override // me.listenzz.navigation.SwipeBackLayout.SwipeListener
    public boolean shouldSwipeBack() {
        AwesomeFragment topFragment = getTopFragment();
        if (topFragment != null && this.style.isSwipeBackEnabled() && getChildFragmentCountAtBackStack() > 1 && topFragment.isBackInteractive() && topFragment.isSwipeBackEnabled()) {
            return true;
        }
        return false;
    }

    private boolean shouldTransitionWithStatusBar(AwesomeFragment awesomeFragment, AwesomeFragment awesomeFragment2) {
        return isStatusBarTranslucent() && !AppUtils.shouldAdjustStatusBarColor(this) && awesomeFragment.preferredStatusBarColor() != 0 && awesomeFragment.preferredStatusBarColor() == awesomeFragment2.preferredStatusBarColor() && awesomeFragment2.preferredToolbarAlpha() == 255 && awesomeFragment.preferredToolbarAlpha() == 255;
    }
}

package me.listenzz.navigation;

import android.graphics.Color;
import android.os.Bundle;
import android.support.annotation.AnimRes;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TabBarFragment extends AwesomeFragment {
    private static final String SAVED_BOTTOM_BAR_HIDDEN = "nav_tab_bar_hidden";
    private static final String SAVED_FRAGMENT_TAGS = "nav_fragment_tags";
    private static final String SAVED_SELECTED_INDEX = "nav_selected_index";
    private static final String SAVED_TAB_BAR_PROVIDER_CLASS_NAME = "nav_tab_bar_provider_class_name";
    private ArrayList<String> fragmentTags = new ArrayList<>();
    private List<AwesomeFragment> fragments;
    private int selectedIndex;
    private View tabBar;
    private boolean tabBarHidden;
    private TabBarProvider tabBarProvider = new DefaultTabBarProvider();

    @Override // me.listenzz.navigation.AwesomeFragment
    public boolean isParentFragment() {
        return true;
    }

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.nav_fragment_tabbar, viewGroup, false);
    }

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            this.fragmentTags = bundle.getStringArrayList(SAVED_FRAGMENT_TAGS);
            this.fragments = new ArrayList();
            FragmentManager childFragmentManager = getChildFragmentManager();
            int size = this.fragmentTags.size();
            for (int i = 0; i < size; i++) {
                this.fragments.add((AwesomeFragment) childFragmentManager.findFragmentByTag(this.fragmentTags.get(i)));
            }
            this.selectedIndex = bundle.getInt(SAVED_SELECTED_INDEX);
            this.tabBarHidden = bundle.getBoolean(SAVED_BOTTOM_BAR_HIDDEN, false);
            String string = bundle.getString(SAVED_TAB_BAR_PROVIDER_CLASS_NAME);
            if (string != null) {
                try {
                    this.tabBarProvider = (TabBarProvider) Class.forName(string).newInstance();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else {
            List<AwesomeFragment> list = this.fragments;
            if (list == null || list.size() == 0) {
                throw new IllegalArgumentException("必须使用 `setChildFragments` 设置 childFragments ");
            }
            setChildFragmentsInternal(this.fragments);
        }
        if (this.tabBarProvider != null) {
            ArrayList arrayList = new ArrayList();
            int size2 = this.fragments.size();
            for (int i2 = 0; i2 < size2; i2++) {
                arrayList.add(this.fragments.get(i2).getTabBarItem());
            }
            View onCreateTabBar = this.tabBarProvider.onCreateTabBar(arrayList, this, bundle);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            ((FrameLayout) view).addView(onCreateTabBar, layoutParams);
            this.tabBar = onCreateTabBar;
        }
        if (!(bundle == null || !this.tabBarHidden || getTabBar() == null)) {
            hideTabBar();
        }
    }

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putStringArrayList(SAVED_FRAGMENT_TAGS, this.fragmentTags);
        bundle.putInt(SAVED_SELECTED_INDEX, this.selectedIndex);
        bundle.putBoolean(SAVED_BOTTOM_BAR_HIDDEN, this.tabBarHidden);
        TabBarProvider tabBarProvider2 = this.tabBarProvider;
        if (tabBarProvider2 != null) {
            bundle.putString(SAVED_TAB_BAR_PROVIDER_CLASS_NAME, tabBarProvider2.getClass().getName());
            this.tabBarProvider.onSaveInstanceState(bundle);
        }
    }

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onDestroyView() {
        TabBarProvider tabBarProvider2 = this.tabBarProvider;
        if (tabBarProvider2 != null) {
            tabBarProvider2.onDestroyTabBar();
            this.tabBar = null;
        }
        super.onDestroyView();
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public AwesomeFragment childFragmentForAppearance() {
        return getSelectedFragment();
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public Integer preferredNavigationBarColor() {
        Integer preferredNavigationBarColor = super.preferredNavigationBarColor();
        if (preferredNavigationBarColor != null) {
            return preferredNavigationBarColor;
        }
        if (this.tabBarHidden) {
            return null;
        }
        return Integer.valueOf(Color.parseColor(this.style.getTabBarBackgroundColor()));
    }

    public void setChildFragments(AwesomeFragment... awesomeFragmentArr) {
        setChildFragments(Arrays.asList(awesomeFragmentArr));
    }

    public void setChildFragments(List<AwesomeFragment> list) {
        if (!isAdded()) {
            this.fragments = list;
            return;
        }
        throw new IllegalStateException("TabBarFragment 已经处于 added 状态，不能再设置 childFragments");
    }

    public List<AwesomeFragment> getChildFragments() {
        return this.fragments;
    }

    private void setChildFragmentsInternal(List<AwesomeFragment> list) {
        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            AwesomeFragment awesomeFragment = list.get(i);
            this.fragmentTags.add(awesomeFragment.getSceneId());
            beginTransaction.add(R.id.tabs_content, awesomeFragment, awesomeFragment.getSceneId());
            if (i == this.selectedIndex) {
                beginTransaction.setPrimaryNavigationFragment(awesomeFragment);
            } else {
                beginTransaction.hide(awesomeFragment);
            }
        }
        beginTransaction.commit();
        setSelectedIndex(this.selectedIndex);
    }

    public void setSelectedFragment(AwesomeFragment awesomeFragment) {
        setSelectedIndex(this.fragments.indexOf(awesomeFragment));
    }

    @Nullable
    public AwesomeFragment getSelectedFragment() {
        List<AwesomeFragment> list = this.fragments;
        if (list == null) {
            return null;
        }
        AwesomeFragment awesomeFragment = list.get(getSelectedIndex());
        if (awesomeFragment.isAdded()) {
            return awesomeFragment;
        }
        return null;
    }

    public int getSelectedIndex() {
        return this.selectedIndex;
    }

    public void setSelectedIndex(final int i) {
        if (isAdded()) {
            scheduleTaskAtStarted(new Runnable() {
                /* class me.listenzz.navigation.TabBarFragment.AnonymousClass1 */

                public void run() {
                    TabBarFragment.this.setSelectedIndexInternal(i);
                }
            });
        } else {
            this.selectedIndex = i;
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void setSelectedIndexInternal(int i) {
        TabBarProvider tabBarProvider2 = this.tabBarProvider;
        if (tabBarProvider2 != null) {
            tabBarProvider2.setSelectedIndex(i);
        }
        if (this.selectedIndex != i) {
            this.selectedIndex = i;
            FragmentManager childFragmentManager = getChildFragmentManager();
            FragmentHelper.executePendingTransactionsSafe(childFragmentManager);
            Fragment primaryNavigationFragment = childFragmentManager.getPrimaryNavigationFragment();
            AwesomeFragment awesomeFragment = this.fragments.get(i);
            FragmentTransaction beginTransaction = childFragmentManager.beginTransaction();
            beginTransaction.setPrimaryNavigationFragment(awesomeFragment);
            if (primaryNavigationFragment != null && primaryNavigationFragment.isAdded()) {
                beginTransaction.hide(primaryNavigationFragment);
            }
            beginTransaction.show(awesomeFragment);
            beginTransaction.commit();
            if (this.tabBar != null) {
                NavigationFragment navigationFragment = awesomeFragment.getNavigationFragment();
                if (navigationFragment == null || !navigationFragment.shouldHideTabBarWhenPushed()) {
                    showTabBar();
                } else if (navigationFragment.getChildFragmentCountAtBackStack() <= 1) {
                    showTabBar();
                } else {
                    hideTabBar();
                }
            }
        }
    }

    public <T extends View> T getTabBar() {
        return (T) this.tabBar;
    }

    public void setTabBarProvider(TabBarProvider tabBarProvider2) {
        this.tabBarProvider = tabBarProvider2;
    }

    public TabBarProvider getTabBarProvider() {
        return this.tabBarProvider;
    }

    public void updateTabBar(Bundle bundle) {
        TabBarProvider tabBarProvider2 = this.tabBarProvider;
        if (tabBarProvider2 != null && bundle != null) {
            tabBarProvider2.updateTabBar(bundle);
        }
    }

    /* access modifiers changed from: package-private */
    public void showTabBarWhenPop(@AnimRes int i) {
        if (this.tabBar != null) {
            this.tabBarHidden = false;
            setNeedsNavigationBarAppearanceUpdate();
            if (i != R.anim.nav_none) {
                Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), i);
                loadAnimation.setAnimationListener(new TabBarAnimationListener(false));
                this.tabBar.startAnimation(loadAnimation);
                return;
            }
            this.tabBar.setTranslationY(0.0f);
        }
    }

    /* access modifiers changed from: package-private */
    public void hideTabBarWhenPush(@AnimRes int i) {
        if (this.tabBar != null) {
            this.tabBarHidden = true;
            setNeedsNavigationBarAppearanceUpdate();
            if (i != R.anim.nav_none) {
                Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), i);
                loadAnimation.setAnimationListener(new TabBarAnimationListener(true));
                this.tabBar.startAnimation(loadAnimation);
                return;
            }
            View view = this.tabBar;
            view.setTranslationY((float) view.getHeight());
        }
    }

    private void showTabBar() {
        View view = this.tabBar;
        if (view != null) {
            this.tabBarHidden = false;
            view.setTranslationY(0.0f);
            setNeedsNavigationBarAppearanceUpdate();
        }
    }

    private void hideTabBar() {
        View view = this.tabBar;
        if (view != null) {
            this.tabBarHidden = true;
            int height = view.getHeight();
            if (height == 0) {
                height = (int) (getResources().getDimension(R.dimen.bottom_navigation_height) * 2.0f);
            }
            this.tabBar.setTranslationY((float) height);
            if (isResumed()) {
                setNeedsNavigationBarAppearanceUpdate();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public class TabBarAnimationListener implements Animation.AnimationListener {
        boolean hidden;

        public void onAnimationRepeat(Animation animation) {
        }

        TabBarAnimationListener(boolean z) {
            this.hidden = z;
        }

        public void onAnimationStart(Animation animation) {
            if (TabBarFragment.this.tabBar != null && !this.hidden) {
                TabBarFragment.this.tabBar.setTranslationY(0.0f);
            }
        }

        public void onAnimationEnd(Animation animation) {
            if (TabBarFragment.this.tabBar != null && this.hidden) {
                TabBarFragment.this.tabBar.setTranslationY((float) (TabBarFragment.this.tabBar.getHeight() * 2));
            }
        }
    }
}

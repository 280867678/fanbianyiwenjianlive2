package me.listenzz.navigation;

import android.annotation.TargetApi;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.CallSuper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.StringRes;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.app.InternalFragment;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import me.listenzz.navigation.DialogFrameLayout;

public abstract class AwesomeFragment extends InternalFragment {
    private static final String ARGS_REQUEST_CODE = "nav_request_code";
    private static final String SAVED_ANIMATION_TYPE = "nav_animation_type";
    private static final String SAVED_SCENE_ID = "nav_scene_id";
    private static final String SAVED_STATE_DEFINES_PRESENTATION_CONTEXT = "defines_presentation_context";
    private static final String SAVED_TAB_BAR_ITEM = "nav_tab_bar_item";
    public static final String TAG = "Navigation";
    private boolean animatingOut = false;
    private PresentAnimation animation = null;
    private AnimationType animationType = AnimationType.None;
    boolean callSuperOnViewCreated;
    private boolean definesPresentationContext;
    FragmentManager.FragmentLifecycleCallbacks fragmentLifecycleCallbacks = new FragmentManager.FragmentLifecycleCallbacks() {
        /* class me.listenzz.navigation.AwesomeFragment.AnonymousClass1 */

        @Override // android.support.v4.app.FragmentManager.FragmentLifecycleCallbacks
        public void onFragmentDestroyed(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            if (fragmentManager == fragment.getFragmentManager() && AwesomeFragment.this.getTargetFragment() == fragment) {
                AwesomeFragment.this.setTargetFragment(fragment.getTargetFragment(), fragment.getTargetRequestCode());
            }
        }
    };
    private SoftInputLayoutListener globalLayoutListener;
    private ToolbarButtonItem leftBarButtonItem;
    private ToolbarButtonItem[] leftBarButtonItems;
    private LifecycleDelegate lifecycleDelegate = new LifecycleDelegate(this);
    private PresentableActivity presentableActivity;
    private int requestCode;
    private Bundle result;
    private int resultCode;
    private ToolbarButtonItem rightBarButtonItem;
    private ToolbarButtonItem[] rightBarButtonItems;
    private String sceneId;
    protected Style style;
    private TabBarItem tabBarItem;
    private volatile AwesomeToolbar toolbar;
    private boolean viewAppear;

    /* access modifiers changed from: protected */
    @Nullable
    public AwesomeFragment childFragmentForAppearance() {
        return null;
    }

    /* access modifiers changed from: protected */
    public boolean hidesBottomBarWhenPushed() {
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean isBackInteractive() {
        return true;
    }

    public boolean isParentFragment() {
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean isSwipeBackEnabled() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onCustomStyle(@NonNull Style style2) {
    }

    /* access modifiers changed from: protected */
    @CallSuper
    public void onViewDisappear() {
    }

    /* access modifiers changed from: protected */
    public boolean shouldHideBackButton() {
        return false;
    }

    @Override // android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentActivity activity = getActivity();
        if (activity instanceof PresentableActivity) {
            this.presentableActivity = (PresentableActivity) activity;
            return;
        }
        throw new IllegalArgumentException("Activity must implements PresentableActivity!");
    }

    @Override // android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onDetach() {
        this.presentableActivity = null;
        super.onDetach();
    }

    @Override // android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.sceneId = bundle.getString(SAVED_SCENE_ID);
            this.animationType = AnimationType.valueOf(bundle.getString(SAVED_ANIMATION_TYPE));
            this.tabBarItem = (TabBarItem) bundle.getParcelable(SAVED_TAB_BAR_ITEM);
            this.definesPresentationContext = bundle.getBoolean(SAVED_STATE_DEFINES_PRESENTATION_CONTEXT, false);
        }
        setResult(0, null);
        requireFragmentManager().registerFragmentLifecycleCallbacks(this.fragmentLifecycleCallbacks, true);
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        requireFragmentManager().unregisterFragmentLifecycleCallbacks(this.fragmentLifecycleCallbacks);
    }

    @Override // android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString(SAVED_SCENE_ID, this.sceneId);
        bundle.putString(SAVED_ANIMATION_TYPE, this.animationType.name());
        bundle.putParcelable(SAVED_TAB_BAR_ITEM, this.tabBarItem);
        bundle.putBoolean(SAVED_STATE_DEFINES_PRESENTATION_CONTEXT, this.definesPresentationContext);
    }

    @Override // android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    @NonNull
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        boolean z = false;
        if (getShowsDialog()) {
            setStyle(0, R.style.Theme_Nav_FullScreenDialog);
        }
        super.onGetLayoutInflater(bundle);
        LayoutInflater layoutInflater = requireActivity().getLayoutInflater();
        Window window = getWindow();
        if (window != null && window.isFloating()) {
            z = true;
        }
        if (getShowsDialog() && !z) {
            layoutInflater = new DialogLayoutInflater(requireContext(), layoutInflater, new DialogFrameLayout.OnTouchOutsideListener() {
                /* class me.listenzz.navigation.AwesomeFragment.AnonymousClass2 */

                @Override // me.listenzz.navigation.DialogFrameLayout.OnTouchOutsideListener
                public void onTouchOutside() {
                    if (AwesomeFragment.this.isCancelable()) {
                        AwesomeFragment.this.dismissDialog();
                    }
                }
            });
        }
        if (this.style == null) {
            try {
                this.style = this.presentableActivity.getStyle().clone();
                onCustomStyle(this.style);
            } catch (CloneNotSupportedException e) {
                e.printStackTrace();
                this.style = this.presentableActivity.getStyle();
            }
        }
        return layoutInflater;
    }

    @Override // android.support.v4.app.Fragment
    @CallSuper
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (!getShowsDialog()) {
            if (!isParentFragment()) {
                setBackgroundDrawable(view, new ColorDrawable(this.style.getScreenBackgroundColor()));
            }
            handleNavigationFragmentStuff(view);
        } else {
            setupDialog();
            scheduleTaskAtStarted(new Runnable() {
                /* class me.listenzz.navigation.AwesomeFragment.AnonymousClass3 */

                public void run() {
                    AwesomeFragment.this.animateIn();
                }
            });
        }
        if (getParentAwesomeFragment() == null || getShowsDialog()) {
            fixKeyboardBugAtKitkat(view, isStatusBarTranslucent());
        }
        this.callSuperOnViewCreated = true;
    }

    @Override // android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onDestroyView() {
        if (getView() != null) {
            AppUtils.hideSoftInput(getView());
            if (this.globalLayoutListener != null) {
                getView().getViewTreeObserver().removeOnGlobalLayoutListener(this.globalLayoutListener);
            }
        }
        super.onDestroyView();
    }

    @Override // android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getView() != null && !this.callSuperOnViewCreated) {
            throw new IllegalStateException("you should call super when override `onViewCreated`");
        }
    }

    private void setBackgroundDrawable(View view, Drawable drawable) {
        Window window;
        view.setBackground(drawable);
        if (!isInDialog() && (window = getWindow()) != null) {
            window.setBackgroundDrawable(null);
        }
    }

    private void notifyViewAppear(boolean z) {
        if (this.viewAppear != z) {
            this.viewAppear = z;
            if (z) {
                onViewAppear();
            } else {
                onViewDisappear();
            }
        }
    }

    /* access modifiers changed from: protected */
    @CallSuper
    public void onViewAppear() {
        if (childFragmentForAppearance() == null) {
            setNeedsStatusBarAppearanceUpdate();
            setNeedsNavigationBarAppearanceUpdate();
        }
    }

    @Override // android.support.v4.app.Fragment
    @CallSuper
    public void onResume() {
        super.onResume();
        if ((getUserVisibleHint() && !isFragmentHidden()) || getShowsDialog()) {
            notifyViewAppear(true);
        }
    }

    @Override // android.support.v4.app.Fragment
    @CallSuper
    public void onPause() {
        super.onPause();
        notifyViewAppear(false);
    }

    public boolean activityHasFormerRoot() {
        PresentableActivity presentableActivity2 = this.presentableActivity;
        if (presentableActivity2 != null) {
            return presentableActivity2.activityHasFormerRoot();
        }
        return false;
    }

    @Override // android.support.v4.app.Fragment
    @CallSuper
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (isFragmentHidden()) {
            notifyViewAppear(false);
        } else if (isResumed() && getUserVisibleHint()) {
            notifyViewAppear(true);
        }
        for (AwesomeFragment awesomeFragment : getChildFragmentsAtAddedList()) {
            awesomeFragment.onHiddenChanged(z);
        }
    }

    public boolean isFragmentHidden() {
        if (super.isHidden()) {
            return true;
        }
        AwesomeFragment parentAwesomeFragment = getParentAwesomeFragment();
        if (parentAwesomeFragment == null || !parentAwesomeFragment.isFragmentHidden()) {
            return false;
        }
        return true;
    }

    @Override // android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            notifyViewAppear(false);
        } else if (isResumed() && !isFragmentHidden()) {
            notifyViewAppear(true);
        }
        for (AwesomeFragment awesomeFragment : getChildFragmentsAtAddedList()) {
            awesomeFragment.setUserVisibleHint(z);
        }
    }

    @Override // android.support.v4.app.Fragment
    public boolean getUserVisibleHint() {
        if (!super.getUserVisibleHint()) {
            return false;
        }
        AwesomeFragment parentAwesomeFragment = getParentAwesomeFragment();
        if (parentAwesomeFragment == null || parentAwesomeFragment.getUserVisibleHint()) {
            return true;
        }
        return false;
    }

    @Override // android.support.v4.app.Fragment
    @CallSuper
    public Animation onCreateAnimation(int i, boolean z, int i2) {
        PresentAnimation animation2 = getAnimation();
        handleHideBottomBarWhenPushed(i, z, animation2);
        AwesomeFragment parentAwesomeFragment = getParentAwesomeFragment();
        if (parentAwesomeFragment != null && parentAwesomeFragment.isRemoving()) {
            return AnimationUtils.loadAnimation(getContext(), R.anim.nav_delay);
        }
        if (i == 4097) {
            if (z) {
                return AnimationUtils.loadAnimation(getContext(), animation2.enter);
            }
            return AnimationUtils.loadAnimation(getContext(), animation2.exit);
        } else if (i != 8194) {
            return super.onCreateAnimation(i, z, i2);
        } else {
            if (z) {
                return AnimationUtils.loadAnimation(getContext(), animation2.popEnter);
            }
            return AnimationUtils.loadAnimation(getContext(), animation2.popExit);
        }
    }

    public void scheduleTaskAtStarted(Runnable runnable) {
        scheduleTaskAtStarted(runnable, false);
    }

    public void scheduleTaskAtStarted(Runnable runnable, boolean z) {
        this.lifecycleDelegate.scheduleTaskAtStarted(runnable, z);
    }

    @NonNull
    public String getSceneId() {
        if (this.sceneId == null) {
            this.sceneId = UUID.randomUUID().toString();
        }
        return this.sceneId;
    }

    public boolean definesPresentationContext() {
        return this.definesPresentationContext;
    }

    public void setDefinesPresentationContext(boolean z) {
        this.definesPresentationContext = z;
    }

    /* access modifiers changed from: protected */
    public boolean dispatchBackPressed() {
        FragmentManager childFragmentManager = getChildFragmentManager();
        int backStackEntryCount = childFragmentManager.getBackStackEntryCount();
        Fragment primaryNavigationFragment = childFragmentManager.getPrimaryNavigationFragment();
        boolean z = primaryNavigationFragment instanceof AwesomeFragment;
        if (z && ((AwesomeFragment) primaryNavigationFragment).definesPresentationContext() && backStackEntryCount > 0) {
            AwesomeFragment awesomeFragment = (AwesomeFragment) childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(backStackEntryCount - 1).getName());
            if ((awesomeFragment == null || !awesomeFragment.dispatchBackPressed()) && !onBackPressed()) {
                return false;
            }
            return true;
        } else if (z) {
            if (((AwesomeFragment) primaryNavigationFragment).dispatchBackPressed() || onBackPressed()) {
                return true;
            }
            return false;
        } else if (backStackEntryCount <= 0) {
            return onBackPressed();
        } else {
            AwesomeFragment awesomeFragment2 = (AwesomeFragment) childFragmentManager.findFragmentByTag(childFragmentManager.getBackStackEntryAt(backStackEntryCount - 1).getName());
            if ((awesomeFragment2 == null || !awesomeFragment2.dispatchBackPressed()) && !onBackPressed()) {
                return false;
            }
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public boolean onBackPressed() {
        AwesomeFragment parentAwesomeFragment;
        if (!this.definesPresentationContext || (parentAwesomeFragment = getParentAwesomeFragment()) == null || parentAwesomeFragment.getChildFragmentCountAtBackStack() <= 0) {
            return false;
        }
        dismissFragment();
        return true;
    }

    public void presentFragment(@NonNull final AwesomeFragment awesomeFragment, final int i) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.AwesomeFragment.AnonymousClass4 */

            public void run() {
                if (!AwesomeFragment.this.isInDialog()) {
                    AwesomeFragment parentAwesomeFragment = AwesomeFragment.this.getParentAwesomeFragment();
                    if (parentAwesomeFragment != null) {
                        if (AwesomeFragment.this.definesPresentationContext()) {
                            AwesomeFragment awesomeFragment = AwesomeFragment.this;
                            awesomeFragment.presentFragmentInternal(awesomeFragment, awesomeFragment, i);
                            return;
                        }
                        parentAwesomeFragment.presentFragment(awesomeFragment, i);
                    } else if (AwesomeFragment.this.presentableActivity != null) {
                        FragmentHelper.getArguments(awesomeFragment).putInt(AwesomeFragment.ARGS_REQUEST_CODE, i);
                        AwesomeFragment.this.presentableActivity.presentFragment(awesomeFragment);
                    }
                } else {
                    throw new IllegalStateException("在 dialog 中， 不能执行此操作, 可以考虑再次使用 `showDialog`");
                }
            }
        }, true);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void presentFragmentInternal(AwesomeFragment awesomeFragment, AwesomeFragment awesomeFragment2, int i) {
        FragmentHelper.getArguments(awesomeFragment2).putInt(ARGS_REQUEST_CODE, i);
        awesomeFragment2.setTargetFragment(awesomeFragment, i);
        awesomeFragment2.setDefinesPresentationContext(true);
        FragmentHelper.addFragmentToBackStack(awesomeFragment.requireFragmentManager(), awesomeFragment.getContainerId(), awesomeFragment2, PresentAnimation.Modal);
    }

    public void dismissFragment() {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.AwesomeFragment.AnonymousClass5 */

            public void run() {
                if (!AwesomeFragment.this.isInDialog()) {
                    AwesomeFragment parentAwesomeFragment = AwesomeFragment.this.getParentAwesomeFragment();
                    if (parentAwesomeFragment != null) {
                        if (!AwesomeFragment.this.definesPresentationContext()) {
                            parentAwesomeFragment.dismissFragment();
                        } else if (AwesomeFragment.this.getPresentedFragment() != null) {
                            AwesomeFragment.this.dismissFragmentInternal(null);
                        } else {
                            AwesomeFragment awesomeFragment = (AwesomeFragment) AwesomeFragment.this.getTargetFragment();
                            if (awesomeFragment != null) {
                                AwesomeFragment.this.dismissFragmentInternal(awesomeFragment);
                            }
                        }
                    } else if (AwesomeFragment.this.presentableActivity != null) {
                        AwesomeFragment.this.presentableActivity.dismissFragment(AwesomeFragment.this);
                    }
                } else {
                    throw new IllegalStateException("在 dialog 中， 不能执行此操作, 如需隐藏 dialog , 请调用 `dismissDialog`");
                }
            }
        }, true);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void dismissFragmentInternal(@Nullable AwesomeFragment awesomeFragment) {
        if (awesomeFragment == null) {
            AwesomeFragment presentedFragment = getPresentedFragment();
            AwesomeFragment awesomeFragment2 = (AwesomeFragment) requireFragmentManager().findFragmentByTag(requireFragmentManager().getBackStackEntryAt(requireFragmentManager().getBackStackEntryCount() - 1).getName());
            if (awesomeFragment2 != null && presentedFragment != null) {
                setAnimation(PresentAnimation.Modal);
                awesomeFragment2.setAnimation(PresentAnimation.Modal);
                awesomeFragment2.setUserVisibleHint(false);
                requireFragmentManager().popBackStack(presentedFragment.getSceneId(), 1);
                FragmentHelper.executePendingTransactionsSafe(requireFragmentManager());
                onFragmentResult(awesomeFragment2.getRequestCode(), awesomeFragment2.getResultCode(), awesomeFragment2.getResultData());
                return;
            }
            return;
        }
        setAnimation(PresentAnimation.Modal);
        awesomeFragment.setAnimation(PresentAnimation.Modal);
        setUserVisibleHint(false);
        requireFragmentManager().popBackStack(getSceneId(), 1);
        FragmentHelper.executePendingTransactionsSafe(requireFragmentManager());
        awesomeFragment.onFragmentResult(getRequestCode(), getResultCode(), getResultData());
    }

    @Nullable
    public AwesomeFragment getPresentedFragment() {
        AwesomeFragment parentAwesomeFragment = getParentAwesomeFragment();
        if (parentAwesomeFragment == null) {
            PresentableActivity presentableActivity2 = this.presentableActivity;
            if (presentableActivity2 != null) {
                return presentableActivity2.getPresentedFragment(this);
            }
            return null;
        } else if (!definesPresentationContext()) {
            return parentAwesomeFragment.getPresentedFragment();
        } else {
            if (FragmentHelper.findIndexAtBackStack(requireFragmentManager(), this) != -1) {
                return FragmentHelper.getLatterFragment(requireFragmentManager(), this);
            }
            if (parentAwesomeFragment.getChildFragmentCountAtBackStack() == 0) {
                return null;
            }
            AwesomeFragment awesomeFragment = (AwesomeFragment) requireFragmentManager().findFragmentByTag(requireFragmentManager().getBackStackEntryAt(0).getName());
            if (awesomeFragment == null || !awesomeFragment.isAdded()) {
                return null;
            }
            return awesomeFragment;
        }
    }

    @Nullable
    public AwesomeFragment getPresentingFragment() {
        AwesomeFragment parentAwesomeFragment = getParentAwesomeFragment();
        if (parentAwesomeFragment == null) {
            PresentableActivity presentableActivity2 = this.presentableActivity;
            if (presentableActivity2 != null) {
                return presentableActivity2.getPresentingFragment(this);
            }
            return null;
        } else if (!definesPresentationContext()) {
            return parentAwesomeFragment.getPresentingFragment();
        } else {
            AwesomeFragment awesomeFragment = (AwesomeFragment) getTargetFragment();
            if (awesomeFragment == null || !awesomeFragment.isAdded()) {
                return null;
            }
            return awesomeFragment;
        }
    }

    public void setActivityRootFragment(AwesomeFragment awesomeFragment) {
        PresentableActivity presentableActivity2 = this.presentableActivity;
        if (presentableActivity2 != null) {
            presentableActivity2.setActivityRootFragment(awesomeFragment);
        }
    }

    public void setResult(int i, Bundle bundle) {
        this.result = bundle;
        this.resultCode = i;
        AwesomeFragment parentAwesomeFragment = getParentAwesomeFragment();
        if (parentAwesomeFragment != null && !definesPresentationContext() && !getShowsDialog()) {
            parentAwesomeFragment.setResult(i, bundle);
        }
    }

    public int getRequestCode() {
        if (this.requestCode == 0) {
            this.requestCode = FragmentHelper.getArguments(this).getInt(ARGS_REQUEST_CODE);
        }
        return this.requestCode;
    }

    public int getResultCode() {
        return this.resultCode;
    }

    public Bundle getResultData() {
        return this.result;
    }

    public void onFragmentResult(int i, int i2, @Nullable Bundle bundle) {
        if (this instanceof TabBarFragment) {
            AwesomeFragment selectedFragment = ((TabBarFragment) this).getSelectedFragment();
            if (selectedFragment != null) {
                selectedFragment.onFragmentResult(i, i2, bundle);
            }
        } else if (this instanceof NavigationFragment) {
            AwesomeFragment topFragment = ((NavigationFragment) this).getTopFragment();
            if (topFragment != null) {
                topFragment.onFragmentResult(i, i2, bundle);
            }
        } else if (this instanceof DrawerFragment) {
            AwesomeFragment contentFragment = ((DrawerFragment) this).getContentFragment();
            if (contentFragment != null) {
                contentFragment.onFragmentResult(i, i2, bundle);
            }
        } else {
            for (AwesomeFragment awesomeFragment : getChildFragmentsAtAddedList()) {
                awesomeFragment.onFragmentResult(i, i2, bundle);
            }
        }
    }

    public String getDebugTag() {
        if (getActivity() == null) {
            return null;
        }
        AwesomeFragment parentAwesomeFragment = getParentAwesomeFragment();
        if (parentAwesomeFragment == null) {
            return "#" + getIndexAtAddedList() + "-" + getClass().getSimpleName();
        }
        return parentAwesomeFragment.getDebugTag() + "#" + getIndexAtAddedList() + "-" + getClass().getSimpleName();
    }

    public int getChildFragmentCountAtBackStack() {
        return getChildFragmentManager().getBackStackEntryCount();
    }

    public int getIndexAtBackStack() {
        return FragmentHelper.findIndexAtBackStack(requireFragmentManager(), this);
    }

    public int getIndexAtAddedList() {
        return requireFragmentManager().getFragments().indexOf(this);
    }

    @NonNull
    public List<AwesomeFragment> getChildFragmentsAtAddedList() {
        ArrayList arrayList = new ArrayList();
        if (isAdded()) {
            List<Fragment> fragments = getChildFragmentManager().getFragments();
            int size = fragments.size();
            for (int i = 0; i < size; i++) {
                Fragment fragment = fragments.get(i);
                if ((fragment instanceof AwesomeFragment) && fragment.isAdded()) {
                    arrayList.add((AwesomeFragment) fragment);
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public AwesomeFragment getParentAwesomeFragment() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof AwesomeFragment) {
            return (AwesomeFragment) parentFragment;
        }
        return null;
    }

    public void setAnimation(@Nullable PresentAnimation presentAnimation) {
        this.animation = presentAnimation;
    }

    @NonNull
    public PresentAnimation getAnimation() {
        if (this.animation == null) {
            this.animation = PresentAnimation.None;
        }
        return this.animation;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public BarStyle preferredStatusBarStyle() {
        AwesomeFragment childFragmentForAppearance = childFragmentForAppearance();
        if (childFragmentForAppearance != null) {
            return childFragmentForAppearance.preferredStatusBarStyle();
        }
        if (!getShowsDialog() || Build.VERSION.SDK_INT < 23) {
            return this.style.getStatusBarStyle();
        }
        return (requireActivity().getWindow().getDecorView().getSystemUiVisibility() & 8192) != 0 ? BarStyle.DarkContent : BarStyle.LightContent;
    }

    /* access modifiers changed from: protected */
    public boolean preferredStatusBarHidden() {
        AwesomeFragment childFragmentForAppearance = childFragmentForAppearance();
        if (childFragmentForAppearance != null) {
            return childFragmentForAppearance.preferredStatusBarHidden();
        }
        if (getShowsDialog()) {
            return (requireActivity().getWindow().getAttributes().flags & 1024) != 0;
        }
        return this.style.isStatusBarHidden();
    }

    /* access modifiers changed from: protected */
    public int preferredStatusBarColor() {
        AwesomeFragment childFragmentForAppearance = childFragmentForAppearance();
        if (childFragmentForAppearance != null) {
            return childFragmentForAppearance.preferredStatusBarColor();
        }
        if (getShowsDialog()) {
            return 0;
        }
        return this.style.getStatusBarColor();
    }

    /* access modifiers changed from: protected */
    public boolean preferredStatusBarColorAnimated() {
        AwesomeFragment childFragmentForAppearance = childFragmentForAppearance();
        if (childFragmentForAppearance != null) {
            return childFragmentForAppearance.preferredStatusBarColorAnimated();
        }
        return getAnimation() != PresentAnimation.None && this.style.isStatusBarColorAnimated();
    }

    public void setNeedsStatusBarAppearanceUpdate() {
        setNeedsStatusBarAppearanceUpdate(true);
    }

    public void setNeedsStatusBarAppearanceUpdate(boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            AwesomeFragment parentAwesomeFragment = getParentAwesomeFragment();
            if (getShowsDialog() || parentAwesomeFragment == null) {
                boolean preferredStatusBarHidden = preferredStatusBarHidden();
                setStatusBarHidden(preferredStatusBarHidden);
                BarStyle preferredStatusBarStyle = preferredStatusBarStyle();
                setStatusBarStyle(preferredStatusBarStyle);
                boolean z2 = preferredStatusBarColorAnimated() && z;
                if (preferredStatusBarHidden) {
                    setStatusBarColor(0, z2);
                    return;
                }
                int preferredStatusBarColor = preferredStatusBarColor();
                boolean z3 = !AppUtils.isBlackColor(preferredStatusBarColor, 176);
                if (Build.VERSION.SDK_INT >= 23) {
                    z3 = z3 && preferredStatusBarStyle == BarStyle.LightContent;
                }
                if (z3) {
                    preferredStatusBarColor = Color.parseColor("#4A4A4A");
                }
                if (!getShowsDialog() && isStatusBarTranslucent() && preferredStatusBarColor == preferredToolbarColor()) {
                    preferredStatusBarColor = 0;
                }
                setStatusBarColor(preferredStatusBarColor, z2);
                return;
            }
            parentAwesomeFragment.setNeedsStatusBarAppearanceUpdate(z);
        }
    }

    /* access modifiers changed from: protected */
    @TargetApi(26)
    @Nullable
    public Integer preferredNavigationBarColor() {
        AwesomeFragment childFragmentForAppearance = childFragmentForAppearance();
        if (childFragmentForAppearance != null) {
            return childFragmentForAppearance.preferredNavigationBarColor();
        }
        return this.style.getNavigationBarColor();
    }

    public void setNeedsNavigationBarAppearanceUpdate() {
        if (Build.VERSION.SDK_INT >= 26) {
            if (getShowsDialog()) {
                Integer preferredNavigationBarColor = preferredNavigationBarColor();
                if (preferredNavigationBarColor != null) {
                    setNavigationBarColor(preferredNavigationBarColor.intValue());
                } else if (getAnimationType() == AnimationType.Slide) {
                    setNavigationBarColor(requireActivity().getWindow().getNavigationBarColor());
                } else {
                    setNavigationBarColor(0);
                }
            } else {
                AwesomeFragment parentAwesomeFragment = getParentAwesomeFragment();
                if (parentAwesomeFragment != null) {
                    parentAwesomeFragment.setNeedsNavigationBarAppearanceUpdate();
                    return;
                }
                Integer preferredNavigationBarColor2 = preferredNavigationBarColor();
                if (preferredNavigationBarColor2 != null) {
                    setNavigationBarColor(preferredNavigationBarColor2.intValue());
                    return;
                }
                AwesomeFragment awesomeFragment = this;
                for (AwesomeFragment childFragmentForAppearance = childFragmentForAppearance(); childFragmentForAppearance != null; childFragmentForAppearance = childFragmentForAppearance.childFragmentForAppearance()) {
                    awesomeFragment = childFragmentForAppearance;
                }
                setNavigationBarColor(awesomeFragment.style.getScreenBackgroundColor());
            }
        }
    }

    public void setNavigationBarColor(int i) {
        AppUtils.setNavigationBarColor(getWindow(), i);
    }

    public void setStatusBarStyle(BarStyle barStyle) {
        AppUtils.setStatusBarStyle(getWindow(), barStyle == BarStyle.DarkContent);
    }

    public void setStatusBarHidden(boolean z) {
        AppUtils.setStatusBarHidden(getWindow(), z);
    }

    public void setStatusBarColor(int i, boolean z) {
        AppUtils.setStatusBarColor(getWindow(), i, z);
    }

    public void setStatusBarTranslucent(boolean z) {
        if (getShowsDialog()) {
            AppUtils.setStatusBarTranslucent(getWindow(), z);
        } else {
            this.presentableActivity.setStatusBarTranslucent(z);
        }
    }

    public boolean isStatusBarTranslucent() {
        if (!isInDialog()) {
            PresentableActivity presentableActivity2 = this.presentableActivity;
            if (presentableActivity2 == null || !presentableActivity2.isStatusBarTranslucent()) {
                return false;
            }
            return true;
        } else if (Build.VERSION.SDK_INT >= 21 || this.presentableActivity.isStatusBarTranslucent()) {
            return true;
        } else {
            return false;
        }
    }

    /* access modifiers changed from: protected */
    @CallSuper
    public void onStatusBarTranslucentChanged(boolean z) {
        AwesomeToolbar awesomeToolbar = getAwesomeToolbar();
        if (awesomeToolbar != null) {
            if (z) {
                appendStatusBarPadding(awesomeToolbar, getToolbarHeight());
            } else {
                removeStatusBarPadding(awesomeToolbar, getToolbarHeight());
            }
        }
        if (getView() != null) {
            fixKeyboardBugAtKitkat(getView(), z);
        }
        List<AwesomeFragment> childFragmentsAtAddedList = getChildFragmentsAtAddedList();
        int size = childFragmentsAtAddedList.size();
        for (int i = 0; i < size; i++) {
            childFragmentsAtAddedList.get(i).onStatusBarTranslucentChanged(z);
        }
    }

    public void appendStatusBarPadding(View view, int i) {
        AppUtils.appendStatusBarPadding(view, i);
    }

    public void removeStatusBarPadding(View view, int i) {
        AppUtils.removeStatusBarPadding(view, i);
    }

    private void fixKeyboardBugAtKitkat(View view, boolean z) {
        if (Build.VERSION.SDK_INT != 19) {
            return;
        }
        if (z) {
            if (this.globalLayoutListener == null) {
                this.globalLayoutListener = new SoftInputLayoutListener(view);
                view.getViewTreeObserver().addOnGlobalLayoutListener(this.globalLayoutListener);
            }
        } else if (this.globalLayoutListener != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.globalLayoutListener);
            view.getLayoutParams().height = this.globalLayoutListener.getInitialHeight();
            view.requestLayout();
            this.globalLayoutListener = null;
        }
    }

    @Nullable
    public Window getWindow() {
        Dialog dialog;
        if (isInDialog()) {
            AwesomeFragment awesomeFragment = this;
            while (awesomeFragment != null && !awesomeFragment.getShowsDialog()) {
                awesomeFragment = awesomeFragment.getParentAwesomeFragment();
            }
            if (!(awesomeFragment == null || (dialog = awesomeFragment.getDialog()) == null)) {
                return dialog.getWindow();
            }
        }
        if (getActivity() != null) {
            return getActivity().getWindow();
        }
        return null;
    }

    public boolean isInDialog() {
        if (getShowsDialog()) {
            return true;
        }
        AwesomeFragment parentAwesomeFragment = getParentAwesomeFragment();
        if (parentAwesomeFragment == null || !parentAwesomeFragment.isInDialog()) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void setupDialog() {
        if (Build.VERSION.SDK_INT >= 21) {
            setStatusBarTranslucent(true);
        } else {
            setStatusBarTranslucent(this.presentableActivity.isStatusBarTranslucent());
        }
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        getDialog().setOnKeyListener(new DialogInterface.OnKeyListener() {
            /* class me.listenzz.navigation.AwesomeFragment.AnonymousClass6 */

            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 1 || i != 4) {
                    return false;
                }
                if (!AwesomeFragment.this.dispatchBackPressed() && AwesomeFragment.this.isCancelable()) {
                    AwesomeFragment.this.dismissDialog();
                }
                return true;
            }
        });
    }

    @Override // android.support.v4.app.DialogFragment
    @Deprecated
    public void dismiss() {
        if (!isInDialog()) {
            throw new IllegalStateException("Can't find a dialog, do you mean `dismissFragment`?");
        } else if (!getShowsDialog()) {
            AwesomeFragment parentAwesomeFragment = getParentAwesomeFragment();
            if (parentAwesomeFragment != null) {
                parentAwesomeFragment.dismissDialog();
            }
        } else if (isAdded()) {
            super.dismiss();
        }
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v4.app.InternalFragment, android.support.v4.app.DialogFragment
    public void dismissInternal(boolean z) {
        super.dismissInternal(z);
        Fragment targetFragment = getTargetFragment();
        if ((targetFragment instanceof AwesomeFragment) && targetFragment.isAdded()) {
            FragmentHelper.executePendingTransactionsSafe(requireFragmentManager());
            ((AwesomeFragment) targetFragment).onFragmentResult(getRequestCode(), getResultCode(), getResultData());
        }
    }

    public void dismissDialog() {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.AwesomeFragment.AnonymousClass7 */

            public void run() {
                AwesomeFragment.this.dismissDialogInternal();
            }
        }, true);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void dismissDialogInternal() {
        if (!this.animatingOut) {
            if (getAnimationType() != AnimationType.None) {
                animateOut();
                return;
            }
            AppUtils.hideSoftInput(getView());
            dismiss();
        }
    }

    @Override // android.support.v4.app.DialogFragment
    @Deprecated
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }

    @Override // android.support.v4.app.DialogFragment
    @Deprecated
    public int show(FragmentTransaction fragmentTransaction, String str) {
        return super.show(fragmentTransaction, str);
    }

    public void showDialog(@NonNull final AwesomeFragment awesomeFragment, final int i) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.AwesomeFragment.AnonymousClass8 */

            public void run() {
                AwesomeFragment awesomeFragment = AwesomeFragment.this;
                awesomeFragment.showDialogInternal(awesomeFragment, awesomeFragment, i);
            }
        }, true);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void showDialogInternal(AwesomeFragment awesomeFragment, AwesomeFragment awesomeFragment2, int i) {
        FragmentHelper.getArguments(awesomeFragment2).putInt(ARGS_REQUEST_CODE, i);
        awesomeFragment2.setTargetFragment(awesomeFragment, i);
        awesomeFragment2.show(awesomeFragment.requireFragmentManager(), awesomeFragment2.getSceneId());
    }

    public void setAnimationType(@NonNull AnimationType animationType2) {
        this.animationType = animationType2;
    }

    @NonNull
    public AnimationType getAnimationType() {
        return this.animationType;
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void animateIn() {
        View view = getView();
        if (view instanceof DialogFrameLayout) {
            AnimationType animationType2 = getAnimationType();
            boolean z = animationType2 != AnimationType.None;
            if (!z && ((FrameLayout.LayoutParams) ((DialogFrameLayout) view).getChildAt(0).getLayoutParams()).gravity == 80) {
                animationType2 = AnimationType.Slide;
                setAnimationType(animationType2);
                z = true;
            }
            if (z) {
                View childAt = ((DialogFrameLayout) view).getChildAt(0);
                if (animationType2 == AnimationType.Slide) {
                    animateUpIn(childAt);
                }
            }
        }
    }

    private void animateOut() {
        View view = getView();
        AnimationType animationType2 = getAnimationType();
        if (animationType2 != AnimationType.None && (view instanceof DialogFrameLayout)) {
            View childAt = ((DialogFrameLayout) view).getChildAt(0);
            if (animationType2 == AnimationType.Slide) {
                animateDownOut(childAt);
            }
        }
    }

    private void animateUpIn(@NonNull View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setInterpolator(new DecelerateInterpolator());
        animationSet.setDuration(200);
        animationSet.setFillAfter(true);
        view.startAnimation(animationSet);
    }

    private void animateDownOut(@NonNull View view) {
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, 1.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setInterpolator(new DecelerateInterpolator());
        animationSet.setDuration(200);
        animationSet.setFillAfter(true);
        animationSet.setAnimationListener(createAnimationListener(view));
        view.startAnimation(animationSet);
    }

    private Animation.AnimationListener createAnimationListener(@NonNull final View view) {
        return new Animation.AnimationListener() {
            /* class me.listenzz.navigation.AwesomeFragment.AnonymousClass9 */

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                AwesomeFragment.this.animatingOut = true;
            }

            public void onAnimationEnd(Animation animation) {
                AwesomeFragment.this.animatingOut = false;
                view.post(new Runnable() {
                    /* class me.listenzz.navigation.AwesomeFragment.AnonymousClass9.AnonymousClass1 */

                    public void run() {
                        AwesomeFragment.this.dismiss();
                    }
                });
            }
        };
    }

    @Nullable
    public NavigationFragment getNavigationFragment() {
        AwesomeFragment parentAwesomeFragment;
        if (this instanceof NavigationFragment) {
            return (NavigationFragment) this;
        }
        if (!getShowsDialog() && (parentAwesomeFragment = getParentAwesomeFragment()) != null) {
            return parentAwesomeFragment.getNavigationFragment();
        }
        return null;
    }

    public boolean isNavigationRoot() {
        NavigationFragment navigationFragment = getNavigationFragment();
        if (navigationFragment == null || navigationFragment.getRootFragment() != this) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public boolean shouldHideTabBarWhenPushed() {
        AwesomeFragment rootFragment;
        NavigationFragment navigationFragment = getNavigationFragment();
        if (navigationFragment == null || (rootFragment = navigationFragment.getRootFragment()) == null) {
            return true;
        }
        return rootFragment.hidesBottomBarWhenPushed();
    }

    /* access modifiers changed from: package-private */
    public void handleHideBottomBarWhenPushed(int i, boolean z, PresentAnimation presentAnimation) {
        TabBarFragment tabBarFragment;
        Fragment parentFragment = getParentFragment();
        if ((parentFragment instanceof NavigationFragment) && (tabBarFragment = ((NavigationFragment) parentFragment).getTabBarFragment()) != null && z) {
            int indexAtBackStack = getIndexAtBackStack();
            if (i == 4097) {
                if (indexAtBackStack == 0) {
                    if (tabBarFragment.getTabBar() != null) {
                        tabBarFragment.showTabBarWhenPop(R.anim.nav_none);
                    }
                } else if (indexAtBackStack == 1 && shouldHideTabBarWhenPushed()) {
                    tabBarFragment.hideTabBarWhenPush(presentAnimation.exit);
                }
            } else if (i == 8194 && indexAtBackStack == 0 && shouldHideTabBarWhenPushed()) {
                tabBarFragment.showTabBarWhenPop(presentAnimation.popEnter);
            }
        }
    }

    public AwesomeToolbar getAwesomeToolbar() {
        return this.toolbar;
    }

    private void handleNavigationFragmentStuff(@NonNull View view) {
        if (getParentAwesomeFragment() instanceof NavigationFragment) {
            createToolbarIfNeeded(view);
            adjustBottomPaddingIfNeeded(view);
        }
    }

    private void createToolbarIfNeeded(@NonNull View view) {
        AwesomeToolbar onCreateAwesomeToolbar = onCreateAwesomeToolbar(view);
        if (onCreateAwesomeToolbar != null) {
            customAwesomeToolbar(onCreateAwesomeToolbar);
        }
        this.toolbar = onCreateAwesomeToolbar;
    }

    private void adjustBottomPaddingIfNeeded(final View view) {
        if ((getIndexAtBackStack() == 0 || !shouldHideTabBarWhenPushed()) && Color.alpha(Color.parseColor(this.style.getTabBarBackgroundColor())) == 255) {
            view.post(new Runnable() {
                /* class me.listenzz.navigation.AwesomeFragment.AnonymousClass10 */

                public void run() {
                    TabBarFragment tabBarFragment = AwesomeFragment.this.getTabBarFragment();
                    if (tabBarFragment != null && tabBarFragment.getTabBar() != null) {
                        view.setPadding(0, 0, 0, (int) AwesomeFragment.this.getResources().getDimension(R.dimen.bottom_navigation_height));
                    }
                }
            });
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public AwesomeToolbar onCreateAwesomeToolbar(View view) {
        if (getView() == null || getContext() == null) {
            return null;
        }
        int toolbarHeight = getToolbarHeight();
        AwesomeToolbar awesomeToolbar = new AwesomeToolbar(getContext());
        if (view instanceof LinearLayout) {
            ((LinearLayout) view).addView(awesomeToolbar, 0, new LinearLayout.LayoutParams(-1, toolbarHeight));
        } else if (view instanceof FrameLayout) {
            ((FrameLayout) view).addView(awesomeToolbar, new FrameLayout.LayoutParams(-1, toolbarHeight));
        } else {
            throw new UnsupportedOperationException("AwesomeFragment 无法为 " + view.getClass().getSimpleName() + " 添加 Toolbar. 请重写 onCreateAwesomeToolbar, 这样你就可以自行添加 Toolbar 了。");
        }
        if (isStatusBarTranslucent()) {
            appendStatusBarPadding(awesomeToolbar, getToolbarHeight());
        }
        return awesomeToolbar;
    }

    public int getToolbarHeight() {
        return this.style.getToolbarHeight();
    }

    private void customAwesomeToolbar(AwesomeToolbar awesomeToolbar) {
        awesomeToolbar.setBackgroundColor(preferredToolbarColor());
        awesomeToolbar.setButtonTintColor(this.style.getToolbarTintColor());
        awesomeToolbar.setButtonTextSize(this.style.getToolbarButtonTextSize());
        awesomeToolbar.setTitleTextColor(this.style.getTitleTextColor());
        awesomeToolbar.setTitleTextSize(this.style.getTitleTextSize());
        awesomeToolbar.setTitleGravity(this.style.getTitleGravity());
        if (this.style.isToolbarShadowHidden()) {
            awesomeToolbar.hideShadow();
        } else {
            awesomeToolbar.showShadow(this.style.getShadow(), (float) this.style.getElevation());
        }
        awesomeToolbar.setAlpha(this.style.getToolbarAlpha());
        if (!isNavigationRoot() && !shouldHideBackButton()) {
            awesomeToolbar.setNavigationIcon(this.style.getBackIcon());
            awesomeToolbar.setNavigationOnClickListener(new View.OnClickListener() {
                /* class me.listenzz.navigation.AwesomeFragment.AnonymousClass11 */

                public void onClick(View view) {
                    if (AwesomeFragment.this.getNavigationFragment() != null) {
                        AwesomeFragment.this.getNavigationFragment().dispatchBackPressed();
                    }
                }
            });
        }
    }

    /* access modifiers changed from: protected */
    public int preferredToolbarColor() {
        AwesomeFragment childFragmentForAppearance = childFragmentForAppearance();
        if (childFragmentForAppearance != null) {
            return childFragmentForAppearance.preferredToolbarColor();
        }
        return this.style.getToolbarBackgroundColor();
    }

    /* access modifiers changed from: protected */
    public int preferredToolbarAlpha() {
        AwesomeFragment childFragmentForAppearance = childFragmentForAppearance();
        if (childFragmentForAppearance != null) {
            return childFragmentForAppearance.preferredToolbarAlpha();
        }
        double toolbarAlpha = (double) (this.style.getToolbarAlpha() * 255.0f);
        Double.isNaN(toolbarAlpha);
        return (int) (toolbarAlpha + 0.5d);
    }

    public void setNeedsToolbarAppearanceUpdate() {
        AwesomeToolbar awesomeToolbar = getAwesomeToolbar();
        if (awesomeToolbar != null) {
            customAwesomeToolbar(awesomeToolbar);
            ToolbarButtonItem[] toolbarButtonItemArr = this.leftBarButtonItems;
            if (toolbarButtonItemArr != null) {
                for (ToolbarButtonItem toolbarButtonItem : toolbarButtonItemArr) {
                    toolbarButtonItem.setTintColor(this.style.getToolbarTintColor(), this.style.getToolbarBackgroundColor());
                }
            } else {
                ToolbarButtonItem toolbarButtonItem2 = this.leftBarButtonItem;
                if (toolbarButtonItem2 != null) {
                    toolbarButtonItem2.setTintColor(this.style.getToolbarTintColor(), this.style.getToolbarBackgroundColor());
                }
            }
            ToolbarButtonItem[] toolbarButtonItemArr2 = this.rightBarButtonItems;
            if (toolbarButtonItemArr2 != null) {
                for (ToolbarButtonItem toolbarButtonItem3 : toolbarButtonItemArr2) {
                    toolbarButtonItem3.setTintColor(this.style.getToolbarTintColor(), this.style.getToolbarBackgroundColor());
                }
                return;
            }
            ToolbarButtonItem toolbarButtonItem4 = this.rightBarButtonItem;
            if (toolbarButtonItem4 != null) {
                toolbarButtonItem4.setTintColor(this.style.getToolbarTintColor(), this.style.getToolbarBackgroundColor());
            }
        }
    }

    public void setTitle(@StringRes int i) {
        if (getContext() != null) {
            setTitle(getContext().getText(i));
        }
    }

    public void setTitle(CharSequence charSequence) {
        AwesomeToolbar awesomeToolbar = getAwesomeToolbar();
        if (awesomeToolbar != null) {
            awesomeToolbar.setAwesomeTitle(charSequence);
        }
    }

    public void setLeftBarButtonItems(@Nullable ToolbarButtonItem[] toolbarButtonItemArr) {
        this.leftBarButtonItems = toolbarButtonItemArr;
        AwesomeToolbar awesomeToolbar = getAwesomeToolbar();
        if (awesomeToolbar != null) {
            awesomeToolbar.clearLeftButtons();
            if (toolbarButtonItemArr != null) {
                for (ToolbarButtonItem toolbarButtonItem : toolbarButtonItemArr) {
                    awesomeToolbar.addLeftButton(toolbarButtonItem);
                }
            } else if (!isNavigationRoot() && !shouldHideBackButton()) {
                awesomeToolbar.setNavigationIcon(this.style.getBackIcon());
                awesomeToolbar.setNavigationOnClickListener(new View.OnClickListener() {
                    /* class me.listenzz.navigation.AwesomeFragment.AnonymousClass12 */

                    public void onClick(View view) {
                        NavigationFragment navigationFragment = AwesomeFragment.this.getNavigationFragment();
                        if (navigationFragment != null) {
                            navigationFragment.popFragment();
                        }
                    }
                });
            }
        }
    }

    @Nullable
    public ToolbarButtonItem[] getLeftBarButtonItems() {
        return this.leftBarButtonItems;
    }

    public void setRightBarButtonItems(@Nullable ToolbarButtonItem[] toolbarButtonItemArr) {
        this.rightBarButtonItems = toolbarButtonItemArr;
        AwesomeToolbar awesomeToolbar = getAwesomeToolbar();
        if (awesomeToolbar != null) {
            awesomeToolbar.clearRightButtons();
            if (toolbarButtonItemArr != null) {
                for (ToolbarButtonItem toolbarButtonItem : toolbarButtonItemArr) {
                    awesomeToolbar.addRightButton(toolbarButtonItem);
                }
            }
        }
    }

    @Nullable
    public ToolbarButtonItem[] getRightBarButtonItems() {
        return this.rightBarButtonItems;
    }

    public void setLeftBarButtonItem(@Nullable ToolbarButtonItem toolbarButtonItem) {
        this.leftBarButtonItem = toolbarButtonItem;
        AwesomeToolbar awesomeToolbar = getAwesomeToolbar();
        if (awesomeToolbar == null) {
            return;
        }
        if (toolbarButtonItem == null) {
            awesomeToolbar.clearLeftButton();
            if (!isNavigationRoot() && !shouldHideBackButton()) {
                awesomeToolbar.setNavigationIcon(this.style.getBackIcon());
                awesomeToolbar.setNavigationOnClickListener(new View.OnClickListener() {
                    /* class me.listenzz.navigation.AwesomeFragment.AnonymousClass13 */

                    public void onClick(View view) {
                        if (AwesomeFragment.this.getNavigationFragment() != null) {
                            AwesomeFragment.this.getNavigationFragment().dispatchBackPressed();
                        }
                    }
                });
                return;
            }
            return;
        }
        awesomeToolbar.setLeftButton(toolbarButtonItem);
        toolbarButtonItem.attach(awesomeToolbar.getLeftButton());
    }

    @Nullable
    public ToolbarButtonItem getLeftBarButtonItem() {
        return this.leftBarButtonItem;
    }

    public void setRightBarButtonItem(@Nullable ToolbarButtonItem toolbarButtonItem) {
        this.rightBarButtonItem = toolbarButtonItem;
        AwesomeToolbar awesomeToolbar = getAwesomeToolbar();
        if (awesomeToolbar == null) {
            return;
        }
        if (toolbarButtonItem == null) {
            awesomeToolbar.clearRightButton();
            return;
        }
        awesomeToolbar.setRightButton(toolbarButtonItem);
        toolbarButtonItem.attach(awesomeToolbar.getRightButton());
    }

    @Nullable
    public ToolbarButtonItem getRightBarButtonItem() {
        return this.rightBarButtonItem;
    }

    @Nullable
    public TabBarFragment getTabBarFragment() {
        AwesomeFragment parentAwesomeFragment;
        if (this instanceof TabBarFragment) {
            return (TabBarFragment) this;
        }
        if (!getShowsDialog() && (parentAwesomeFragment = getParentAwesomeFragment()) != null) {
            return parentAwesomeFragment.getTabBarFragment();
        }
        return null;
    }

    public void setTabBarItem(@Nullable TabBarItem tabBarItem2) {
        this.tabBarItem = tabBarItem2;
    }

    @Nullable
    public TabBarItem getTabBarItem() {
        return this.tabBarItem;
    }

    @Nullable
    public DrawerFragment getDrawerFragment() {
        AwesomeFragment parentAwesomeFragment;
        if (this instanceof DrawerFragment) {
            return (DrawerFragment) this;
        }
        if (!getShowsDialog() && (parentAwesomeFragment = getParentAwesomeFragment()) != null) {
            return parentAwesomeFragment.getDrawerFragment();
        }
        return null;
    }
}

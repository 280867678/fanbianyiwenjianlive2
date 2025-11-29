package me.listenzz.navigation;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.FragmentManager;
import android.support.v4.view.GravityCompat;
import android.support.v4.widget.DrawerLayout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

public class DrawerFragment extends AwesomeFragment implements DrawerLayout.DrawerListener {
    private static final String MAX_DRAWER_WIDTH_KEY = "MAX_DRAWER_WIDTH_KEY";
    private static final String MIN_DRAWER_MARGIN_KEY = "MIN_DRAWER_MARGIN_KEY";
    boolean closed = true;
    private boolean closing;
    private AwesomeFragment contentFragment;
    private DrawerLayout drawerLayout;
    private int maxDrawerWidth;
    private AwesomeFragment menuFragment;
    private int minDrawerMargin = 64;
    boolean opened = false;
    private boolean opening;

    @Override // me.listenzz.navigation.AwesomeFragment
    public boolean isParentFragment() {
        return true;
    }

    @Override // android.support.v4.widget.DrawerLayout.DrawerListener
    public void onDrawerStateChanged(int i) {
    }

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.nav_fragment_drawer, viewGroup, false);
        this.drawerLayout = (DrawerLayout) inflate.findViewById(R.id.drawer);
        this.drawerLayout.addDrawerListener(this);
        if (bundle != null) {
            this.minDrawerMargin = bundle.getInt(MIN_DRAWER_MARGIN_KEY, 64);
            this.maxDrawerWidth = bundle.getInt(MAX_DRAWER_WIDTH_KEY);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((FrameLayout) this.drawerLayout.findViewById(R.id.drawer_menu)).getLayoutParams();
        int screenWidth = AppUtils.getScreenWidth(requireContext());
        int dp2px = AppUtils.dp2px(requireContext(), (float) this.minDrawerMargin);
        if (dp2px > screenWidth) {
            dp2px = screenWidth;
        } else if (dp2px < 0) {
            dp2px = 0;
        }
        int i = this.maxDrawerWidth;
        if (i <= 0 || i > screenWidth) {
            this.maxDrawerWidth = screenWidth;
        }
        marginLayoutParams.rightMargin = Math.max(dp2px, screenWidth - AppUtils.dp2px(requireContext(), (float) this.maxDrawerWidth)) - AppUtils.dp2px(requireContext(), 64.0f);
        return inflate;
    }

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (bundle != null) {
            return;
        }
        if (this.contentFragment == null) {
            throw new IllegalArgumentException("必须调用 `setContentFragment` 设置 contentFragment");
        } else if (this.menuFragment != null) {
            FragmentHelper.addFragmentToAddedList(getChildFragmentManager(), R.id.drawer_content, this.contentFragment);
            this.menuFragment.setUserVisibleHint(false);
            FragmentHelper.addFragmentToAddedList(getChildFragmentManager(), R.id.drawer_menu, this.menuFragment, false);
        } else {
            throw new IllegalArgumentException("必须调用 `setMenuFragment` 设置 menuFragment");
        }
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public void onViewAppear() {
        boolean isMenuOpened = isMenuOpened();
        this.opening = isMenuOpened;
        this.opened = isMenuOpened;
        this.closed = !isMenuOpened();
        super.onViewAppear();
    }

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt(MIN_DRAWER_MARGIN_KEY, this.minDrawerMargin);
        bundle.putInt(MAX_DRAWER_WIDTH_KEY, this.maxDrawerWidth);
    }

    @Override // me.listenzz.navigation.AwesomeFragment, android.support.v4.app.Fragment, android.support.v4.app.DialogFragment
    public void onDestroyView() {
        this.drawerLayout.removeDrawerListener(this);
        super.onDestroyView();
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public AwesomeFragment childFragmentForAppearance() {
        return getContentFragment();
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public boolean preferredStatusBarHidden() {
        return shouldHideStatusBarWhenMenuOpened() || super.preferredStatusBarHidden();
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public int preferredStatusBarColor() {
        if ((this.opening || this.opened) && isStatusBarTranslucent()) {
            return 0;
        }
        return super.preferredStatusBarColor();
    }

    /* access modifiers changed from: protected */
    public boolean shouldHideStatusBarWhenMenuOpened() {
        return (this.opening || this.opened) && isStatusBarTranslucent() && !AppUtils.isCutout(requireActivity());
    }

    /* access modifiers changed from: protected */
    @Override // me.listenzz.navigation.AwesomeFragment
    public boolean onBackPressed() {
        if (!isMenuOpened()) {
            return super.onBackPressed();
        }
        closeMenu();
        return true;
    }

    @Override // android.support.v4.widget.DrawerLayout.DrawerListener
    public void onDrawerSlide(@NonNull View view, float f) {
        if (f != 0.0f) {
            if (this.closed) {
                if (!this.opening) {
                    this.opening = true;
                    setNeedsStatusBarAppearanceUpdate(true);
                }
            } else if (this.opened && !this.closing) {
                this.closing = true;
                setNeedsStatusBarAppearanceUpdate(true);
            }
        }
        if (f == 0.0f) {
            this.closed = true;
            this.opened = false;
            this.opening = false;
            setNeedsStatusBarAppearanceUpdate(true);
        } else if (f == 1.0f) {
            this.opened = true;
            this.closed = false;
            this.closing = false;
        }
    }

    @Override // android.support.v4.widget.DrawerLayout.DrawerListener
    public void onDrawerOpened(@NonNull View view) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.DrawerFragment.AnonymousClass1 */

            public void run() {
                FragmentManager childFragmentManager = DrawerFragment.this.getChildFragmentManager();
                FragmentHelper.executePendingTransactionsSafe(childFragmentManager);
                childFragmentManager.beginTransaction().setPrimaryNavigationFragment(DrawerFragment.this.getMenuFragment()).commit();
                AwesomeFragment menuFragment = DrawerFragment.this.getMenuFragment();
                if (menuFragment != null) {
                    menuFragment.setUserVisibleHint(true);
                }
            }
        });
    }

    @Override // android.support.v4.widget.DrawerLayout.DrawerListener
    public void onDrawerClosed(@NonNull View view) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.DrawerFragment.AnonymousClass2 */

            public void run() {
                FragmentManager childFragmentManager = DrawerFragment.this.getChildFragmentManager();
                FragmentHelper.executePendingTransactionsSafe(childFragmentManager);
                childFragmentManager.beginTransaction().setPrimaryNavigationFragment(DrawerFragment.this.getContentFragment()).commit();
                AwesomeFragment menuFragment = DrawerFragment.this.getMenuFragment();
                if (menuFragment != null) {
                    menuFragment.setUserVisibleHint(true);
                }
            }
        });
    }

    public void setContentFragment(AwesomeFragment awesomeFragment) {
        if (!isAdded()) {
            this.contentFragment = awesomeFragment;
            return;
        }
        throw new IllegalStateException("DrawerFragment 已处于 added 状态，不可以再设置 contentFragment");
    }

    @Nullable
    public AwesomeFragment getContentFragment() {
        if (!isAdded()) {
            return null;
        }
        return (AwesomeFragment) getChildFragmentManager().findFragmentById(R.id.drawer_content);
    }

    public void setMenuFragment(AwesomeFragment awesomeFragment) {
        if (!isAdded()) {
            this.menuFragment = awesomeFragment;
            return;
        }
        throw new IllegalStateException("DrawerFragment 已处于 added 状态，不可以再设置 menuFragment");
    }

    @Nullable
    public AwesomeFragment getMenuFragment() {
        if (!isAdded()) {
            return null;
        }
        return (AwesomeFragment) getChildFragmentManager().findFragmentById(R.id.drawer_menu);
    }

    public void setMinDrawerMargin(int i) {
        this.minDrawerMargin = i;
    }

    public void setMaxDrawerWidth(int i) {
        this.maxDrawerWidth = i;
    }

    public void openMenu() {
        DrawerLayout drawerLayout2 = this.drawerLayout;
        if (drawerLayout2 != null) {
            drawerLayout2.openDrawer(GravityCompat.START);
        }
    }

    public void closeMenu() {
        DrawerLayout drawerLayout2 = this.drawerLayout;
        if (drawerLayout2 != null) {
            drawerLayout2.closeDrawer(GravityCompat.START);
        }
    }

    public void setDrawerLockMode(final int i) {
        scheduleTaskAtStarted(new Runnable() {
            /* class me.listenzz.navigation.DrawerFragment.AnonymousClass3 */

            public void run() {
                if (DrawerFragment.this.drawerLayout != null) {
                    DrawerFragment.this.drawerLayout.setDrawerLockMode(i);
                }
            }
        });
    }

    public void setMenuInteractive(boolean z) {
        setDrawerLockMode(!z ? 1 : 0);
    }

    public void toggleMenu() {
        if (isMenuOpened()) {
            closeMenu();
        } else {
            openMenu();
        }
    }

    public boolean isMenuOpened() {
        DrawerLayout drawerLayout2 = this.drawerLayout;
        if (drawerLayout2 != null) {
            return drawerLayout2.isDrawerOpen(GravityCompat.START);
        }
        return false;
    }
}

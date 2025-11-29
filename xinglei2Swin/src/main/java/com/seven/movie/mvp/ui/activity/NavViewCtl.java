package com.seven.movie.mvp.ui.activity;

import android.util.SparseArray;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.R;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.utils.DisplayUtil;
import com.seven.movie.commonres.widget.bottomnavigationviewex.BottomNavigationViewEx;
import com.seven.movie.commonsdk.core.EventBusHub.HOME;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.commonservice.ad.service.NoticePopManager;
import com.seven.movie.commonservice.lvideo.LVideoManager;
import com.seven.movie.commonservice.operation.bean.CUPromote;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.systemsetting.bean.NavItem;
import com.seven.movie.lvideo.mvp.ui.fragment.LVideoFragment;
import com.seven.movie.player.mvp.ui.fragment.HPlayerFragmentNew;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;

public class NavViewCtl {
    public static final int NAV_INDEX_FIFTH = 4;
    public static final int NAV_INDEX_FIRST = 0;
    public static final int NAV_INDEX_FOURTH = 3;
    public static final int NAV_INDEX_SECOND = 1;
    public static final int NAV_INDEX_SIXTH = 5;
    public static final int NAV_INDEX_SIZE = 6;
    public static final int NAV_INDEX_THIRD = 2;
    private BottomNavigationViewEx bnveContainer;
    private View bottomContainer;
    private LinearLayout fragmentContainer;
    private Main2Activity mContext;
    private int navGameCenter = -1;
    private SparseArray<NavItemView> navItemViewArray = new SparseArray();
    private int navMyIndex = -1;
    private int showLastIndex = 0;
    private View viewNavLine;

    private int getNavItemView(int i) {
        switch (i) {
            case R.id.page_main_fifth:
                return 4;
            case R.id.page_main_first:
                return 0;
            case R.id.page_main_fourth:
                return 3;
            case R.id.page_main_second:
                return 1;
            case R.id.page_main_sixth:
                return 5;
            case R.id.page_main_third:
                return 2;
            default:
                return 0;
        }
    }

    private String getPageTag(int i) {
        String str = "fifth";
        switch (i) {
            case R.id.page_main_fifth:
                return str;
            case R.id.page_main_first:
                return "first";
            case R.id.page_main_fourth:
                return "fourth";
            case R.id.page_main_second:
                return "second";
            case R.id.page_main_sixth:
                return PageNav.PAGE_TAG_SIXTH;
            case R.id.page_main_third:
                return "third";
            default:
                return str;
        }
    }

    public NavViewCtl(View view, LinearLayout linearLayout, Main2Activity main2Activity) {
        this.bottomContainer = view;
        this.fragmentContainer = linearLayout;
        this.mContext = main2Activity;
        initView();
    }

    public void canvasView() {
        ChannelInfoMgr.getInstance().getPageNavigation().initNavBean();
        initNavData();
    }

    private void initView() {
        LVideoManager.getInstance().setFullScreenPlay(DisplayUtil.isFullScreen(this.mContext));
        this.bnveContainer = (BottomNavigationViewEx) this.bottomContainer.findViewById(R.id.bnve_bottom);
        this.viewNavLine = this.bottomContainer.findViewById(R.id.view_top_line);
        addNavItem(R.id.ll_home_nav_first, R.id.iv_home_nav_first_loading, R.id.iv_home_nav_first_red, R.id.rtv_home_nav_first_vip, R.id.page_main_first, 0);
        addNavItem(R.id.ll_home_nav_second, R.id.iv_home_nav_second_loading, R.id.iv_home_nav_second_red, R.id.rtv_home_nav_second_vip, R.id.page_main_second, 1);
        addNavItem(R.id.ll_home_nav_third, R.id.iv_home_nav_third_loading, R.id.iv_home_nav_third_red, R.id.rtv_home_nav_third_vip, R.id.page_main_third, 2);
        addNavItem(R.id.ll_home_nav_fourth, R.id.iv_home_nav_fourth_loading, R.id.iv_home_nav_fourth_red, R.id.rtv_home_nav_fourth_vip, R.id.page_main_fourth, 3);
        addNavItem(R.id.ll_home_nav_five, R.id.iv_home_nav_second_five_loading, R.id.iv_home_nav_five_red, R.id.rtv_home_nav_five_vip, R.id.page_main_fifth, 4);
        addNavItem(R.id.ll_home_nav_sixth, R.id.iv_home_nav_second_sixth_loading, R.id.iv_home_nav_sixth_red, R.id.rtv_home_nav_second_vip, R.id.page_main_sixth, 5);
        initBottomNavListener();
    }

    private void addNavItem(int i, int i2, int i3, int i4, int i5, int i6) {
        this.navItemViewArray.put(i6, new NavItemView(this.bnveContainer.getMenu().findItem(i5), (RelativeLayout) this.bottomContainer.findViewById(i), (ImageView) this.bottomContainer.findViewById(i2), (ImageView) this.bottomContainer.findViewById(i3), (RoundTextView) this.bottomContainer.findViewById(i4)));
    }

    public void clearPage() {
        this.navGameCenter = -1;
        this.navMyIndex = -1;
        for (int i = 0; i < 6; i++) {
            NavItemView navItemView = (NavItemView) this.navItemViewArray.get(i);
            navItemView.showMsgRed(false);
            navItemView.showVipSign(false);
            navItemView.setmPageNav(null);
        }
        FragmentManager supportFragmentManager = this.mContext.getSupportFragmentManager();
        FragmentTransaction beginTransaction = supportFragmentManager.beginTransaction();
        for (Fragment fragment : supportFragmentManager.getFragments()) {
            if (!(fragment instanceof HPlayerFragmentNew)) {
                beginTransaction.remove(fragment);
            }
        }
        beginTransaction.commitAllowingStateLoss();
    }

    private void initNavData() {
        clearPage();
        List navItems = ChannelInfoMgr.getInstance().getPageNavigation().getNavItems();
        int size = navItems.size();
        List arrayList = new ArrayList();
        for (int i = 0; i < size; i++) {
            NavItem navItem = (NavItem) navItems.get(i);
            PageNav pageNav = new PageNav(navItem.getValue(), navItem.getName(), getPageTag(i));
            if (pageNav.getTabType() != -1) {
                if (!StringUtils.isEmpty(pageNav.getRouterFragmentTag())) {
                    arrayList.add(pageNav);
                }
            }
        }
        int size2 = arrayList.size();
        for (size = 0; size < size2; size++) {
            PageNav pageNav2 = (PageNav) arrayList.get(size);
            ((NavItemView) this.navItemViewArray.get(size)).setmPageNav(pageNav2);
            if (pageNav2.getTabType() == 10) {
                this.navMyIndex = size;
            }
            if (pageNav2.getTabType() == 4) {
                this.navGameCenter = size;
            }
        }
        for (int i2 = 0; i2 < 6; i2++) {
            NavItemView navItemView = (NavItemView) this.navItemViewArray.get(i2);
            if (navItemView.getmPageNav() == null) {
                navItemView.hiddenItem();
            } else {
                navItemView.showNavItem();
            }
        }
    }

    private void initBottomNavListener() {
        this.bnveContainer.setOnNavigationItemSelectedListener(new NavViewCtl$1(this));
        this.bnveContainer.setOnNavigationItemReselectedListener(new NavViewCtl$2(this));
    }

    private void showRefresh(MenuItem menuItem) {
        PageNav pageNav = ((NavItemView) this.navItemViewArray.get(getNavItemView(menuItem.getItemId()))).getmPageNav();
        if (pageNav != null && pageNav.isLVideoNav()) {
            Fragment fragment = pageNav.getmFragment();
            if (fragment != null && (fragment instanceof LVideoFragment) && ((LVideoFragment) fragment).doRefresh()) {
                ((NavItemView) this.navItemViewArray.get(getNavItemView(menuItem.getItemId()))).showRefreshAnimation();
            }
        }
    }

    public void showMegRed(boolean z) {
        int i = this.navMyIndex;
        if (i != -1) {
            ((NavItemView) this.navItemViewArray.get(i)).showMsgRed(z);
        }
    }

    public void showGameCenterVipSign(boolean z) {
        int i = this.navGameCenter;
        if (i != -1) {
            ((NavItemView) this.navItemViewArray.get(i)).showVipSign(z);
        }
    }

    public void showPopNotice() {
        if (this.showLastIndex == 0) {
            NoticePopManager.getInstance().setHasNewGroupPop(true);
            NoticePopManager.getInstance().nextNewGroupPop(this.mContext);
        }
    }

    public void showDynamicNav(boolean z, boolean z2) {
        if (z2) {
            initNavData();
        }
        if (z) {
            z = this.navMyIndex;
            if (!z) {
                showPageId(z);
                return;
            }
        }
        showPageId(false);
    }

    public void showDynamicNav(boolean z) {
        if (z) {
            z = this.navMyIndex;
            if (!z) {
                showPageId(z);
                return;
            }
        }
        showPageId(false);
    }

    public void showPageToMenuId(int i) {
        showPageId(getNavItemView(i));
    }

    public void showPageNavId(int i) {
        int size = this.navItemViewArray.size();
        int i2 = 0;
        while (i2 < size) {
            if (((NavItemView) this.navItemViewArray.get(i2)).getmPageNav().getTabType() == i) {
                break;
            }
            i2++;
        }
        i2 = -1;
        if (i2 != -1) {
            showPageId(i2);
        }
    }

    public void showPageId(int i) {
        NavItemView navItemView = (NavItemView) this.navItemViewArray.get(i);
        if (navItemView == null) {
            return;
        }
        if (navItemView.getmPageNav() != null) {
            checkPageId(i);
            ChannelInfoMgr.getInstance().getPageNavigation().setCurSelectedPageId(navItemView.getmPageNav().getTabType());
            switchStatusBar(navItemView.getmPageNav().getTabType());
            FragmentManager supportFragmentManager = this.mContext.getSupportFragmentManager();
            hiddenPage(supportFragmentManager);
            NavItemView navItemView2 = (NavItemView) this.navItemViewArray.get(this.showLastIndex);
            if (!(navItemView2 == null || navItemView2.getmPageNav() == null || !navItemView2.getmPageNav().isLVideoNav())) {
                ((NavItemView) this.navItemViewArray.get(this.showLastIndex)).hiddenHomeRefreshAnimation();
            }
            navItemView.showPage(supportFragmentManager);
            this.showLastIndex = i;
        }
    }

    private void hiddenPage(FragmentManager fragmentManager) {
        fragmentManager = fragmentManager.beginTransaction();
        for (int i = 0; i < 6; i++) {
            NavItemView navItemView = (NavItemView) this.navItemViewArray.get(i);
            if (navItemView != null) {
                if (navItemView.getmPageNav() != null) {
                    Fragment fragment = navItemView.getmPageNav().getmFragment();
                    if (fragment != null && fragment.isVisible()) {
                        fragment.onPause();
                        fragmentManager.hide(fragment);
                    }
                }
            }
        }
        fragmentManager.commitAllowingStateLoss();
    }

    private void checkPageId(int i) {
        if (i == 0) {
            NoticePopManager.getInstance().nextNewGroupPop(this.mContext);
        }
        NavItemView navItemView = (NavItemView) this.navItemViewArray.get(i);
        if (!(navItemView == null || navItemView.getmPageNav() == null || !navItemView.getmPageNav().isPromotionNav())) {
            new CUPromote(1).record();
        }
        NavItemView navItemView2 = (NavItemView) this.navItemViewArray.get(i);
        if (!(navItemView2 == null || navItemView2.getmPageNav() == null || navItemView2.getmPageNav().isNewerHomeNav() == 0)) {
            EventBus.getDefault().post("page_select", HOME.PAGE_SELECT);
        }
        navItemView2 = (NavItemView) this.navItemViewArray.get(this.showLastIndex);
        if (!(navItemView2 == null || navItemView2.getmPageNav() == null || navItemView2.getmPageNav().isLVideoNav() == 0)) {
            PlayerManager.getInstance().onRelease();
        }
        EventBus.getDefault().post("", PLAY_SCREEN.CLOSE_VIDEO);
    }

    private void changeBottomNavThemeBlack() {
        this.bnveContainer.setBackgroundColor(ArmsUtils.getColor(this.mContext, R.color.lv_background));
        this.viewNavLine.setVisibility(4);
    }

    private void changeBottomNavThemeWhite() {
        this.bnveContainer.setBackgroundColor(ArmsUtils.getColor(this.mContext, R.color.white));
        this.viewNavLine.setVisibility(0);
    }

    private void changeBottomNavToOther() {
        if (!LVideoManager.getInstance().isFullScreenPlay()) {
            this.fragmentContainer.setPadding(0, 0, 0, ArmsUtils.dip2px(this.mContext, 50.0f));
        }
        changeBottomNavThemeWhite();
    }

    private void changeBottomNavToLVideo() {
        if (LVideoManager.getInstance().isFullScreenPlay()) {
            changeBottomNavThemeBlack();
            return;
        }
        this.fragmentContainer.setPadding(0, 0, 0, 0);
        this.bnveContainer.setBackgroundColor(ArmsUtils.getColor(this.mContext, R.color.white_transparent_0));
        this.viewNavLine.setVisibility(4);
    }

    public void switchStatusBar(int i) {
        if (i == 3 || i == 11) {
            changeBottomNavToLVideo();
        } else {
            changeBottomNavToOther();
        }
    }
}
